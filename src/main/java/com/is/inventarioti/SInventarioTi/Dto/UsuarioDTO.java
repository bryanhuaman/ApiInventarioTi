package com.is.inventarioti.SInventarioTi.Dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@AllArgsConstructor
@Data
public class UsuarioDTO {
    private Integer id;
    private String nombre;
    private String email;
    private String nombre_rol;
    private String nombre_sucursal;
    private Integer id_sucursal;
}
