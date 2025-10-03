package com.is.inventarioti.SInventarioTi.Dto;

import com.is.inventarioti.SInventarioTi.enums.EstadoModelo;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor
@Data
public class ModeloDTO {
    private Integer id;
    private String nombre;
    private EstadoModelo estado;
    private String marca_nombre;


}
