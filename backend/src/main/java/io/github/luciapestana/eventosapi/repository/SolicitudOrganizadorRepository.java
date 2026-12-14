package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.EstadoSolicitud;
import io.github.luciapestana.eventosapi.model.SolicitudOrganizador;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface SolicitudOrganizadorRepository extends JpaRepository<SolicitudOrganizador, Integer> {

    boolean existsByUsuarioIdAndEstado(Integer usuarioId, EstadoSolicitud estado);

    Optional<SolicitudOrganizador> findFirstByUsuarioIdOrderByFechaDesc(Integer usuarioId);

    List<SolicitudOrganizador> findByEstadoOrderByFechaDesc(EstadoSolicitud estado);
}
