package io.github.luciapestana.eventosapi.controller;

import io.github.luciapestana.eventosapi.model.Municipio;
import io.github.luciapestana.eventosapi.model.Provincia;
import io.github.luciapestana.eventosapi.service.UbicacionService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class UbicacionController {

    private final UbicacionService ubicacionService;

    public UbicacionController(UbicacionService ubicacionService) {
        this.ubicacionService = ubicacionService;
    }

    @GetMapping("/provincias")
    public List<Provincia> listarProvincias() {
        return ubicacionService.listarProvincias();
    }

    @GetMapping("/municipios")
    public List<Municipio> listarMunicipios(@RequestParam Integer provinciaId) {
        return ubicacionService.listarMunicipios(provinciaId);
    }
}
