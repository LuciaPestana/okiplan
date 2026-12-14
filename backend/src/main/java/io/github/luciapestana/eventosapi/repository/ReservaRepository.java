package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ReservaRepository extends JpaRepository<Reserva, Integer> {

    // ¿Este usuario ya tiene reserva en este evento?
    boolean existsByUsuarioIdAndEventoId(Integer usuarioId, Integer eventoId);

    // Cuántas reservas tiene un evento (para comprobar el aforo)
    long countByEventoId(Integer eventoId);

    // "Mis reservas" del asistente
    List<Reserva> findByUsuarioIdOrderByFechaReservaDesc(Integer usuarioId);

    // Lista de asistentes de un evento (para el organizador)
    List<Reserva> findByEventoId(Integer eventoId);

    // Buscar una reserva por su código (al validar la entrada)
    Optional<Reserva> findByCodigo(String codigo);
}
