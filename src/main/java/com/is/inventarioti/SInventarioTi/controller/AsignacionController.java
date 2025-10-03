package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.AsignacionesFiltroDTO;
import com.is.inventarioti.SInventarioTi.service.AsignacionService;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("api/v1/asignacion")
@AllArgsConstructor
public class AsignacionController {

    private final AsignacionService asignacionService;

    @GetMapping("/filtro")
    public ResponseEntity<List<AsignacionesFiltroDTO>> filtroAsignaciones(@RequestParam(required = false) Integer sucursalId,
                                                   @RequestParam(required = false) Integer empleadoId,
                                                   @RequestParam(required = false) Integer equipoId,
                                                   @RequestParam(required = false) String estado,
                                                   @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaDesde,
                                                   @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaHasta){
        return ResponseEntity.status(HttpStatus.OK)
                .body(asignacionService.listarAsignacionesfiltro(sucursalId, empleadoId, equipoId, estado, fechaDesde, fechaHasta));
    }
}
