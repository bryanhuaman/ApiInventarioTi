package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.Dto.SucursalDashboardDTO;
import com.is.inventarioti.SInventarioTi.entity.Sucursal;
import com.is.inventarioti.SInventarioTi.enums.EstadoArea;
import com.is.inventarioti.SInventarioTi.enums.EstadoSucursal;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface SucursalRepository extends JpaRepository<Sucursal, Integer> {

    List<Sucursal> findAllByEstadoOrderByNombre(EstadoSucursal estado);

    // --- Gráfico 2: Equipos y empleados por sucursal (solo admin general) ---
    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.SucursalDashboardDTO( " +
            "s.nombre, " +
            "(SELECT CAST(COUNT(e)AS LONG ) FROM Equipo e WHERE e.sucursal.id = s.id), " +
            "(SELECT CAST(COUNT(emp)AS LONG ) FROM Empleado emp WHERE emp.sucursal.id = s.id AND emp.estado = 'Activo')) " +
            "FROM Sucursal s " +
            "WHERE s.estado = 'Activo' " +
            "ORDER BY s.nombre")
    List<SucursalDashboardDTO> resumenTodasSucursales();

//    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.SucursalDashboardDTO( " +
//            "s.nombre, " +
//            "(SELECT CAST(COUNT(e)AS LONG ) FROM Equipo e WHERE e.sucursal.id = s.id), " +
//            "(SELECT CAST(COUNT(emp)AS LONG ) FROM Empleado emp WHERE emp.sucursal.id = s.id AND emp.estado = 'Activo')) " +
//            "FROM Sucursal s " +
//            "WHERE s.estado = 'Activo' AND s.id = :idSucursal")
//    List<SucursalDashboardDTO> resumenPorSucursal(@Param("idSucursal") Integer idSucursal);
}
