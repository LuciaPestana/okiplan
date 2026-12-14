package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {

    Optional<Usuario> findByEmail(String email);

    boolean existsByEmail(String email);

    Optional<Usuario> findByTokenRecuperacion(String tokenRecuperacion);
}
