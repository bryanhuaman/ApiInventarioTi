package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.UsuarioDTO;
import com.is.inventarioti.SInventarioTi.dao.UsuarioRepository;
import com.is.inventarioti.SInventarioTi.entity.Rol;
import com.is.inventarioti.SInventarioTi.entity.Usuario;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final BCryptPasswordEncoder passwordEncoder = new BCryptPasswordEncoder();

    @Transactional
    public Usuario registrarUsuario(Usuario usuario) {
        return usuarioRepository.save(usuario);
    }

    public List<UsuarioDTO> listarUsuariosConRolYSucursal() {
       return  usuarioRepository.listarUsuariosConRolYSucursal();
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
}