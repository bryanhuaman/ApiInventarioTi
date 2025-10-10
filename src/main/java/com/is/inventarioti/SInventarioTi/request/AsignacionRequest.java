package com.is.inventarioti.SInventarioTi.request;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class AsignacionRequest {
    private Integer idEquipo;
    private Integer idEmpleado;
    private LocalDate fechaEntrega;
    private String observacionesEntrega;
}
