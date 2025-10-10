package com.is.inventarioti.SInventarioTi.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class AsignacionDetalleDTO {
    private LocalDate fechaEntrega;
    private String observacionesEntrega;
    private String codigoInventario;
    private String numeroSerie;
    private String caracteristicas;
    private String tipoNombre;
    private String marcaNombre;
    private String modeloNombre;
    private String dni;
    private String nombres;
    private String apellidos;
    private String cargoNombre;
    private String areaNombre;

}
