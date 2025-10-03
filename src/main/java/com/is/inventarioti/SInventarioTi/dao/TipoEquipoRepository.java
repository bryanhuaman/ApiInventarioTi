package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.entity.TipoEquipo;
import com.is.inventarioti.SInventarioTi.enums.EstadoSucursal;
import com.is.inventarioti.SInventarioTi.enums.EstadoTipoEquipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface TipoEquipoRepository extends JpaRepository<TipoEquipo, Integer> {

    List<TipoEquipo> findAllByOrderByNombreAsc();

    List<TipoEquipo> findTipoEquipoByEstadoOrderByNombreAsc(EstadoTipoEquipo estado);

}
