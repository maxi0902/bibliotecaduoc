package com.example.bibliotecaduoc.model;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class Prestamo {

    private Integer idPrestamo;
    private Integer idLibro;
    private String runSolicitante;
    private String fechaSolicitud;
    private String fechaEntrega;
    private Integer cantidadDias;
    private Integer multas;
}