package com.is.inventarioti.SInventarioTi.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class UsuarioRequest {
    private String nombre;
    private String email;
    private String password;
    private Integer sucursalId;
    private Boolean activo;
    private Integer RolId;
}
