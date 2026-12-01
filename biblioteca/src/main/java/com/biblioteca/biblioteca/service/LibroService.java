package com.biblioteca.biblioteca.service;

import com.biblioteca.biblioteca.entity.Libro;
import com.biblioteca.biblioteca.repository.LibroRepository;
import org.springframework.stereotype.Service;
import com.biblioteca.biblioteca.exception.LibroNoEncontradoException;

import java.util.List;

@Service
public class LibroService {

    private final LibroRepository repository;

    public LibroService(LibroRepository repository) {
        this.repository = repository;
    }

    // Listar todos los libros
    public List<Libro> listar() {
        return repository.findAll();
    }

    // Buscar un libro por ID
    public Libro buscarPorId(Long id) {
        return repository.findById(id)
                .orElseThrow(() ->
                        new LibroNoEncontradoException(
                                "Libro no encontrado con ID: " + id
                        )
                );
    }

    // Crear un libro
    public Libro crear(Libro libro) {
        return repository.save(libro);
    }

    // Actualizar un libro
    public Libro actualizar(Long id, Libro datos) {

        Libro existente = buscarPorId(id);

        existente.setTitulo(datos.getTitulo());
        existente.setAutor(datos.getAutor());
        existente.setAnio(datos.getAnio());
        existente.setDisponible(datos.getDisponible());

        return repository.save(existente);
    }

    // Eliminar un libro
    public void eliminar(Long id) {
        Libro libro = buscarPorId(id);
        repository.delete(libro);
    }
}
