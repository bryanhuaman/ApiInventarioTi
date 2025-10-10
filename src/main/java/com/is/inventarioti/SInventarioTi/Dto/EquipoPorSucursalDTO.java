package com.is.inventarioti.SInventarioTi.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class EquipoPorSucursalDTO {
    private Integer id;
    private String codigo_inventario;
    private String marca_nombre;
    private String modelo_nombre;
}
