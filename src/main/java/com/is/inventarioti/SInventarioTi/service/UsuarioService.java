package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.UsuarioDTO;
import com.is.inventarioti.SInventarioTi.Security.PasswordUtils;
import com.is.inventarioti.SInventarioTi.dao.RolRepository;
import com.is.inventarioti.SInventarioTi.dao.SucursalRepository;
import com.is.inventarioti.SInventarioTi.dao.UsuarioRepository;
import com.is.inventarioti.SInventarioTi.entity.Equipo;
import com.is.inventarioti.SInventarioTi.entity.Rol;
import com.is.inventarioti.SInventarioTi.entity.Sucursal;
import com.is.inventarioti.SInventarioTi.entity.Usuario;
import com.is.inventarioti.SInventarioTi.request.CambiarPasswordRequest;
import com.is.inventarioti.SInventarioTi.request.UsuarioRequest;
import com.is.inventarioti.SInventarioTi.response.UsuarioResponse;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final RolRepository rolRepository;
    private final SucursalRepository sucursalRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();


    public List<UsuarioDTO> listarUsuariosConRolYSucursal() {
        return usuarioRepository.listarUsuariosConRolYSucursal();
    }

    public UsuarioDTO login(String email, String rawPassword) {
        return usuarioRepository.findByEmailAndActivoTrue(email)
                .filter(usuario -> passwordEncoder.matches(rawPassword, usuario.getPassword()))
                .map(usuario -> new UsuarioDTO(
                        usuario.getId(),
                        usuario.getNombre(),
                        usuario.getEmail(),
                        usuario.getRoles().stream()
                                .findFirst()
                                .map(r -> r.getNombreRol())
                                .orElse("Sin rol"),
                        usuario.getSucursal() != null ? usuario.getSucursal().getNombre() : "Todas",
                        usuario.getSucursal() != null ? usuario.getSucursal().getId() : null
                ))
                .orElse(null);
    }

    @Transactional
    public Usuario crearUsuario(UsuarioRequest request) {

        Usuario existente = usuarioRepository.findByEmail(request.getEmail());

        if (existente != null) {
            throw new IllegalArgumentException("El email ya esta en uso");
        }

        // 2. Buscar rol
        Rol rol = rolRepository.findById(request.getRolId())
                .orElseThrow(() -> new RuntimeException("Rol no encontrado"));

        // 3. Encriptar contraseña (equivalente a password_hash)
        String passwordHash = passwordEncoder.encode(request.getPassword());

        // 4. Crear usuario
        Usuario nuevo = new Usuario();
        nuevo.setNombre(request.getNombre());
        nuevo.setEmail(request.getEmail());
        nuevo.setPassword(passwordHash);
        nuevo.setActivo(true);
        nuevo.setFechaCreacion(LocalDateTime.now());
        nuevo.setSucursal(
                Optional.ofNullable(request.getSucursalId())
                        .flatMap(sucursalRepository::findById)
                        .orElse(null));

        // 5. Asignar rol
        nuevo.setRoles(Set.of(rol));

        // 6. Guardar
        return usuarioRepository.save(nuevo);
    }

    public UsuarioResponse obtenerUsuarioPorId(Integer id) {
        return usuarioRepository.findUsuarioConRolesById(id)
                .map(usuario -> UsuarioResponse.builder()
                        .id(usuario.getId())
                        .nombre(usuario.getNombre())
                        .email(usuario.getEmail())
                        .activo(usuario.getActivo())
                        .sucursalId(usuario.getSucursal() != null ? usuario.getSucursal().getId() : null)
                        .rolId(usuario.getRoles() != null && !usuario.getRoles().isEmpty()
                                ? usuario.getRoles().iterator().next().getId()
                                : null)
                        .build())
                .orElse(null);

    }

    @Transactional
    public boolean actualizarUsuario(Integer idUsuario, UsuarioRequest request) {

        Usuario existente = usuarioRepository.findByEmail(request.getEmail());

        if (existente != null && !Objects.equals(existente.getId(), idUsuario)) {
            throw new IllegalArgumentException("El email ya esta en uso");
        }


        Usuario usuario = usuarioRepository.findById(idUsuario)
                .orElseThrow(() -> new IllegalArgumentException("Usuario no encontrado"));

        usuario.setNombre(request.getNombre());
        usuario.setEmail(request.getEmail());
        usuario.setActivo(request.getActivo());
        usuario.setSucursal(Optional.ofNullable(request.getSucursalId())
                    .flatMap(sucursalRepository::findById)
                    .orElse(null));


        // Limpiar roles anteriores
        usuario.getRoles().clear();

        // Agregar nuevo rol
        Rol rol = rolRepository.findById(request.getRolId())
                .orElseThrow(() -> new IllegalArgumentException("Rol no encontrado"));
        usuario.getRoles().add(rol);

        usuarioRepository.save(usuario);
        return  true;

    }

    @Transactional
    public boolean cambiarPassword(Integer id, CambiarPasswordRequest request) {
        Usuario usuario = usuarioRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        // Verificar contraseña actual
        if (!PasswordUtils.matches(request.getPasswordActual(), usuario.getPassword())) {
            throw new IllegalArgumentException("La contraseña actual es incorrecta.");
        }

        // Validar nuevas contraseñas
        if (request.getPasswordNueva() == null ||
                request.getPasswordConfirmar() == null ||
                !request.getPasswordNueva().equals(request.getPasswordConfirmar())) {
            return false;
        }

        // Actualizar contraseña
        usuario.setPassword(PasswordUtils.hash(request.getPasswordNueva()));
        usuarioRepository.save(usuario);
        return true;
    }

}
