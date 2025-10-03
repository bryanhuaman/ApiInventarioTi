package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.entity.Area;
import com.is.inventarioti.SInventarioTi.enums.EstadoArea;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface AreaRepository extends JpaRepository<Area, Integer> {

    List<Area> findAllByOrderByNombreAsc();

    List<Area> findAllByEstadoOrderByNombreAsc(EstadoArea estado);

}
