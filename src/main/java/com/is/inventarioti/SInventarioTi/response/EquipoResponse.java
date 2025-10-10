package com.is.inventarioti.SInventarioTi.response;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class EquipoResponse {
    private Integer id;
    private Integer idMarca;
    private Integer idModelo;
    private String numeroSerie;
    private String observaciones;
    private String proveedor;
    private Integer idSucursal;
    private String tipoAdquisicion;
    private Integer idTipoEquipo;
    private String estado;
    private String caracteristicas;
    private String codigoInventario;
    private LocalDate fechaAdquisicion;
    private LocalDate fechaRegistro;
}
