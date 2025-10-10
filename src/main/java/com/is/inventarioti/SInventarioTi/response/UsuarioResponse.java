package com.is.inventarioti.SInventarioTi.response;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class UsuarioResponse {
    private Integer id;
    private String nombre;
    private String email;
    private Integer sucursalId;
    private Integer rolId;
    private boolean activo;


}
