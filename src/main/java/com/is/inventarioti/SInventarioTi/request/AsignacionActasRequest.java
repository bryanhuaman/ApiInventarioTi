package com.is.inventarioti.SInventarioTi.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AsignacionActasRequest {
    private String actaDevolucionPath;
    private String actaFirmadaPath;
}
