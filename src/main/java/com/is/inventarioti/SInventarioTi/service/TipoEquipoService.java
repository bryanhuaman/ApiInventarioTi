package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.dao.TipoEquipoRepository;
import com.is.inventarioti.SInventarioTi.entity.TipoEquipo;
import com.is.inventarioti.SInventarioTi.enums.EstadoTipoEquipo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class TipoEquipoService {

    private final TipoEquipoRepository tipoEquipoRepository;

    @Transactional
    public TipoEquipo registrarTipoEquipo(TipoEquipo tipoEquipo){
        return tipoEquipoRepository.save(tipoEquipo);
    }

    public List<TipoEquipo> listarTiposEquipos(){
        return tipoEquipoRepository.findAllByOrderByNombreAsc();
    }

    public List<TipoEquipo> listarTiposEquiposActivos(){
        return tipoEquipoRepository.findTipoEquipoByEstadoOrderByNombreAsc(EstadoTipoEquipo.Activo);
    }

    public TipoEquipo findById(Integer id) {
        return tipoEquipoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Tipo de equipo no encontrado"));
    }

    @Transactional
    public TipoEquipo update(Integer id, Map<String, Object> payload) {
        TipoEquipo tipo = findById(id);

        tipo.setNombre((String) payload.getOrDefault("nombre", tipo.getNombre()));
        tipo.setEstado(payload.getOrDefault("estado", tipo.getEstado().name()).toString().equals("Activo") ? EstadoTipoEquipo.Activo : EstadoTipoEquipo.Inactivo);

        return tipoEquipoRepository.save(tipo);
    }
}
