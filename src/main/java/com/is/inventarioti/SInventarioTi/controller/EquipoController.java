package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.EquipoDTO;
import com.is.inventarioti.SInventarioTi.Dto.EquipoDashboardDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEquipoDTO;
import com.is.inventarioti.SInventarioTi.service.EquipoService;
import lombok.AllArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("api/v1/equipo")
@AllArgsConstructor
public class EquipoController {

    private final EquipoService equipoService;


    @GetMapping("/filtro")
    public ResponseEntity<List<FiltroEquipoDTO>> filtrarEquipos(@RequestParam(required = false) Integer sucursalId,
                                                                @RequestParam(required = false) Integer tipoId,
                                                                @RequestParam(required = false) Integer marcaId,
                                                                @RequestParam(required = false) String estado,
                                                                @RequestParam(required = false) String codigoInventario,
                                                                @RequestParam(required = false) String numeroSerie,
                                                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaDesde,
                                                                @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaHasta) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(equipoService.obtenerEquiposFiltrados(sucursalId, tipoId, marcaId, estado, codigoInventario, numeroSerie, fechaDesde, fechaHasta));
    }

    @GetMapping("/listarEquiposActivosCodigos")
    public ResponseEntity<List<EquipoDTO>> listarEquiposActivosCodigos() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(equipoService.listarEquiposActivosCodigos());
    }

    // --- Gráfico 1 ---
    @GetMapping("/equiposPorTipo")
    public ResponseEntity<List<EquipoDashboardDTO>> equiposPorTipo(
            @RequestParam(required = false) Integer idSucursal,
            @RequestParam(defaultValue = "false") boolean esAdminGeneral
    ) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(equipoService.equiposPorTipo(idSucursal, esAdminGeneral));
    }

    @GetMapping("/total")
    public ResponseEntity<Map<String, Long>> totalEquipos(@RequestParam(value = "idSucursal", required = false) Long idSucursal) {
        long total = equipoService.obtenerTotalEquipos(idSucursal);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("total", total));
    }

    @GetMapping("/totalAsignados")
    public ResponseEntity<Map<String, Long>> totalEquiposAsignados(@RequestParam(value = "idSucursal", required = false) Long idSucursal) {
        long total = equipoService.obtenerTotalEquiposAsignados(idSucursal);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("total", total));
    }

    @GetMapping("/totalDisponibles")
    public ResponseEntity<Map<String, Long>> totalEquiposDisponibles(@RequestParam(value = "idSucursal", required = false) Long idSucursal) {
        long total = equipoService.obtenerTotalEquiposDisponibles(idSucursal);
        return ResponseEntity.status(HttpStatus.OK)
                .body(Map.of("total", total));
    }

}
