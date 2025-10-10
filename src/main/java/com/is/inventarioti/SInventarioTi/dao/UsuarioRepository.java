package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.Dto.UsuarioDTO;
import com.is.inventarioti.SInventarioTi.entity.Equipo;
import com.is.inventarioti.SInventarioTi.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Integer> {
    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.UsuarioDTO(u.id, u.nombre, u.email, r.nombreRol,s.nombre, s.id) " +
            "FROM Usuario u " +
            "LEFT JOIN u.roles r " +
            "LEFT JOIN u.sucursal s " +
            "ORDER BY u.nombre")
    List<UsuarioDTO> listarUsuariosConRolYSucursal();

    Optional<Usuario> findByEmailAndActivoTrue(String email);

    // LEFT JOIN FETCH para traer el usuario junto con los roles
    @Query("SELECT u FROM Usuario u LEFT JOIN FETCH u.roles WHERE u.id = :id")
    Optional<Usuario> findUsuarioConRolesById(@Param("id") Integer id);

    Usuario findByEmail(String email);
}
