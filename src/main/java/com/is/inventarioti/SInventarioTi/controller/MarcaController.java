package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.entity.Marca;
import com.is.inventarioti.SInventarioTi.service.MarcaService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/marca")
@AllArgsConstructor
public class MarcaController {

    private final MarcaService marcaService;

    @GetMapping("/listar")
    public ResponseEntity<List<Marca>> listarMarcas() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(marcaService.listarMarcas());
    }

    @GetMapping("/listarActivas")
    public ResponseEntity<List<Marca>> listarMarcasActivas() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(marcaService.listarMarcasActivas());
    }
}
