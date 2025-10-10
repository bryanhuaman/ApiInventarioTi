package com.is.inventarioti.SInventarioTi.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmpleadoResponse {
    private Integer id;
    private Integer sucursalId;
    private String dni;
    private String nombres;
    private String apellidos;
    private Integer areaId;
    private Integer cargoId;
    private String estado;
}
