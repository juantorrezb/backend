package cl.teqruta.backend.controller;

import cl.teqruta.backend.model.Traslado;
import cl.teqruta.backend.service.TrasladoService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

/**
 * Capa REST: recibe las peticiones HTTP de la app (Retrofit) y responde JSON.
 */
@RestController
@RequestMapping("/api/traslados")
public class TrasladoController {

    private final TrasladoService service;

    public TrasladoController(TrasladoService service) {
        this.service = service;
    }

    // GET /api/traslados            -> lista todos
    // GET /api/traslados?destino=x  -> filtra por destino
    @GetMapping
    public List<Traslado> listar(@RequestParam(required = false) String destino) {
        if (destino != null && !destino.isBlank()) {
            return service.buscarPorDestino(destino);
        }
        return service.listar();
    }

    // GET /api/traslados/5
    @GetMapping("/{id}")
    public Traslado obtener(@PathVariable Long id) {
        return service.obtener(id);
    }

    // POST /api/traslados -> crea (201 Created)
    @PostMapping
    public ResponseEntity<Traslado> crear(@Valid @RequestBody Traslado traslado) {
        return ResponseEntity.status(HttpStatus.CREATED).body(service.crear(traslado));
    }

    // PUT /api/traslados/5 -> actualiza (o crea si no existía)
    @PutMapping("/{id}")
    public Traslado actualizar(@PathVariable Long id, @Valid @RequestBody Traslado traslado) {
        return service.guardar(id, traslado);
    }

    // DELETE /api/traslados/5 -> 204 No Content
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        service.eliminar(id);
        return ResponseEntity.noContent().build();
    }

    // ---- Manejo de errores: traduce excepciones a códigos HTTP ----

    @ExceptionHandler(NoSuchElementException.class)
    public ResponseEntity<Map<String, String>> noEncontrado(NoSuchElementException e) {
        return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of("error", e.getMessage()));
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, String>> datosInvalidos(IllegalArgumentException e) {
        return ResponseEntity.badRequest().body(Map.of("error", e.getMessage()));
    }

    @ExceptionHandler(IllegalStateException.class)
    public ResponseEntity<Map<String, String>> conflicto(IllegalStateException e) {
        return ResponseEntity.status(HttpStatus.CONFLICT).body(Map.of("error", e.getMessage()));
    }

    @ExceptionHandler(MethodArgumentNotValidException.class)
    public ResponseEntity<Map<String, String>> validacion(MethodArgumentNotValidException e) {
        String msg = e.getBindingResult().getFieldErrors().stream()
                .map(f -> f.getDefaultMessage())
                .findFirst().orElse("Datos inválidos");
        return ResponseEntity.badRequest().body(Map.of("error", msg));
    }
}
