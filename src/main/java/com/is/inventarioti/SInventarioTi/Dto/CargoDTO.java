package com.is.inventarioti.SInventarioTi.Dto;

import com.is.inventarioti.SInventarioTi.enums.EstadoCargo;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class CargoDTO {
    private Integer id;
    private String nombre;
    private EstadoCargo estado;
    private String area_nombre;
}
