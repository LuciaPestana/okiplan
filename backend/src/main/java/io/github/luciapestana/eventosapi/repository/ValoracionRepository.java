package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.Valoracion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface ValoracionRepository extends JpaRepository<Valoracion, Integer> {

    boolean existsByUsuarioIdAndEventoId(Integer usuarioId, Integer eventoId);

    List<Valoracion> findByEventoIdOrderByFechaDesc(Integer eventoId);

    // Media de puntuación de un evento (null si no tiene valoraciones)
    @Query("SELECT AVG(v.puntuacion) FROM Valoracion v WHERE v.evento.id = :eventoId")
    Double mediaPorEvento(@Param("eventoId") Integer eventoId);
}
