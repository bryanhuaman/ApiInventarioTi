package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface RolRepository extends JpaRepository<Rol, Integer> {

    List<Rol> findAllByOrderByNombreRolAsc();
}
