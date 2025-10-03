package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.entity.TipoEquipo;
import com.is.inventarioti.SInventarioTi.service.TipoEquipoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/tipoequipo")
@AllArgsConstructor
public class TipoEquipoController {

    private final TipoEquipoService tipoEquipoService;

    @GetMapping("/listar")
    public ResponseEntity<List<TipoEquipo>> listarTiposEquipos(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(tipoEquipoService.listarTiposEquipos());
    }

    @GetMapping("/listarActivos")
    public ResponseEntity<List<TipoEquipo>> listarTiposEquiposActivos(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(tipoEquipoService.listarTiposEquiposActivos());
    }


}
