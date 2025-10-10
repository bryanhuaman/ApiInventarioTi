package com.is.inventarioti.SInventarioTi.response;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AsignacionResponse  {
    private Integer idAsignacion;
    private Integer status;
    private String mensaje;
    private String estado;
}
