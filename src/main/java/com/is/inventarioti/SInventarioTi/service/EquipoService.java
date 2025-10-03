package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.EquipoDTO;
import com.is.inventarioti.SInventarioTi.Dto.EquipoDashboardDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEquipoDTO;
import com.is.inventarioti.SInventarioTi.dao.EquipoRepository;
import com.is.inventarioti.SInventarioTi.entity.Equipo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class EquipoService {

    private final EquipoRepository equipoRepository;

    public EquipoService(EquipoRepository equipoRepository) {
        this.equipoRepository = equipoRepository;
    }

    @Transactional
    public Equipo registrarEquipo(Equipo equipo){
        return equipoRepository.save(equipo);
    }

    public List<FiltroEquipoDTO> obtenerEquiposFiltrados(Integer sucursalId, Integer tipoId, Integer marcaId,
                                                         String estado, String codigo, String serie,
                                                         LocalDate fechaDesde, LocalDate fechaHasta) {
        return equipoRepository.filtrarEquipos(sucursalId, tipoId, marcaId, estado, codigo, serie, fechaDesde, fechaHasta);
    }

    public List<EquipoDTO> listarEquiposActivosCodigos(){
        return equipoRepository.findEquiposActivosCodigos();
    }

    public List<EquipoDashboardDTO> equiposPorTipo(Integer idSucursal, boolean esAdminGeneral) {
        // si no es admin general, filtro por su sucursal
        return equipoRepository.equiposDisponiblesPorTipo(esAdminGeneral ? null : idSucursal);
    }

    public long obtenerTotalEquipos(Long idSucursal) {
        return equipoRepository.contarPorSucursal(idSucursal);
    }

    public long obtenerTotalEquiposAsignados(Long idSucursal) {
        return equipoRepository.contarEquiposAsignados(idSucursal);
    }
    public long obtenerTotalEquiposDisponibles(Long idSucursal) {
        return equipoRepository.contarEquiposDisponibles(idSucursal);
    }
}
