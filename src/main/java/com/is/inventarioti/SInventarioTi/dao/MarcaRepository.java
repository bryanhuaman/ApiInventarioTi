package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.entity.Marca;
import com.is.inventarioti.SInventarioTi.entity.TipoEquipo;
import com.is.inventarioti.SInventarioTi.enums.EstadoMarca;
import com.is.inventarioti.SInventarioTi.enums.EstadoSucursal;
import com.is.inventarioti.SInventarioTi.enums.EstadoTipoEquipo;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface MarcaRepository extends JpaRepository<Marca, Integer> {

    List<Marca> findAllByOrderByNombreAsc();

    List<Marca> findAllByEstadoOrderByNombre(EstadoMarca estado);
}
