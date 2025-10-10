package com.is.inventarioti.SInventarioTi.Dto;

import com.is.inventarioti.SInventarioTi.enums.EstadoAsignacion;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class AsignacionDevolucionDTO {
    private LocalDate fechaDevolucion;
    private String observacionesDevolucion;
    private String imagenDevolucion1;
    private String imagenDevolucion2;
    private String imagenDevolucion3;
}
