package com.is.inventarioti.SInventarioTi.Dto;

import com.is.inventarioti.SInventarioTi.enums.EstadoAsignacion;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AsignacionesFiltroDTO {
    private Integer idAsignacion;
    private String fechaEntrega;
    private String fechaDevolucion;
    private EstadoAsignacion estadoAsignacion;
    private String actaFirmadaPath;
    private String actaDevolucionPath;
    private String codigoInventario;
    private String marcaNombre;
    private String modeloNombre;
    private String nombresEmpleado;
    private String apellidosEmpleado;
    private String sucursalNombre;
}
