package com.example.bibliotecaduoc.service;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroService {

    @Autowired
    private LibroRepository libroRepository;

    public List<Libro> getLibros() {
        return libroRepository.obtenerLibros();
    }

    public Libro saveLibro(Libro libro) {
        return libroRepository.guardar(libro);
    }

    public Libro getLibro(int id) {
        return libroRepository.buscarPorId(id);
    }

    public Libro getLibroPorIsbn(String isbn) {
        return libroRepository.buscarPorIsbn(isbn);
    }

    public Libro updateLibro(Libro libro) {
        return libroRepository.actualizar(libro);
    }

    public String deleteLibro(int id) {
        boolean eliminado = libroRepository.eliminar(id);
        if (eliminado) {
            return "Libro eliminado";
        }
        return "Libro no encontrado";
    }

    public int totalLibros() {
        return libroRepository.totalLibros();
    }

    public int contarLibrosPorAnio(int anio) {
        return libroRepository.contarLibrosPorAnio(anio);
    }

    public List<Libro> buscarPorAutor(String autor) {
        return libroRepository.buscarPorAutor(autor);
    }

    public Libro buscarLibroMasAntiguo() {
        return libroRepository.buscarLibroMasAntiguo();
    }

    public Libro buscarLibroMasNuevo() {
        return libroRepository.buscarLibroMasNuevo();
    }

    public List<Libro> listarLibrosOrdenadosPorAnio() {
        return libroRepository.listarLibrosOrdenadosPorAnio();
    }
}