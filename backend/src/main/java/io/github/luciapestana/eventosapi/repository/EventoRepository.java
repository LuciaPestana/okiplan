package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.EstadoEvento;
import io.github.luciapestana.eventosapi.model.Evento;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventoRepository extends JpaRepository<Evento, Integer> {

    // Eventos de un organizador, del más reciente al más antiguo ("Mis eventos")
    List<Evento> findByOrganizadorIdOrderByFechaInicioDesc(Integer organizadorId);

    // Eventos en un estado (ej. PUBLICADO), ordenados por fecha
    List<Evento> findByEstadoOrderByFechaInicioAsc(EstadoEvento estado);
}
