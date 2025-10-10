package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.*;
import com.is.inventarioti.SInventarioTi.entity.Asignacion;
import com.is.inventarioti.SInventarioTi.enums.EstadoAsignacion;
import com.is.inventarioti.SInventarioTi.request.AsignacionActasRequest;
import com.is.inventarioti.SInventarioTi.request.AsignacionRequest;
import com.is.inventarioti.SInventarioTi.request.EquipoRequest;
import com.is.inventarioti.SInventarioTi.response.AsignacionResponse;
import com.is.inventarioti.SInventarioTi.service.AsignacionService;
import lombok.AllArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import java.util.Optional;

@RestController
@RequestMapping("api/v1/asignacion")
@AllArgsConstructor
public class AsignacionController {

    private final AsignacionService asignacionService;

    @GetMapping("/filtro")
    public ResponseEntity<List<AsignacionesFiltroDTO>> filtroAsignaciones(@RequestParam(required = false) Integer sucursalId,
                                                   @RequestParam(required = false) Integer empleadoId,
                                                   @RequestParam(required = false) Integer equipoId,
                                                   @RequestParam(required = false) EstadoAsignacion estado,
                                                   @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaDesde,
                                                   @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate fechaHasta){
        return ResponseEntity.status(HttpStatus.OK)
                .body(asignacionService.listarAsignacionesfiltro(sucursalId, empleadoId, equipoId, estado, fechaDesde, fechaHasta));
    }

    @PostMapping("/crear")
    public ResponseEntity<?> crearAsignacion(@RequestBody AsignacionRequest request) {
        try {
            AsignacionResponse response = asignacionService.crearAsignacion(request);
            return ResponseEntity.status(HttpStatus.CREATED).body(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AsignacionResponse(null,500,"Error al crear la asignación" +e.getMessage(), null ));
        }
    }

    @GetMapping("/obtenerfinaasignacion/{id}")
    public ResponseEntity<?> obtenerAsignacionFinalizada(@PathVariable Integer id) {
        Optional<AsignacionFinalizadaDTO> asignacionFinalizadaDTO = asignacionService.obtenerAsignacionFinalizada(id);

        if (asignacionFinalizadaDTO.isEmpty()) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "No se encontró una asignación finalizada con el ID " + id));
        }

        return ResponseEntity.ok(asignacionFinalizadaDTO);
    }

    @GetMapping("/asignaciondetalle/{id}")
    public ResponseEntity<?> obtenerAsignacionDetalle(@PathVariable Integer id) {
        Optional<AsignacionDetalleDTO> asignacionDetalleDTO = asignacionService.obtenerDetalleAsignacion(id);

        if (asignacionDetalleDTO.isEmpty()) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "No se encontró una asignación  con el ID " + id));
        }

        return ResponseEntity.ok(asignacionDetalleDTO);
    }

    @GetMapping("/asignacionDevolucion/{id}")
    public ResponseEntity<?> obtenerAsignacionDevolucion(@PathVariable Integer id) {
        Optional<AsignacionDetalleDevolucionDTO> asignacion = asignacionService.obtenerAsignacionDevolucion(id);

        if (asignacion.isEmpty()) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "No se encontró una asignación  con el ID " + id));
        }

        return ResponseEntity.ok(asignacion);
    }

    @GetMapping("/imagenes/{id}")
    public ResponseEntity<?> obtenerImagenes(@PathVariable Integer id) {
        Optional<ImagenesDTO> imagenes = asignacionService.obtenerImagenesDevolucion(id);

        if (imagenes.isEmpty()) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "No se encontró una asignación  con el ID " + id));
        }

        return ResponseEntity.ok(imagenes);
    }

    @GetMapping("/buscarequipoid/{id}")
    public ResponseEntity<?> obtenerEquipoId(@PathVariable Integer id) {
        AsignacionFinalizadaDTO asignacion = asignacionService.obtenerIdEquipo(id);

        if (asignacion == null) {
            return ResponseEntity.status(404)
                    .body(Map.of("error", "No se encontró una asignación  con el ID " + id));
        }

        return ResponseEntity.ok(asignacion);
    }

    @PutMapping("devolucion/{id}")
    public ResponseEntity<?> actualizarDevolucion(
            @PathVariable Integer id,
            @RequestBody AsignacionDevolucionDTO dto
    ) {
        try {
            Asignacion asignacionActualizada = asignacionService.actualizarDevolucion(id, dto);
            //return ResponseEntity.ok(asignacionActualizada);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new AsignacionResponse(null,200,"Devolucion realizada con exito", null ));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new AsignacionResponse(null,404,"Error Not Found", null ));
            //return ResponseEntity.status(404).body(e.getMessage());
        } catch (Exception e) {
            //return ResponseEntity.status(500).body("Error al actualizar la devolución: " + e.getMessage());
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new AsignacionResponse(null,500,"Error internal server error", null ));
        }
    }

    @PutMapping("/actualizaractas/{id}")
    public ResponseEntity<AsignacionResponse> actualizarAsignacionActas(@PathVariable Integer id, @RequestBody AsignacionActasRequest request) {
        try {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(asignacionService.subirActasFirmadas(id,request));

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
