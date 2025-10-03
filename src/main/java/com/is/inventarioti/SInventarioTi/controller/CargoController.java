package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.CargoDTO;
import com.is.inventarioti.SInventarioTi.entity.Cargo;
import com.is.inventarioti.SInventarioTi.service.CargoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/cargo")
@AllArgsConstructor
public class CargoController {

    private final CargoService cargoService;

    @GetMapping("/listarConArea")
    public ResponseEntity<List<CargoDTO>> listarConArea() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cargoService.listarConArea());
    }

    @GetMapping("/listarActivos")
    public ResponseEntity<List<CargoDTO>> listarCargosActivos() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(cargoService.listarCargosActivos());
    }


}
