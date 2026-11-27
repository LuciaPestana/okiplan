package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.Categoria;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {

    boolean existsByNombre(String nombre);
}
