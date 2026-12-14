package io.github.luciapestana.eventosapi.service;

import io.github.luciapestana.eventosapi.model.Municipio;
import io.github.luciapestana.eventosapi.model.Provincia;
import io.github.luciapestana.eventosapi.repository.MunicipioRepository;
import io.github.luciapestana.eventosapi.repository.ProvinciaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UbicacionService {

    private final ProvinciaRepository provinciaRepository;
    private final MunicipioRepository municipioRepository;

    public UbicacionService(ProvinciaRepository provinciaRepository,
                            MunicipioRepository municipioRepository) {
        this.provinciaRepository = provinciaRepository;
        this.municipioRepository = municipioRepository;
    }

    public List<Provincia> listarProvincias() {
        return provinciaRepository.findAll();
    }

    public List<Municipio> listarMunicipios(Integer provinciaId) {
        return municipioRepository.findByProvinciaIdOrderByNombre(provinciaId);
    }
}
