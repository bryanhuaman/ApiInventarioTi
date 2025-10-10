package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.dao.MarcaRepository;
import com.is.inventarioti.SInventarioTi.entity.Marca;
import com.is.inventarioti.SInventarioTi.enums.EstadoMarca;
import com.is.inventarioti.SInventarioTi.enums.EstadoTipoEquipo;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class MarcaService {

    private final com.is.inventarioti.SInventarioTi.dao.MarcaRepository marcaRepository;

    public MarcaService(MarcaRepository marcaRepository) {
        this.marcaRepository = marcaRepository;
    }

    @Transactional
    public Marca registrarMarca(Marca marca){
        return marcaRepository.save(marca);
    }

    public List<Marca> listarMarcas() {
        return marcaRepository.findAllByOrderByNombreAsc();
    }

    public List<Marca> listarMarcasActivas() {
        return marcaRepository.findAllByEstadoOrderByNombre(EstadoMarca.Activo);
    }

    public Marca findById(Integer id) {
        return marcaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Marca no encontrada"));
    }

    @Transactional
    public Marca update(Integer id, Map<String, Object> payload) {
        Marca marca = findById(id);

        marca.setNombre((String) payload.getOrDefault("nombre", marca.getNombre()));
        marca.setEstado(payload.getOrDefault("estado", marca.getEstado().name()).toString().equals("Activo") ? EstadoMarca.Activo : EstadoMarca.Inactivo);

        return marcaRepository.save(marca);
    }
}
