package cl.teqruta.backend.service;

import cl.teqruta.backend.model.Traslado;
import cl.teqruta.backend.repository.TrasladoRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;

/**
 * Capa de lógica de negocio: aquí van las reglas (validaciones) antes de tocar la BD.
 */
@Service
public class TrasladoService {

    private final TrasladoRepository repository;

    public TrasladoService(TrasladoRepository repository) {
        this.repository = repository;
    }

    public List<Traslado> listar() {
        return repository.findAll();
    }

    public List<Traslado> buscarPorDestino(String texto) {
        return repository.findByDestinoContainingIgnoreCase(texto);
    }

    public Traslado obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Traslado " + id + " no existe"));
    }

    public Traslado crear(Traslado traslado) {
        if (traslado.getId() == null) {
            throw new IllegalArgumentException("El id es obligatorio (lo asigna la app)");
        }
        if (repository.existsById(traslado.getId())) {
            throw new IllegalStateException("Ya existe un traslado con id " + traslado.getId());
        }
        validarKilometraje(traslado);
        return repository.save(traslado);
    }

    // Upsert: si existe lo actualiza, si no existe lo crea con ese id
    public Traslado guardar(Long id, Traslado traslado) {
        traslado.setId(id);
        validarKilometraje(traslado);
        return repository.save(traslado);
    }

    public void eliminar(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Traslado " + id + " no existe");
        }
        repository.deleteById(id);
    }

    // Regla de negocio: el odómetro final no puede ser menor al inicial
    private void validarKilometraje(Traslado t) {
        if (t.getKmFin() != null && t.getKmFin() < t.getKmInicio()) {
            throw new IllegalArgumentException("El kmFin no puede ser menor al kmInicio");
        }
    }
}
