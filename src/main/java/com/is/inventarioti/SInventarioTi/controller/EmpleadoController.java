package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.CargoDTO;
import com.is.inventarioti.SInventarioTi.Dto.EmpleadoDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEmpleadoDTO;
import com.is.inventarioti.SInventarioTi.entity.Empleado;
import com.is.inventarioti.SInventarioTi.entity.Equipo;
import com.is.inventarioti.SInventarioTi.enums.EstadoEmpleado;
import com.is.inventarioti.SInventarioTi.request.EmpleadoRequest;
import com.is.inventarioti.SInventarioTi.request.EquipoRequest;
import com.is.inventarioti.SInventarioTi.response.ApiResponse;
import com.is.inventarioti.SInventarioTi.response.EmpleadoResponse;
import com.is.inventarioti.SInventarioTi.response.EquipoResponse;
import com.is.inventarioti.SInventarioTi.service.EmpleadoService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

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
            @RequestParam(required = false) EstadoEmpleado estado,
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

    @PostMapping("/insertar")
    public ResponseEntity<ApiResponse<?>> insertarEmpleado(@RequestBody EmpleadoRequest request) {
        try {
            Empleado empleadoNuevo = empleadoService.guardarEmpleado(request);
            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(new ApiResponse<>(201, "Empleado agregado correctamente", empleadoNuevo));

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

    @GetMapping("/obtenerEmpleado/{id}")
    public ResponseEntity<?> obtenerEmpleadoPorId(@PathVariable Integer id) {
        Optional<Empleado> empleadoOpt = empleadoService.obtenerEmpleadoPorId(id);

        return empleadoOpt
                .<ResponseEntity<?>>map(empleado -> ResponseEntity.ok(new EmpleadoResponse(
                        empleado.getId(),
                        empleado.getSucursal() != null ? empleado.getSucursal().getId() : null,
                        empleado.getDni(),
                        empleado.getNombres(),
                        empleado.getApellidos(),
                        empleado.getArea() != null ? empleado.getArea().getId() : null,
                        empleado.getCargo() != null ? empleado.getCargo().getId() : null,
                        empleado.getEstado().name()
                )))
                .orElseGet(() -> ResponseEntity.status(HttpStatus.NOT_FOUND)
                        .body(Map.of("message", "Empleado no encontrado")));


    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<ApiResponse<?>> actualizarEmpleado(@PathVariable Integer id, @RequestBody EmpleadoRequest request) {
        try {
            Empleado empleadoNuevo = empleadoService.actualizarEmpleado(id, request);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(new ApiResponse<>(200, "Empleado actualizado correctamente", null));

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
    public ResponseEntity<List<EmpleadoDTO>> obtenerCargosPorArea(@PathVariable int sucursalId) {
        return ResponseEntity.status(HttpStatus.OK)
                .body(empleadoService.obtenerEmpleadosPorSucursal(sucursalId));
    }

}
