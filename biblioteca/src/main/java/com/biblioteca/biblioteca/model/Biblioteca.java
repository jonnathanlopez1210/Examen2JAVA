package com.biblioteca.biblioteca.model;

import com.biblioteca.biblioteca.entity.Libro;

import java.util.ArrayList;
import java.util.List;

public class Biblioteca {

    // Lista de libros inicializada
    private List<Libro> libros = new ArrayList<>();

    // Agregar un libro
    public void agregar(Libro libro) {
        libros.add(libro);
    }

    // Buscar libros por autor ignorando mayúsculas
    public List<Libro> buscarPorAutor(String autor) {

        List<Libro> resultado = new ArrayList<>();

        for (Libro libro : libros) {

            if (autor != null &&
                    libro.getAutor() != null &&
                    libro.getAutor().equalsIgnoreCase(autor)) {

                resultado.add(libro);
            }
        }

        return resultado;
    }

    // Contar libros disponibles
    public int contarDisponibles() {

        int contador = 0;

        for (Libro libro : libros) {

            if (Boolean.TRUE.equals(libro.getDisponible())) {
                contador++;
            }
        }

        return contador;
    }
}
