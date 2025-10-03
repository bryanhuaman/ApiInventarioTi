package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.SucursalDashboardDTO;
import com.is.inventarioti.SInventarioTi.entity.Sucursal;
import com.is.inventarioti.SInventarioTi.service.SucursalService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("api/v1/sucursal")
@AllArgsConstructor
public class SucursalController {

    private final SucursalService sucursalService;

    @GetMapping("/listar")
    public ResponseEntity<List<Sucursal>> listarSucursales() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(sucursalService.listarSucursal());
    }

    @GetMapping("/listarPorEstado")
    public ResponseEntity<List<Sucursal>> listarSucursalesPorEstado() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(sucursalService.listarSucursalPorEstado());
    }

    // --- Gráfico 2 ---
    @GetMapping("/sucursalesDashboard")
    public List<SucursalDashboardDTO> obtenerResumen() {
        return sucursalService.obtenerResumen();
    }
}
