package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.Favorito;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface FavoritoRepository extends JpaRepository<Favorito, Integer> {

    boolean existsByUsuarioIdAndEventoId(Integer usuarioId, Integer eventoId);

    Optional<Favorito> findByUsuarioIdAndEventoId(Integer usuarioId, Integer eventoId);

    List<Favorito> findByUsuarioId(Integer usuarioId);
}
