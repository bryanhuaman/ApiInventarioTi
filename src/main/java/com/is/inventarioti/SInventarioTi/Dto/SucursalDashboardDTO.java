package com.is.inventarioti.SInventarioTi.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class SucursalDashboardDTO {
    private String sucursalnombre;
    private Long totalEquipos;
    private Long totalEmpleados;

}
