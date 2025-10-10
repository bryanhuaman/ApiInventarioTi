package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.SucursalDashboardDTO;
import com.is.inventarioti.SInventarioTi.dao.SucursalRepository;
import com.is.inventarioti.SInventarioTi.entity.Sucursal;
import com.is.inventarioti.SInventarioTi.enums.EstadoSucursal;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class SucursalService {

    private final SucursalRepository sucursalRepository;

    @Transactional
    public Sucursal registrarSucursal(Sucursal sucursal){
        return sucursalRepository.save(sucursal);
    }

    public List<Sucursal> listarSucursal(){
        return sucursalRepository.findAll();
    }

    public List<Sucursal> listarSucursalPorEstado(){
        return sucursalRepository.findAllByEstadoOrderByNombre(EstadoSucursal.Activo);
    }

    public List<SucursalDashboardDTO> obtenerResumen() {
//        if (idSucursal != null) {
//            // Usuario normal → una sola sucursal
//            return sucursalRepository.resumenPorSucursal(idSucursal);
//        } else {
            // Admin general → todas las sucursales
            return sucursalRepository.resumenTodasSucursales();
//        }
    }

    public Sucursal findById(Integer id) {
        return sucursalRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sucursal no encontrada"));
    }

    @Transactional
    public Sucursal update(Integer id, Map<String, Object> payload) {
        Sucursal sucursal = findById(id);

        sucursal.setNombre((String) payload.getOrDefault("nombre", sucursal.getNombre()));
        sucursal.setDireccion((String) payload.getOrDefault("direccion", sucursal.getDireccion()));
        sucursal.setEstado(payload.getOrDefault("estado", sucursal.getEstado().name()).toString().equals("Activo") ? EstadoSucursal.Activo : EstadoSucursal.Inactivo);

        return sucursalRepository.save(sucursal);
    }


}
