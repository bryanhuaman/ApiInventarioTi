package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.entity.*;
import com.is.inventarioti.SInventarioTi.service.*;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("api/v1/catalogo")
@AllArgsConstructor
public class CatalogoController {

    private final CatalogoService catalogoService;
    private final SucursalService sucursalService;
    private final AreaService areaService;
    private final CargoService cargoService;
    private final MarcaService marcaService;
    private final ModeloService modeloService;
    private final TipoEquipoService tipoEquipoService;

    @PutMapping("/EditEstado")
    public ResponseEntity<?> cambiarEstado(
            @RequestParam String action,
            @RequestParam Integer id,
            @RequestParam String type

    ) {
        try {
            catalogoService.cambiarEstado(action, id, type);
            return ResponseEntity.status(HttpStatus.OK)
                    .body("Estado actualizado correctamente");
        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/agregar")
    public ResponseEntity<?> agregarElemento(@RequestBody Map<String, Object> payload) {
        try {
            String catalogo = (String) payload.get("catalogo");
            Map<String, Object> data = (Map<String, Object>) payload.get("data");

            catalogoService.agregarElemento(catalogo, data);
            return ResponseEntity.status(HttpStatus.OK)
                    .body(Map.of("message", "Elemento agregado correctamente."));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("error", e.getMessage()));
        }
    }

    // ----------------- SUCURSAL -----------------
    @PutMapping("/sucursal/{id}")
    public ResponseEntity<Sucursal> actualizarSucursal(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(sucursalService.update(id, payload));
    }

    @GetMapping("/sucursal/{id}")
    public ResponseEntity<Sucursal> obtenerSucursal(@PathVariable Integer id) {
        return ResponseEntity.ok(sucursalService.findById(id));
    }

    // ----------------- ÁREA -----------------
    @PutMapping("/area/{id}")
    public ResponseEntity<Area> actualizarArea(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(areaService.update(id, payload));
    }

    @GetMapping("/area/{id}")
    public ResponseEntity<Area> obtenerArea(@PathVariable Integer id) {
        return ResponseEntity.ok(areaService.findById(id));
    }

    // ----------------- CARGO -----------------
    @PutMapping("/cargo/{id}")
    public ResponseEntity<Cargo> actualizarCargo(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(cargoService.update(id, payload));
    }

    @GetMapping("/cargo/{id}")
    public ResponseEntity<Cargo> obtenerCargo(@PathVariable Integer id) {
        return ResponseEntity.ok(cargoService.findById(id));
    }

    // ----------------- MARCA -----------------
    @PutMapping("/marca/{id}")
    public ResponseEntity<Marca> actualizarMarca(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(marcaService.update(id, payload));
    }

    @GetMapping("/marca/{id}")
    public ResponseEntity<Marca> obtenerMarca(@PathVariable Integer id) {
        return ResponseEntity.ok(marcaService.findById(id));
    }

    // ----------------- MODELO -----------------
    @PutMapping("/modelo/{id}")
    public ResponseEntity<Modelo> actualizarModelo(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(modeloService.update(id, payload));
    }

    @GetMapping("/modelo/{id}")
    public ResponseEntity<Modelo> obtenerModelo(@PathVariable Integer id) {
        return ResponseEntity.ok(modeloService.findById(id));
    }

    // ----------------- TIPO EQUIPO -----------------
    @PutMapping("/tipo/{id}")
    public ResponseEntity<TipoEquipo> actualizarTipoEquipo(
            @PathVariable Integer id,
            @RequestBody Map<String, Object> payload) {
        return ResponseEntity.ok(tipoEquipoService.update(id, payload));
    }

    @GetMapping("/tipo/{id}")
    public ResponseEntity<TipoEquipo> obtenerTipoEquipo(@PathVariable Integer id) {
        return ResponseEntity.ok(tipoEquipoService.findById(id));
    }

}
