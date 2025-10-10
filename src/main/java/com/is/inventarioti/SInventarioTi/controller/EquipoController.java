package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.EquipoDTO;
import com.is.inventarioti.SInventarioTi.Dto.EquipoDashboardDTO;
import com.is.inventarioti.SInventarioTi.Dto.EquipoPorSucursalDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEquipoDTO;
import com.is.inventarioti.SInventarioTi.entity.Equipo;
import com.is.inventarioti.SInventarioTi.enums.EstadoEquipo;
import com.is.inventarioti.SInventarioTi.request.EquipoRequest;
import com.is.inventarioti.SInventarioTi.response.ApiResponse;
import com.is.inventarioti.SInventarioTi.response.AsignacionResponse;
import com.is.inventarioti.SInventarioTi.response.EquipoResponse;
import com.is.inventarioti.SInventarioTi.service.EquipoService;
import lombok.AllArgsConstructor;
import org.apache.coyote.Response;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    @PostMapping("/insertar")
    public ResponseEntity<ApiResponse<?>> insertarEquipo(@RequestBody EquipoRequest request) {
        try {
            Equipo equipoNuevo = equipoService.guardarEquipo(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(201, "Equipo agregado correctamente", equipoNuevo));

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(400, ex.getMessage(), null));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, ex.getMessage(), null));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(404, ex.getMessage(), null));
        }
    }

    @GetMapping("/obtenerEquipo/{id}")
    public ResponseEntity<?> obtenerEquipoPorId(@PathVariable Integer id) {
        Optional<Equipo> equipoOpt = equipoService.obtenerEquipoPorId(id);

        return equipoOpt
                .<ResponseEntity<?>>map(equipo -> ResponseEntity.ok(new EquipoResponse(
                        equipo.getId(),
                        equipo.getMarca() != null ? equipo.getMarca().getId() : null,
                        equipo.getModelo() != null ? equipo.getModelo().getId() : null,
                        equipo.getNumeroSerie(),
                        equipo.getObservaciones(),
                        equipo.getProveedor(),
                        equipo.getSucursal() != null ? equipo.getSucursal().getId() : null,
                        equipo.getTipoAdquisicion() != null ? equipo.getTipoAdquisicion().name() : null,
                        equipo.getTipoEquipo() != null ? equipo.getTipoEquipo().getId() : null,
                        equipo.getEstado(),
                        equipo.getCaracteristicas(),
                        equipo.getCodigoInventario(),
                        equipo.getFechaAdquisicion(),
                        equipo.getFechaRegistro()
                )))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Equipo no encontrado")));


    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<ApiResponse<?>> actualizarEquipo(@PathVariable Integer id, @RequestBody EquipoRequest request) {
        try {
            Equipo equipoNuevo = equipoService.actualizarEquipo(id, request);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ApiResponse<>(200, "Equipo actualizado correctamente", null));

        } catch (IllegalArgumentException ex) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponse<>(400, ex.getMessage(), null));
        } catch (RuntimeException ex) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponse<>(404, ex.getMessage(), null));
        } catch (Exception ex) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponse<>(404, ex.getMessage(), null));
        }
    }

    @GetMapping("/sucursal/{sucursalId}")
    public ResponseEntity<?> obtenerEquiposDisponibles(@PathVariable Integer sucursalId) {
        try {
            List<EquipoPorSucursalDTO> equipos = equipoService.obtenerEquiposDisponiblesPorSucursal(sucursalId);
            return ResponseEntity.ok(equipos);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("message", "Error al obtener equipos disponibles", "error", e.getMessage()));
        }
    }

    @PutMapping("/actualizarestadoequipo/{id}")
    public ResponseEntity<AsignacionResponse> obtenerEquiposDisponibles(@PathVariable Integer id, @RequestBody EquipoRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(equipoService.actualizarEstadoEquipo(id,request));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AsignacionResponse(
                            null,
                            500,
                            "Error en el servidor" + id,
                            null
                    ));
        }
    }

}
