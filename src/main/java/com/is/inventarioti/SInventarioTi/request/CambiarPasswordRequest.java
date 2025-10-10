package com.is.inventarioti.SInventarioTi.request;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class CambiarPasswordRequest {

    private String passwordActual;
    private String passwordNueva;
    private String passwordConfirmar;
}
