package com.example.bibliotecaduoc.service;

import com.example.bibliotecaduoc.model.Libro;
import com.example.bibliotecaduoc.model.Prestamo;
import com.example.bibliotecaduoc.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PrestamoService {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private LibroService libroService;

    public List<Prestamo> getPrestamos() {
        return prestamoRepository.obtenerPrestamos();
    }

    public Prestamo getPrestamo(int id) {
        return prestamoRepository.buscarPorId(id);
    }

    public Prestamo savePrestamo(Prestamo prestamo) {
        Libro libro = libroService.getLibro(prestamo.getIdLibro());
        if (libro == null) {
            return null;
        }

        if (prestamo.getMultas() < 0) {
            prestamo.setMultas(0);
        }

        return prestamoRepository.guardar(prestamo);
    }

    public Prestamo updatePrestamo(int id, Prestamo prestamo) {
        Libro libro = libroService.getLibro(prestamo.getIdLibro());
        if (libro == null) {
            return null;
        }

        if (prestamo.getMultas() < 0) {
            prestamo.setMultas(0);
        }

        return prestamoRepository.actualizar(id, prestamo);
    }

    public boolean deletePrestamo(int id) {
        return prestamoRepository.eliminar(id);
    }
}