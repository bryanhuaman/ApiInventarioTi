package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.entity.Area;
import com.is.inventarioti.SInventarioTi.service.AreaService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/area")
@AllArgsConstructor
public class AreaController {

    private final AreaService areaService;

    @GetMapping("/listar")
    public ResponseEntity<List<Area>> listarAreas(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(areaService.listarAreas());
    }

    @GetMapping("/listarActivos")
    public ResponseEntity<List<Area>> listarAreasActivos(){
        return ResponseEntity.status(HttpStatus.OK)
                .body(areaService.listarAreasActivas());
    }
}
