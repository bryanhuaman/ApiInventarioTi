package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.AsignacionesFiltroDTO;
import com.is.inventarioti.SInventarioTi.dao.AsignacionRepository;
import com.is.inventarioti.SInventarioTi.entity.Asignacion;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class AsignacionService {

    private final AsignacionRepository asignacionRepository;

    public AsignacionService(AsignacionRepository asignacionRepository) {
        this.asignacionRepository = asignacionRepository;
    }

    @Transactional
    public Asignacion registrarAsignacion(Asignacion asignacion){
        return asignacionRepository.save(asignacion);
    }

    public List<AsignacionesFiltroDTO> listarAsignacionesfiltro( Integer sucursalId,
                                                          Integer empleadoId,
                                                          Integer equipoId,
                                                          String estado,
                                                          LocalDate fechaDesde,
                                                          LocalDate fechaHasta){
        return asignacionRepository.filtroListarAsignaciones(sucursalId, empleadoId, equipoId, estado, fechaDesde, fechaHasta);
    }

}
