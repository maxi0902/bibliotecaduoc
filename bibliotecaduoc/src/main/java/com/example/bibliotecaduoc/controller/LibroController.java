package com.example.bibliotecaduoc.controller;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/libros")
public class LibroController {

    @Autowired
    private LibroService libroService;

    @GetMapping
    public ResponseEntity<List<Libro>> listarLibros() {
        return ResponseEntity.ok(libroService.getLibros());
    }

    @PostMapping
    public ResponseEntity<Libro> guardarLibro(@RequestBody Libro libro) {
        return ResponseEntity.status(HttpStatus.CREATED).body(libroService.saveLibro(libro));
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerLibro(@PathVariable int id) {
        Libro libro = libroService.getLibro(id);
        if (libro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro no encontrado");
        }
        return ResponseEntity.ok(libro);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarLibro(@PathVariable int id, @RequestBody Libro libro) {
        libro.setId(id);
        Libro actualizado = libroService.updateLibro(libro);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro no encontrado");
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarLibro(@PathVariable int id) {
        Libro libro = libroService.getLibro(id);
        if (libro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro no encontrado");
        }

        libroService.deleteLibro(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/total")
    public ResponseEntity<Integer> totalLibros() {
        return ResponseEntity.ok(libroService.totalLibros());
    }

    @GetMapping("/isbn/{isbn}")
    public ResponseEntity<?> buscarPorIsbn(@PathVariable String isbn) {
        Libro libro = libroService.getLibroPorIsbn(isbn);
        if (libro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Libro no encontrado");
        }
        return ResponseEntity.ok(libro);
    }

    @GetMapping("/anio/{anio}")
    public ResponseEntity<Integer> contarPorAnio(@PathVariable int anio) {
        return ResponseEntity.ok(libroService.contarLibrosPorAnio(anio));
    }

    @GetMapping("/autor/{autor}")
    public ResponseEntity<List<Libro>> buscarPorAutor(@PathVariable String autor) {
        return ResponseEntity.ok(libroService.buscarPorAutor(autor));
    }

    @GetMapping("/antiguo")
    public ResponseEntity<?> libroMasAntiguo() {
        Libro libro = libroService.buscarLibroMasAntiguo();
        if (libro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No hay libros");
        }
        return ResponseEntity.ok(libro);
    }

    @GetMapping("/nuevo")
    public ResponseEntity<?> libroMasNuevo() {
        Libro libro = libroService.buscarLibroMasNuevo();
        if (libro == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("No hay libros");
        }
        return ResponseEntity.ok(libro);
    }

    @GetMapping("/ordenados/anio")
    public ResponseEntity<List<Libro>> listarOrdenadosPorAnio() {
        return ResponseEntity.ok(libroService.listarLibrosOrdenadosPorAnio());
    }
}