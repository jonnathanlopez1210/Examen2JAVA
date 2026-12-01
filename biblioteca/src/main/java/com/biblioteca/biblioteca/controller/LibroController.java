package com.biblioteca.biblioteca.controller;

import com.biblioteca.biblioteca.entity.Libro;
import com.biblioteca.biblioteca.service.LibroService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import org.springframework.web.servlet.support.ServletUriComponentsBuilder;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    private final LibroService libroService;

    // Inyección de dependencias por constructor
    public LibroController(LibroService libroService) {
        this.libroService = libroService;
    }

    // GET: Listar todos los libros
    @GetMapping
    public ResponseEntity<List<Libro>> listar() {
        return ResponseEntity.ok(libroService.listar());
    }

    // GET: Buscar libro por ID
    @GetMapping("/{id}")
    public ResponseEntity<Libro> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(libroService.buscarPorId(id));
    }

    // POST: Crear un nuevo libro
    @PostMapping
    public ResponseEntity<Libro> crear(@Valid @RequestBody Libro libro) {

        Libro nuevoLibro = libroService.crear(libro);

        URI ubicacion = ServletUriComponentsBuilder
                .fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(nuevoLibro.getId())
                .toUri();

        return ResponseEntity.created(ubicacion).body(nuevoLibro);
    }

    // PUT: Actualizar un libro
    @PutMapping("/{id}")
    public ResponseEntity<Libro> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Libro datos) {

        return ResponseEntity.ok(libroService.actualizar(id, datos));
    }

    // DELETE: Eliminar un libro
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {

        libroService.eliminar(id);

        return ResponseEntity.noContent().build();
    }
}
