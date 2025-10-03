package com.is.inventarioti.SInventarioTi.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class FiltroEquipoDTO {
    private Integer id;
    private String codigoInventario;
    private String numeroSerie;
    private String estado;
    private String fechaAdquisicion;
    private String tipoNombre;
    private String marcaNombre;
    private String modeloNombre;
    private String sucursalNombre;
}
