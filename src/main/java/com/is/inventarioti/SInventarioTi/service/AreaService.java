package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.dao.AreaRepository;
import com.is.inventarioti.SInventarioTi.entity.Area;
import com.is.inventarioti.SInventarioTi.enums.EstadoArea;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class AreaService {

    private final AreaRepository areaRepository;


    @Transactional
    //Si ocurrio un error en una tabla intermedia desase los que se hizo anteriormente y devuelve un error
    public Area registrarCategoria(Area area){
        return areaRepository.save(area);
    }

    public List<Area> listarAreas() {
        return areaRepository.findAllByOrderByNombreAsc();
    }

    public List<Area> listarAreasActivas() {
        return areaRepository.findAllByEstadoOrderByNombreAsc(EstadoArea.Activo);
    }

    public Area findById(Integer id) {
        return areaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Área no encontrada"));
    }

    @Transactional
    public Area update(Integer id, Map<String, Object> payload) {
        Area area = findById(id);

        area.setNombre((String) payload.getOrDefault("nombre", area.getNombre()));
        area.setEstado(payload.getOrDefault("estado", area.getEstado().name()).toString().equals("Activo") ? EstadoArea.Activo : EstadoArea.Inactivo);

        return areaRepository.save(area);
    }


}
