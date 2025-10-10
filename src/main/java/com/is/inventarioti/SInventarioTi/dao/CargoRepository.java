package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.Dto.CargoDTO;
import com.is.inventarioti.SInventarioTi.entity.Area;
import com.is.inventarioti.SInventarioTi.entity.Cargo;
import com.is.inventarioti.SInventarioTi.enums.EstadoCargo;
import com.is.inventarioti.SInventarioTi.enums.EstadoModelo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CargoRepository extends JpaRepository<Cargo, Integer> {


    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.CargoDTO(c.id, c.nombre, c.estado, a.nombre) " +
            "FROM Cargo c JOIN c.area a ORDER BY a.nombre, c.nombre")
    List<CargoDTO> listarConArea();


    List<CargoDTO> findAllByEstadoOrderByNombreAsc(EstadoCargo estado);

    List<CargoDTO> findByAreaIdAndEstadoOrderByNombreAsc(int areaId, EstadoCargo estado);
}
