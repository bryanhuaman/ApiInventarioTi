package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.UsuarioDTO;
import com.is.inventarioti.SInventarioTi.request.LoginRequest;
import com.is.inventarioti.SInventarioTi.service.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("api/v1/usuarios")
@AllArgsConstructor
public class UsuarioController {

    private final UsuarioService usuarioService;

    @GetMapping("/listarConRolYSucursal")
    public ResponseEntity<List<UsuarioDTO>> listarUsuariosConRolYSucursal() {
        return ResponseEntity.status(HttpStatus.OK)
                .body(usuarioService.listarUsuariosConRolYSucursal());
    }

    @PostMapping("/login")
    public ResponseEntity<UsuarioDTO> login(@RequestBody LoginRequest request) {
        UsuarioDTO usuario = usuarioService.login(request.getEmail(), request.getPassword());
        if (usuario != null) {
            return ResponseEntity.status(HttpStatus.OK)
                    .body(usuario);
        }
        return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
    }

}
