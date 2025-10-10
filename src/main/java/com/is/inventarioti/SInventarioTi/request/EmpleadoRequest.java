package com.is.inventarioti.SInventarioTi.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmpleadoRequest {
    private Integer sucursalId;
    private String dni;
    private String nombres;
    private String apellidos;
    private Integer areaId;
    private Integer cargoId;
    private String estado;
}
