package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.Provincia;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface ProvinciaRepository extends JpaRepository<Provincia, Integer> {

    Optional<Provincia> findByNombre(String nombre);
}
