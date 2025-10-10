package com.is.inventarioti.SInventarioTi.Dto;

import com.is.inventarioti.SInventarioTi.enums.EstadoEmpleado;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FiltroEmpleadoDTO {
    private Integer id;
    private String dni;
    private String nombres;
    private String apellidos;
    private EstadoEmpleado estado;
    private String cargoNombre;
    private String areaNombre;
    private String sucursalNombre;
}
