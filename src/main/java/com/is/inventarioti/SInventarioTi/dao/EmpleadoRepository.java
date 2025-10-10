package com.is.inventarioti.SInventarioTi.dao;

import com.is.inventarioti.SInventarioTi.Dto.EmpleadoDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEmpleadoDTO;
import com.is.inventarioti.SInventarioTi.entity.Empleado;
import com.is.inventarioti.SInventarioTi.enums.EstadoEmpleado;
import com.is.inventarioti.SInventarioTi.response.EmpleadoResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;
import java.util.Optional;

public interface EmpleadoRepository extends JpaRepository<Empleado, Integer> {

    @Query("""
        SELECT new com.is.inventarioti.SInventarioTi.Dto.FiltroEmpleadoDTO(
            e.id, e.dni, e.nombres, e.apellidos, e.estado,
            c.nombre, a.nombre, s.nombre
        )
        FROM Empleado e
        LEFT JOIN e.cargo c
        LEFT JOIN e.area a
        LEFT JOIN e.sucursal s
        WHERE (:sucursalId IS NULL OR e.sucursal.id = :sucursalId)
          AND (:areaId IS NULL OR e.area.id = :areaId)
          AND (:cargoId IS NULL OR e.cargo.id = :cargoId)
          AND (:estado IS NULL OR e.estado = :estado)
          AND (:texto IS NULL OR e.dni LIKE %:texto% OR e.nombres LIKE %:texto% OR e.apellidos LIKE %:texto%)
        ORDER BY e.apellidos, e.nombres
    """)
    List<FiltroEmpleadoDTO> filtrarEmpleados(
            @Param("sucursalId") Integer sucursalId,
            @Param("areaId") Integer areaId,
            @Param("cargoId") Integer cargoId,
            @Param("estado") EstadoEmpleado estado,
            @Param("texto") String texto
    );

    @Query("SELECT new com.is.inventarioti.SInventarioTi.Dto.EmpleadoDTO(e.id, e.nombres, e.apellidos) " +
            "FROM Empleado e " +
            "WHERE e.estado = 'Activo' " +
            "ORDER BY e.apellidos ASC")
    List<EmpleadoDTO> findEmpleadosActivos();

    Optional<Empleado> findByDni(String dni);

    boolean existsEmpleadoByDni(String dni);


    Empleado findEmpleadosById(Integer id);

    Optional<Empleado> findById(Integer id);

    List<EmpleadoDTO> findEmpleadosByEstadoAndSucursalIdOrderByApellidos(EstadoEmpleado estado, Integer sucursalId);
}
