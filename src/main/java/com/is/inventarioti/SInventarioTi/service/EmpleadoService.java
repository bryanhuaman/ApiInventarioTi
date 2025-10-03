package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.EmpleadoDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEmpleadoDTO;
import com.is.inventarioti.SInventarioTi.dao.EmpleadoRepository;
import com.is.inventarioti.SInventarioTi.entity.Empleado;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;


    @Transactional
    public Empleado registrarEmpleado(Empleado empleado){
        return empleadoRepository.save(empleado);
    }

    public List<FiltroEmpleadoDTO> obtenerEmpleadosFiltrados(
            Integer sucursalId, Integer areaId, Integer cargoId,
            String estado, String texto
    ) {
        return empleadoRepository.filtrarEmpleados(sucursalId, areaId, cargoId, estado, texto);
    }

    public List<EmpleadoDTO> obtenerEmpleadosActivos() {
        return empleadoRepository.findEmpleadosActivos();
    }
}
