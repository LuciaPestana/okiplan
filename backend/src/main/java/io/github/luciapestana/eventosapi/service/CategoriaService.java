package io.github.luciapestana.eventosapi.service;

import io.github.luciapestana.eventosapi.exception.ConflictoException;
import io.github.luciapestana.eventosapi.exception.RecursoNoEncontradoException;
import io.github.luciapestana.eventosapi.model.Categoria;
import io.github.luciapestana.eventosapi.repository.CategoriaRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CategoriaService {

    private final CategoriaRepository categoriaRepository;

    public CategoriaService(CategoriaRepository categoriaRepository) {
        this.categoriaRepository = categoriaRepository;
    }

    public List<Categoria> listar() {
        return categoriaRepository.findAll();
    }

    public Categoria crear(String nombre) {
        if (categoriaRepository.existsByNombre(nombre)) {
            throw new ConflictoException("Ya existe una categoría con ese nombre");
        }
        Categoria categoria = new Categoria();
        categoria.setNombre(nombre);
        return categoriaRepository.save(categoria);
    }
    public Categoria buscarPorId(Integer id) {
        return categoriaRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("No existe la categoría con id " + id));
    }

    public Categoria actualizar(Integer id, String nombre) {
        Categoria categoria = buscarPorId(id);
        if (!categoria.getNombre().equals(nombre) && categoriaRepository.existsByNombre(nombre)) {
            throw new ConflictoException("Ya existe una categoría con ese nombre");
        }
        categoria.setNombre(nombre);
        return categoriaRepository.save(categoria);
    }

    public void eliminar(Integer id) {
        Categoria categoria = buscarPorId(id);
        categoriaRepository.delete(categoria);
    }



}