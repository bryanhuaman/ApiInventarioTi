package com.is.inventarioti.SInventarioTi.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class AsignacionDetalleDevolucionDTO {
    private LocalDate fechaDevolucion;
    private String observacionesDevolucion;
    private String codigoInventario;
    private String numeroSerie;
    private String tipoNombre;
    private String marcaNombre;
    private String modeloNombre;
    private String dni;
    private String nombres;
    private String apellidos;
    private String cargoNombre;

}
