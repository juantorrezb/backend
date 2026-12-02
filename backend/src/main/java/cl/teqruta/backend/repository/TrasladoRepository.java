package cl.teqruta.backend.repository;

import cl.teqruta.backend.model.Traslado;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

/**
 * Spring Data JPA genera solo el CRUD (save, findAll, findById, deleteById...).
 */
public interface TrasladoRepository extends JpaRepository<Traslado, Long> {

    // Consulta derivada del nombre del método: SELECT ... WHERE destino LIKE %texto%
    List<Traslado> findByDestinoContainingIgnoreCase(String texto);
}
