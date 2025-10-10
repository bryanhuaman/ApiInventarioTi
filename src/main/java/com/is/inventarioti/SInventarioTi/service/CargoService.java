package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.CargoDTO;
import com.is.inventarioti.SInventarioTi.Dto.ModeloDTO;
import com.is.inventarioti.SInventarioTi.dao.AreaRepository;
import com.is.inventarioti.SInventarioTi.dao.CargoRepository;
import com.is.inventarioti.SInventarioTi.entity.Area;
import com.is.inventarioti.SInventarioTi.entity.Cargo;
import com.is.inventarioti.SInventarioTi.enums.EstadoCargo;
import com.is.inventarioti.SInventarioTi.enums.EstadoModelo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class CargoService {

    private final CargoRepository cargoRepository;
    private final AreaRepository areaRepository;


    @Transactional
    public Cargo registrarCargo(Cargo cargo){
        return cargoRepository.save(cargo);
    }

    public List<CargoDTO> listarConArea() {
        return cargoRepository.listarConArea();
    }

    public List<CargoDTO> listarCargosActivos() {
        return cargoRepository.findAllByEstadoOrderByNombreAsc(EstadoCargo.Activo);
    }

    public Cargo findById(Integer id) {
        return cargoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cargo no encontrado"));
    }

    @Transactional
    public Cargo update(Integer id, Map<String, Object> payload) {
        Cargo cargo = findById(id);

        cargo.setNombre((String) payload.getOrDefault("nombre", cargo.getNombre()));
        cargo.setEstado(payload.getOrDefault("estado", cargo.getEstado().name()).toString().equals("Activo") ? EstadoCargo.Activo : EstadoCargo.Inactivo);

        if (payload.containsKey("id_area")) {
            Integer idArea = Integer.parseInt(payload.get("id_area").toString());
            Area area = areaRepository.findById(idArea)
                    .orElseThrow(() -> new RuntimeException("Área no encontrada"));
            cargo.setArea(area);
        }

        return cargoRepository.save(cargo);
    }

    public List<CargoDTO> obtenerCargosPorArea(int areaId) {
        return cargoRepository.findByAreaIdAndEstadoOrderByNombreAsc(areaId, EstadoCargo.Activo);
    }

}
