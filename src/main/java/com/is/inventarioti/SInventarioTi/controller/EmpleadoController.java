package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.EmpleadoDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEmpleadoDTO;
import com.is.inventarioti.SInventarioTi.service.EmpleadoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/empleados")
@AllArgsConstructor
public class EmpleadoController {

    private final EmpleadoService empleadoService;

    @GetMapping("/filtrar")
    public ResponseEntity<List<FiltroEmpleadoDTO>> filtrar(
            @RequestParam(required = false) Integer sucursalId,
            @RequestParam(required = false) Integer areaId,
            @RequestParam(required = false) Integer cargoId,
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) String texto
    ) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(empleadoService.obtenerEmpleadosFiltrados(sucursalId, areaId, cargoId, estado, texto));
    }

    @GetMapping("/listarActivos")
    public ResponseEntity<List<EmpleadoDTO>> obtenerEmpleadosActivos() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(empleadoService.obtenerEmpleadosActivos());
    }

}
