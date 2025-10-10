package com.is.inventarioti.SInventarioTi.controller;

import com.is.inventarioti.SInventarioTi.Dto.UsuarioDTO;
import com.is.inventarioti.SInventarioTi.entity.Equipo;
import com.is.inventarioti.SInventarioTi.entity.Usuario;
import com.is.inventarioti.SInventarioTi.request.CambiarPasswordRequest;
import com.is.inventarioti.SInventarioTi.request.LoginRequest;
import com.is.inventarioti.SInventarioTi.request.UsuarioRequest;
import com.is.inventarioti.SInventarioTi.response.ApiResponse;
import com.is.inventarioti.SInventarioTi.response.EquipoResponse;
import com.is.inventarioti.SInventarioTi.response.UsuarioResponse;
import com.is.inventarioti.SInventarioTi.service.UsuarioService;
import lombok.AllArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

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

    @PostMapping("/crear")
    public ResponseEntity<?> crearUsuario(@RequestBody UsuarioRequest request) {
        try {
            Usuario usuario = usuarioService.crearUsuario(request);

            return ResponseEntity.status(HttpStatus.CREATED)
                    .body(Map.of(
                            "status", 201,
                            "mensaje", "Usuario creado correctamente",
                            "usuario", Map.of(
                                    "id", usuario.getId(),
                                    "nombre", usuario.getNombre(),
                                    "email", usuario.getEmail()
                            )
                    ));
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of(
                            "status", 400,
                            "mensaje", e.getMessage()
                    ));
        }
    }

    @GetMapping("obtenerusuario/{id}")
    public ResponseEntity<UsuarioResponse> obtenerUsuario(@PathVariable Integer id) {
        try {
            UsuarioResponse usuarioresp = usuarioService.obtenerUsuarioPorId(id);

            return ResponseEntity.status(HttpStatus.OK)
                    .body(usuarioresp);
        } catch (RuntimeException e) {
            return ResponseEntity.notFound().build();
        }
    }

    @PutMapping("/actualizar/{id}")
    public ResponseEntity<?> actualizarUsuario(
            @PathVariable Integer id,
            @RequestBody UsuarioRequest request) {

        try {
            boolean actualizado = usuarioService.actualizarUsuario(id, request);

            if (actualizado) {
                return ResponseEntity.ok(Map.of(
                        "status", 200,
                        "mensaje", "Usuario actualizado correctamente"
                ));
            } else {
                return ResponseEntity.status(HttpStatus.NOT_FOUND).body(Map.of(
                        "status", 404,
                        "mensaje", "Usuario no encontrado"
                ));
            }

        } catch (IllegalArgumentException e) {
            return ResponseEntity.badRequest().body(Map.of(
                    "status", 400,
                    "mensaje", e.getMessage()
            ));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(Map.of(
                    "status", 500,
                    "mensaje", "Error al actualizar el usuario: " + e.getMessage()
            ));
        }
    }

    @PutMapping("/cambiarpassword/{id}")
    public ResponseEntity<?> cambiarPassword(
            @PathVariable Integer id,
            @RequestBody CambiarPasswordRequest request) {
        try {
            boolean actualizado = usuarioService.cambiarPassword(id, request);
            if (actualizado) {
                return ResponseEntity.ok(Map.of(
                        "status", 200,
                        "mensaje", "¡Contraseña actualizada con éxito!"
                ));
            } else {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                        .body(Map.of(
                                "status", 400,
                                "mensaje", "La nueva contraseña no coincide o está vacía."
                        ));
            }
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(Map.of("status", 400, "mensaje", e.getMessage()));
        } catch (RuntimeException e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("status", 404, "mensaje", e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(Map.of("status", 500, "mensaje", "Error inesperado al cambiar la contraseña."));
        }
    }

}
