package io.github.luciapestana.eventosapi.config;

import io.github.luciapestana.eventosapi.model.Categoria;
import io.github.luciapestana.eventosapi.model.Municipio;
import io.github.luciapestana.eventosapi.model.Provincia;
import io.github.luciapestana.eventosapi.model.Rol;
import io.github.luciapestana.eventosapi.repository.CategoriaRepository;
import io.github.luciapestana.eventosapi.repository.MunicipioRepository;
import io.github.luciapestana.eventosapi.repository.ProvinciaRepository;
import io.github.luciapestana.eventosapi.repository.RolRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.util.List;

@Component
public class DatosIniciales implements CommandLineRunner {

    private final RolRepository rolRepository;
    private final CategoriaRepository categoriaRepository;
    private final ProvinciaRepository provinciaRepository;
    private final MunicipioRepository municipioRepository;

    public DatosIniciales(RolRepository rolRepository,
                          CategoriaRepository categoriaRepository,
                          ProvinciaRepository provinciaRepository,
                          MunicipioRepository municipioRepository) {
        this.rolRepository = rolRepository;
        this.categoriaRepository = categoriaRepository;
        this.provinciaRepository = provinciaRepository;
        this.municipioRepository = municipioRepository;
    }

    @Override
    public void run(String... args) {
        cargarRoles();
        cargarCategorias();
        cargarMunicipios();
    }

    private void cargarRoles() {
        if (rolRepository.count() > 0) {
            return;
        }
        for (String nombre : List.of("ADMIN", "ORGANIZADOR", "ASISTENTE")) {
            Rol rol = new Rol();
            rol.setNombre(nombre);
            rolRepository.save(rol);
        }
    }

    private void cargarCategorias() {
        List<String> nombres = List.of("Música", "Fiestas y romerías", "Naturaleza y senderismo",
                "Cultura y teatro", "Astronomía", "Gastronomía", "Deportes", "Talleres");
        for (String nombre : nombres) {
            if (!categoriaRepository.existsByNombre(nombre)) {
                Categoria categoria = new Categoria();
                categoria.setNombre(nombre);
                categoriaRepository.save(categoria);
            }
        }
    }

    private void cargarMunicipios() {
        Provincia provincia = provinciaRepository.findByNombre("Santa Cruz de Tenerife")
                .orElseGet(() -> {
                    Provincia nueva = new Provincia();
                    nueva.setNombre("Santa Cruz de Tenerife");
                    return provinciaRepository.save(nueva);
                });

        String[][] municipios = {
                // La Palma
                {"Barlovento", "28.827000", "-17.804000"},
                {"Breña Alta", "28.650000", "-17.784000"},
                {"Breña Baja", "28.625500", "-17.773500"},
                {"El Paso", "28.651000", "-17.883000"},
                {"Fuencaliente de La Palma", "28.492000", "-17.845000"},
                {"Garafía", "28.814500", "-17.958300"},
                {"Los Llanos de Aridane", "28.658000", "-17.918000"},
                {"Puntagorda", "28.774000", "-17.977000"},
                {"Puntallana", "28.737700", "-17.738000"},
                {"San Andrés y Sauces", "28.803500", "-17.769800"},
                {"Santa Cruz de La Palma", "28.683000", "-17.765000"},
                {"Tazacorte", "28.642000", "-17.933000"},
                {"Tijarafe", "28.709000", "-17.958000"},
                {"Villa de Mazo", "28.608000", "-17.778000"},
                // Tenerife
                {"Adeje", "28.122700", "-16.726000"},
                {"Arafo", "28.339700", "-16.417600"},
                {"Arico", "28.183000", "-16.495000"},
                {"Arona", "28.099600", "-16.681000"},
                {"Buenavista del Norte", "28.374000", "-16.861000"},
                {"Candelaria", "28.354800", "-16.371300"},
                {"El Rosario", "28.447000", "-16.364000"},
                {"El Sauzal", "28.479000", "-16.431000"},
                {"El Tanque", "28.361000", "-16.782000"},
                {"Fasnia", "28.237000", "-16.438000"},
                {"Garachico", "28.373000", "-16.764000"},
                {"Granadilla de Abona", "28.119000", "-16.576000"},
                {"Guía de Isora", "28.211000", "-16.779000"},
                {"Güímar", "28.315000", "-16.413000"},
                {"Icod de los Vinos", "28.367000", "-16.720000"},
                {"La Guancha", "28.373000", "-16.652000"},
                {"La Matanza de Acentejo", "28.452000", "-16.446000"},
                {"La Orotava", "28.390000", "-16.523000"},
                {"La Victoria de Acentejo", "28.433000", "-16.466000"},
                {"Los Realejos", "28.385000", "-16.583000"},
                {"Los Silos", "28.366000", "-16.816000"},
                {"Puerto de la Cruz", "28.414000", "-16.548000"},
                {"San Cristóbal de La Laguna", "28.488000", "-16.315000"},
                {"San Juan de la Rambla", "28.393000", "-16.651000"},
                {"San Miguel de Abona", "28.098000", "-16.616000"},
                {"Santa Cruz de Tenerife", "28.468000", "-16.254000"},
                {"Santa Úrsula", "28.425000", "-16.488000"},
                {"Santiago del Teide", "28.296000", "-16.815000"},
                {"Tacoronte", "28.477000", "-16.410000"},
                {"Tegueste", "28.518000", "-16.339000"},
                {"Vilaflor de Chasna", "28.156000", "-16.636000"}
        };

        for (String[] m : municipios) {
            if (!municipioRepository.existsByNombre(m[0])) {
                crearMunicipio(provincia, m[0], m[1], m[2]);
            }
        }
    }

    private void crearMunicipio(Provincia provincia, String nombre, String latitud, String longitud) {
        Municipio municipio = new Municipio();
        municipio.setNombre(nombre);
        municipio.setLatitud(new BigDecimal(latitud));
        municipio.setLongitud(new BigDecimal(longitud));
        municipio.setProvincia(provincia);
        municipioRepository.save(municipio);
    }
}