package com.biblioteca.biblioteca.repository;

import com.biblioteca.biblioteca.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    // Buscar libros por autor
    List<Libro> findByAutor(String autor);

    // Buscar libros disponibles
    List<Libro> findByDisponibleTrue();

    // Buscar por título ignorando mayúsculas y minúsculas
    @Query("SELECT l FROM Libro l WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :texto, '%'))")
    List<Libro> buscarPorTitulo(@Param("texto") String texto);

}
