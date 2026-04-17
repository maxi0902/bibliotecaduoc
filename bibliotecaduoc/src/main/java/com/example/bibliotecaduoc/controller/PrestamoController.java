package com.example.bibliotecaduoc.controller;

import com.example.bibliotecaduoc.model.Prestamo;
import com.example.bibliotecaduoc.service.PrestamoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v1/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoService prestamoService;

    @GetMapping
    public ResponseEntity<List<Prestamo>> listarPrestamos() {
        return ResponseEntity.ok(prestamoService.getPrestamos());
    }

    @PostMapping
    public ResponseEntity<?> guardarPrestamo(@RequestBody Prestamo prestamo) {
        System.out.println("ENTRO AL POST DE PRESTAMO");
        System.out.println(prestamo);

        Prestamo nuevoPrestamo = prestamoService.savePrestamo(prestamo);

        if (nuevoPrestamo == null) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("No se puede crear el préstamo");
        }

        return ResponseEntity.status(HttpStatus.CREATED).body(nuevoPrestamo);
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> obtenerPrestamo(@PathVariable int id) {
        Prestamo prestamo = prestamoService.getPrestamo(id);

        if (prestamo == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Préstamo no encontrado");
        }

        return ResponseEntity.ok(prestamo);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizarPrestamo(@PathVariable int id, @RequestBody Prestamo prestamo) {
        Prestamo actualizado = prestamoService.updatePrestamo(id, prestamo);

        if (actualizado == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("No se pudo actualizar: préstamo no encontrado o libro no existe");
        }

        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminarPrestamo(@PathVariable int id) {
        boolean eliminado = prestamoService.deletePrestamo(id);

        if (!eliminado) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Préstamo no encontrado");
        }

        return ResponseEntity.noContent().build();
    }
}