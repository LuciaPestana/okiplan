package io.github.luciapestana.eventosapi.repository;

import io.github.luciapestana.eventosapi.model.Municipio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MunicipioRepository extends JpaRepository<Municipio, Integer> {

    List<Municipio> findByProvinciaIdOrderByNombre(Integer provinciaId);

    boolean existsByNombre(String nombre);
}
