package com.is.inventarioti.SInventarioTi.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EmpleadoDTO {
    private Integer id;
    private String nombres;
    private String apellidos;
}
