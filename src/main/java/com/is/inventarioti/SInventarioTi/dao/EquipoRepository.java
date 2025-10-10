package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.Dto.EquipoDTO;
import com.is.inventarioti.SInventarioTi.Dto.EquipoDashboardDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEquipoDTO;
import com.is.inventarioti.SInventarioTi.entity.Equipo;
import com.is.inventarioti.SInventarioTi.enums.EstadoEquipo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface EquipoRepository extends JpaRepository<Equipo, Integer> {

    @Query("""
        SELECT new com.is.inventarioti.SInventarioTi.Dto.FiltroEquipoDTO(
            e.id, e.codigoInventario, e.numeroSerie, e.estado, 
            CAST(e.fechaAdquisicion AS string),
            t.nombre, m.nombre, mo.nombre, s.nombre
        )
        FROM Equipo e
        JOIN e.tipoEquipo t
        JOIN e.marca m
        JOIN e.modelo mo
        JOIN e.sucursal s
        WHERE (:sucursalId IS NULL OR e.sucursal.id = :sucursalId)
          AND (:tipoId IS NULL OR e.tipoEquipo.id = :tipoId)
          AND (:marcaId IS NULL OR e.marca.id = :marcaId)
          AND (:estado IS NULL OR e.estado = :estado)
          AND (:codigo IS NULL OR e.codigoInventario LIKE %:codigo%)
          AND (:serie IS NULL OR e.numeroSerie LIKE %:serie%)
          AND (:fechaDesde IS NULL OR e.fechaAdquisicion >= :fechaDesde)
          AND (:fechaHasta IS NULL OR e.fechaAdquisicion <= :fechaHasta)
        ORDER BY e.id DESC
        """)
    List<FiltroEquipoDTO> filtrarEquipos(
            @Param("sucursalId") Integer sucursalId,
            @Param("tipoId") Integer tipoId,
            @Param("marcaId") Integer marcaId,
            @Param("estado") String estado,
            @Param("codigo") String codigo,
            @Param("serie") String serie,
            @Param("fechaDesde") LocalDate fechaDesde,
            @Param("fechaHasta") LocalDate fechaHasta
    );

    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.EquipoDTO(e.id, e.codigoInventario) " +
            "FROM Equipo e WHERE e.estado <> 'De Baja' ORDER BY e.codigoInventario")
    List<EquipoDTO> findEquiposActivosCodigos();

    // --- Gráfico 1: Equipos disponibles por tipo ---
    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.EquipoDashboardDTO(" +
            "te.nombre, COUNT(e.id)) " +
            "FROM Equipo e " +
            "JOIN e.tipoEquipo te " +
            "WHERE e.estado = 'Disponible' " +
            "AND (:idSucursal IS NULL OR e.sucursal.id = :idSucursal) " +
            "GROUP BY te.nombre ORDER BY COUNT(e.id) DESC")
    List<EquipoDashboardDTO> equiposDisponiblesPorTipo(@Param("idSucursal") Integer idSucursal);

    @Query("SELECT COUNT(e.id) FROM Equipo e WHERE (:idSucursal IS NULL OR e.sucursal.id = :idSucursal)")
    long contarPorSucursal(@Param("idSucursal") Long idSucursal);

    @Query("SELECT COUNT(e.id) FROM Equipo e WHERE e.estado = 'Asignado' AND (:idSucursal IS NULL OR e.sucursal.id = :idSucursal)")
    long contarEquiposAsignados(@Param("idSucursal") Long idSucursal);

    @Query("SELECT COUNT(e.id) FROM Equipo e WHERE e.estado = 'Disponible' AND (:idSucursal IS NULL OR e.sucursal.id = :idSucursal)")
    long contarEquiposDisponibles(@Param("idSucursal") Long idSucursal);

    boolean existsEquipoByCodigoInventario(String codigoInventario);
    boolean existsEquipoByNumeroSerie(String numeroSerie);

    Equipo findEquipoById(Integer idEquipo);

    @Query("""
        SELECT e FROM Equipo e
        JOIN FETCH e.marca ma
        JOIN FETCH e.modelo mo
        WHERE e.estado = 'Disponible' AND e.sucursal.id = :idSucursal
        ORDER BY e.codigoInventario
    """)
    List<Equipo> obtenerEquiposDisponiblesPorSucursal(@Param("idSucursal") Integer idSucursal);

}
