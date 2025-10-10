package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.CargoDTO;
import com.is.inventarioti.SInventarioTi.Dto.EmpleadoDTO;
import com.is.inventarioti.SInventarioTi.Dto.EquipoPorSucursalDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEmpleadoDTO;
import com.is.inventarioti.SInventarioTi.dao.AreaRepository;
import com.is.inventarioti.SInventarioTi.dao.CargoRepository;
import com.is.inventarioti.SInventarioTi.dao.EmpleadoRepository;
import com.is.inventarioti.SInventarioTi.dao.SucursalRepository;
import com.is.inventarioti.SInventarioTi.entity.*;
import com.is.inventarioti.SInventarioTi.enums.EstadoCargo;
import com.is.inventarioti.SInventarioTi.enums.EstadoEmpleado;
import com.is.inventarioti.SInventarioTi.enums.EstadoTipoAdquisicion;
import com.is.inventarioti.SInventarioTi.request.EmpleadoRequest;
import com.is.inventarioti.SInventarioTi.request.EquipoRequest;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EmpleadoService {

    private final EmpleadoRepository empleadoRepository;
    private final SucursalRepository sucursalRepository;
    private final CargoRepository cargoRepository;
    private final AreaRepository areaRepository;



    public List<FiltroEmpleadoDTO> obtenerEmpleadosFiltrados(
            Integer sucursalId, Integer areaId, Integer cargoId,
            EstadoEmpleado estado, String texto
    ) {
        return empleadoRepository.filtrarEmpleados(sucursalId, areaId, cargoId, estado, texto);
    }

    public List<EmpleadoDTO> obtenerEmpleadosActivos() {
        return empleadoRepository.findEmpleadosActivos();
    }

    @Transactional
    public Empleado guardarEmpleado(EmpleadoRequest request) {
        Optional<Empleado> empleadoExist = empleadoRepository.findByDni(request.getDni());

        // Validar código inventario duplicado
        if (empleadoExist.isPresent()) {
            throw new IllegalArgumentException("Este DNI ya se encuentra registrado.");
        }


        Sucursal sucursal = sucursalRepository.findById(request.getSucursalId())
                .orElseThrow(() -> new RuntimeException("Error: Sucursal no encontrada"));
        Cargo cargo = cargoRepository.findById(request.getCargoId())
                .orElseThrow(() -> new RuntimeException("Error: Marca no encontrada"));
        Area area = areaRepository.findById(request.getAreaId())
                .orElseThrow(() -> new RuntimeException("Error: Marca no encontrada"));

        Empleado empleado =  Empleado.builder()
                .nombres(request.getNombres())
                .apellidos(request.getApellidos())
                .dni(request.getDni())
                .sucursal(sucursal)
                .estado(EstadoEmpleado.Activo)
                .cargo(cargo)
                .area(area)
                .build();
        return empleadoRepository.save(empleado);
    }

    public Optional<Empleado> obtenerEmpleadoPorId(Integer id) {
        if(id == null || id <= 0) {
            throw new IllegalArgumentException("El ID del empleado no es válido.");
        }

        return empleadoRepository.findById(id);
    }



    @Transactional
    public Empleado actualizarEmpleado(Integer id, EmpleadoRequest request) {
        Empleado empleadoExist = empleadoRepository.findEmpleadosById(id);

        System.out.println(empleadoRepository.existsEmpleadoByDni(request.getDni()));
        System.out.println(!Objects.equals(empleadoExist.getDni(), request.getDni()));
        // Validar código inventario duplicado
        if (empleadoRepository.existsEmpleadoByDni(request.getDni()) && !Objects.equals(empleadoExist.getDni(), request.getDni())) {
            throw new IllegalArgumentException("Este DNI ya se encuentra registrado.");
        }


        Sucursal sucursal = sucursalRepository.findById(request.getSucursalId())
                .orElseThrow(() -> new RuntimeException("Error: Sucursal no encontrada"));
        Cargo cargo = cargoRepository.findById(request.getCargoId())
                .orElseThrow(() -> new RuntimeException("Error: Marca no encontrada"));
        Area area = areaRepository.findById(request.getAreaId())
                .orElseThrow(() -> new RuntimeException("Error: Marca no encontrada"));


        empleadoExist.setNombres(request.getNombres());
        empleadoExist.setApellidos(request.getApellidos());
        empleadoExist.setDni(request.getDni());
        empleadoExist.setSucursal(sucursal);
        empleadoExist.setEstado(EstadoEmpleado.valueOf(request.getEstado()));
        empleadoExist.setCargo(cargo);
        empleadoExist.setArea(area);
        return empleadoRepository.save(empleadoExist);
    }

    public List<EmpleadoDTO> obtenerEmpleadosPorSucursal(int sucursalId) {
        return empleadoRepository.findEmpleadosByEstadoAndSucursalIdOrderByApellidos(EstadoEmpleado.Activo, sucursalId);
    }


}
