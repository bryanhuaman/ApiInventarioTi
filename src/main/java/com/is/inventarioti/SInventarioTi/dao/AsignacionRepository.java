package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.Dto.*;
import com.is.inventarioti.SInventarioTi.entity.Asignacion;
import com.is.inventarioti.SInventarioTi.enums.EstadoAsignacion;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface AsignacionRepository extends JpaRepository<Asignacion, Integer> {

    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.AsignacionesFiltroDTO( " +
            "a.id, " +
            "CAST(a.fechaEntrega AS string), " +
            "CAST(a.fechaDevolucion AS string), " +
            "a.estadoAsignacion, " +
            "a.actaFirmadaPath, " +
            "a.actaDevolucionPath, " +
            "e.codigoInventario, " +
            "ma.nombre, " +
            "mo.nombre, " +
            "emp.nombres, " +
            "emp.apellidos, " +
            "s.nombre) " +
            "FROM Asignacion a " +
            "JOIN a.equipo e " +
            "JOIN e.marca ma " +
            "JOIN e.modelo mo " +
            "JOIN a.empleado emp " +
            "JOIN e.sucursal s " +
            "WHERE (:sucursal IS NULL OR s.id = :sucursal) " +
            "AND (:empleado IS NULL OR emp.id = :empleado) " +
            "AND (:equipo IS NULL OR e.id = :equipo) " +
            "AND (:estado IS NULL OR a.estadoAsignacion = :estado) " +
            "AND (:fechaDesde IS NULL OR a.fechaEntrega >= :fechaDesde) " +
            "AND (:fechaHasta IS NULL OR a.fechaEntrega <= :fechaHasta) " +
            "ORDER BY a.estadoAsignacion ASC, a.fechaEntrega DESC")
    List<AsignacionesFiltroDTO> filtroListarAsignaciones(
            @Param("sucursal") Integer sucursalId,
            @Param("empleado") Integer empleadoId,
            @Param("equipo") Integer equipoId,
            @Param("estado") EstadoAsignacion estado,
            @Param("fechaDesde") LocalDate fechaDesde,
            @Param("fechaHasta") LocalDate fechaHasta
    );

    @Query("""
        SELECT new com.is.inventarioti.SInventarioTi.Dto.AsignacionFinalizadaDTO(
          a.id,
          a.equipo.id,
          a.empleado.id,
          a.fechaEntrega,
          a.fechaDevolucion,
          a.estadoAsignacion,
          a.observacionesEntrega,
          a.observacionesDevolucion,
          a.actaDevolucionPath,
          a.actaFirmadaPath,
          a.imagenDevolucion1,
          a.imagenDevolucion2,
          a.imagenDevolucion3,
          e.codigoInventario,
          ma.nombre,
          mo.nombre,
          emp.nombres,
          emp.apellidos
      )
        FROM Asignacion a
        JOIN a.equipo e
        JOIN e.marca ma
        JOIN e.modelo mo
        JOIN a.empleado emp
        WHERE a.id = :id AND a.estadoAsignacion = 'Finalizada'
    """)
    Optional<AsignacionFinalizadaDTO> obtenerAsignacionFinalizada(@Param("id") Integer id);


    Optional<Asignacion> findByIdAndEstadoAsignacion(Integer id, EstadoAsignacion estadoAsignacion);



    @Query("""
    SELECT new com.is.inventarioti.SInventarioTi.Dto.AsignacionDetalleDTO(
        a.fechaEntrega,
        a.observacionesEntrega,
        e.codigoInventario,
        e.numeroSerie,
        e.caracteristicas,
        t.nombre,
        ma.nombre,
        mo.nombre,
        emp.dni,
        emp.nombres,
        emp.apellidos,
        c.nombre,
        ar.nombre
    )
    FROM Asignacion a
    JOIN a.equipo e
    JOIN e.tipoEquipo t
    JOIN e.marca ma
    JOIN e.modelo mo
    JOIN a.empleado emp
    LEFT JOIN emp.cargo c
    LEFT JOIN emp.area ar
    WHERE a.id = :id
""")
    Optional<AsignacionDetalleDTO> findDetalleAsignacionById(@Param("id") Integer id);



    @Query("""
    SELECT new com.is.inventarioti.SInventarioTi.Dto.AsignacionDetalleDevolucionDTO(
        a.fechaDevolucion,
        a.observacionesDevolucion,
        e.codigoInventario,
        e.numeroSerie,
        t.nombre,
        ma.nombre,
        mo.nombre,
        emp.dni,
        emp.nombres,
        emp.apellidos,
        c.nombre
    )
    FROM Asignacion a
    JOIN a.equipo e
    JOIN e.tipoEquipo t
    JOIN e.marca ma
    JOIN e.modelo mo
    JOIN a.empleado emp
    LEFT JOIN emp.cargo c
    LEFT JOIN emp.area ar
    WHERE a.id = :id
""")
    Optional<AsignacionDetalleDevolucionDTO> findDetalleAsignacionDevolucionById(@Param("id") Integer id);

    @Query("""
            SELECT new com.is.inventarioti.SInventarioTi.Dto.ImagenesDTO(
                        a.imagenDevolucion1,
                                a.imagenDevolucion2,
                                        a.imagenDevolucion3
                                                )
            FROM Asignacion a
            WHERE a.id = :id
            """)
    Optional<ImagenesDTO> findImagenesById(@Param("id") Integer id);

    Optional<Asignacion> findAsignacionById(Integer asignacionId);

}
