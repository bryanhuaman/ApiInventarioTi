package com.is.inventarioti.SInventarioTi.Dto;

import com.is.inventarioti.SInventarioTi.enums.EstadoAsignacion;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AsignacionFinalizadaDTO {
    private Integer id;
    private Integer equipoId;
    private Integer empleadoId;
    private LocalDate fechaEntrega;
    private LocalDate fechaDevolucion;
    private EstadoAsignacion estado;
    private String observacionesEntrega;
    private String observacionesDevolucion;
    private String actaDevolucionPath;
    private String actaFirmadaPath;
    private String imagenDevolucion1;
    private String imagenDevolucion2;
    private String imagenDevolucion3;

    private String codigoInventario;
    private String marcaNombre;
    private String modeloNombre;
    private String nombresEmpleado;
    private String apellidosEmpleado;


}
