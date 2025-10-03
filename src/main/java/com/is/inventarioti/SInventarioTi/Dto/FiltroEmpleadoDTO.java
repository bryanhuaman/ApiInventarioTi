package com.is.inventarioti.SInventarioTi.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FiltroEmpleadoDTO {
    private Integer id;
    private String dni;
    private String nombres;
    private String apellidos;
    private String estado;
    private String cargoNombre;
    private String areaNombre;
    private String sucursalNombre;
}
