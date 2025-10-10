package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.ModeloDTO;
import com.is.inventarioti.SInventarioTi.dao.MarcaRepository;
import com.is.inventarioti.SInventarioTi.dao.ModeloRepository;
import com.is.inventarioti.SInventarioTi.entity.Marca;
import com.is.inventarioti.SInventarioTi.entity.Modelo;
import com.is.inventarioti.SInventarioTi.enums.EstadoModelo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
@AllArgsConstructor
public class ModeloService {

    private final ModeloRepository modeloRepository;
    private final MarcaRepository marcaRepository;

    @Transactional
    public Modelo registrarModelo(Modelo modelo){
        return modeloRepository.save(modelo);
    }

    public List<ModeloDTO> listarModelos(){
        return modeloRepository.listarConMarca();
    }

    public Modelo findById(Integer id) {
        return modeloRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Modelo no encontrado"));
    }

    @Transactional
    public Modelo update(Integer id, Map<String, Object> payload) {
        Modelo modelo = findById(id);

        modelo.setNombre((String) payload.getOrDefault("nombre", modelo.getNombre()));
        modelo.setEstado(payload.getOrDefault("estado", modelo.getEstado().name()).toString().equals("Activo") ? EstadoModelo.Activo : EstadoModelo.Inactivo);

        if (payload.containsKey("id_marca")) {
            Integer idMarca = Integer.parseInt(payload.get("id_marca").toString());
            Marca marca = marcaRepository.findById(idMarca)
                    .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
            modelo.setMarca(marca);
        }

        return modeloRepository.save(modelo);
    }

    public List<ModeloDTO> obtenerModelosActivosPorMarca(int marcaId) {
        return modeloRepository.findByMarcaIdAndEstadoOrderByNombreAsc(marcaId, EstadoModelo.Activo);
    }
}
