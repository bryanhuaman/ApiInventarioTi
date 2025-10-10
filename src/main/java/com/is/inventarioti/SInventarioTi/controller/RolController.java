package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.entity.Rol;
import com.is.inventarioti.SInventarioTi.service.RolService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/v1/roles")
@AllArgsConstructor
public class RolController {

    private final RolService rolService;


    @GetMapping("/listar")
    public ResponseEntity<List<Rol>> obtenerRoles() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(rolService.obtenerRoles());

    }
}
