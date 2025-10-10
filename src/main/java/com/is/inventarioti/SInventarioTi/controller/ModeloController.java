package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.ModeloDTO;
import com.is.inventarioti.SInventarioTi.entity.Modelo;
import com.is.inventarioti.SInventarioTi.service.ModeloService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/modelo")
@AllArgsConstructor
public class ModeloController {

    private final ModeloService modeloService;

    @GetMapping("/listarConMarca")
    public ResponseEntity<List<ModeloDTO>> listarConMarca() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(modeloService.listarModelos());
    }

    @GetMapping("/marca/{marcaId}")
    public ResponseEntity<List<ModeloDTO>> obtenerModelosActivosPorMarca(@PathVariable int marcaId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(modeloService.obtenerModelosActivosPorMarca(marcaId));
    }
}
