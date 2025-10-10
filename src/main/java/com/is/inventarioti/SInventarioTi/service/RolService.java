package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.dao.RolRepository;
import com.is.inventarioti.SInventarioTi.entity.Rol;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class RolService {

    private final RolRepository rolRepository;


    public List<Rol> obtenerRoles() {
        return rolRepository.findAllByOrderByNombreRolAsc();
    }
}
