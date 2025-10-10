package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.Dto.CargoDTO;
import com.is.inventarioti.SInventarioTi.Dto.ModeloDTO;
import com.is.inventarioti.SInventarioTi.entity.Modelo;
import com.is.inventarioti.SInventarioTi.enums.EstadoModelo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface ModeloRepository extends JpaRepository<Modelo, Integer> {

    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.ModeloDTO(m.id, m.nombre, m.estado, ma.nombre) " +
            "FROM Modelo m JOIN m.marca ma ORDER BY ma.nombre, m.nombre")
    List<ModeloDTO> listarConMarca();

    List<ModeloDTO> findByMarcaIdAndEstadoOrderByNombreAsc(int marcaId, EstadoModelo estado);
}
