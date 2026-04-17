package com.example.bibliotecaduoc.repository;

import com.example.bibliotecaduoc.model.Prestamo;
import org.springframework.stereotype.Repository;

import java.util.ArrayList;
import java.util.List;

@Repository
public class PrestamoRepository {

    private List<Prestamo> listaPrestamos = new ArrayList<>();
    private int contadorId = 1;

    public List<Prestamo> obtenerPrestamos() {
        return listaPrestamos;
    }

    public Prestamo buscarPorId(int idPrestamo) {
        for (Prestamo prestamo : listaPrestamos) {
            if (prestamo.getIdPrestamo() == idPrestamo) {
                return prestamo;
            }
        }
        return null;
    }

    public Prestamo guardar(Prestamo prestamo) {
        prestamo.setIdPrestamo(contadorId++);
        if (prestamo.getMultas() < 0) {
            prestamo.setMultas(0);
        }
        listaPrestamos.add(prestamo);
        return prestamo;
    }

    public Prestamo actualizar(int idPrestamo, Prestamo prestamoActualizado) {
        for (int i = 0; i < listaPrestamos.size(); i++) {
            if (listaPrestamos.get(i).getIdPrestamo() == idPrestamo) {
                prestamoActualizado.setIdPrestamo(idPrestamo);
                listaPrestamos.set(i, prestamoActualizado);
                return prestamoActualizado;
            }
        }
        return null;
    }

    public boolean eliminar(int idPrestamo) {
        Prestamo prestamo = buscarPorId(idPrestamo);
        if (prestamo != null) {
            listaPrestamos.remove(prestamo);
            return true;
        }
        return false;
    }
}