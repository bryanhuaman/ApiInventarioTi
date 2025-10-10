package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.*;
import com.is.inventarioti.SInventarioTi.dao.AsignacionRepository;
import com.is.inventarioti.SInventarioTi.dao.EmpleadoRepository;
import com.is.inventarioti.SInventarioTi.dao.EquipoRepository;
import com.is.inventarioti.SInventarioTi.entity.Asignacion;
import com.is.inventarioti.SInventarioTi.entity.Empleado;
import com.is.inventarioti.SInventarioTi.entity.Equipo;
import com.is.inventarioti.SInventarioTi.enums.EstadoAsignacion;
import com.is.inventarioti.SInventarioTi.enums.EstadoEquipo;
import com.is.inventarioti.SInventarioTi.request.AsignacionActasRequest;
import com.is.inventarioti.SInventarioTi.request.AsignacionRequest;
import com.is.inventarioti.SInventarioTi.response.AsignacionResponse;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
@AllArgsConstructor
public class AsignacionService {

    private final AsignacionRepository asignacionRepository;
    private final EmpleadoRepository empleadoRepository;
    private final EquipoRepository equipoRepository;



    @Transactional
    public AsignacionResponse crearAsignacion(AsignacionRequest request) {
        // 1Obtener entidades necesarias
        Equipo equipo = equipoRepository.findById(request.getIdEquipo())
                .orElseThrow(() -> new RuntimeException("Equipo no encontrado"));
        Empleado empleado = empleadoRepository.findById(request.getIdEmpleado())
                .orElseThrow(() -> new RuntimeException("Empleado no encontrado"));

        // 2Crear nueva asignación
        Asignacion asignacion = new Asignacion();
        asignacion.setEquipo(equipo);
        asignacion.setEmpleado(empleado);
        asignacion.setFechaEntrega(request.getFechaEntrega());
        asignacion.setObservacionesEntrega(request.getObservacionesEntrega());
        asignacion.setEstadoAsignacion(EstadoAsignacion.Activa);

        Asignacion nueva = asignacionRepository.save(asignacion);

        // Actualizar estado del equipo
        equipo.setEstado("Asignado");
        equipoRepository.save(equipo);

        // Respuesta
        return new AsignacionResponse(
                nueva.getId(),
                201,
                "Asignación creada correctamente",
                nueva.getEstadoAsignacion().name()
        );
    }

    public List<AsignacionesFiltroDTO> listarAsignacionesfiltro( Integer sucursalId,
                                                          Integer empleadoId,
                                                          Integer equipoId,
                                                          EstadoAsignacion estado,
                                                          LocalDate fechaDesde,
                                                          LocalDate fechaHasta){
        return asignacionRepository.filtroListarAsignaciones(sucursalId, empleadoId, equipoId, estado, fechaDesde, fechaHasta);
    }


    public Optional<AsignacionFinalizadaDTO> obtenerAsignacionFinalizada(Integer id) {
        Asignacion asignacion =  asignacionRepository.findByIdAndEstadoAsignacion(id, EstadoAsignacion.Finalizada)
                .orElse(null);

        if (asignacion == null) {
            return null;
        }

        return asignacionRepository.obtenerAsignacionFinalizada(id);
    }

    public Optional<AsignacionDetalleDTO> obtenerDetalleAsignacion(Integer id) {
        Optional<AsignacionDetalleDTO> asignacionDetalle =  asignacionRepository.findDetalleAsignacionById(id);
        if (asignacionDetalle.isEmpty()) return null;

        return asignacionDetalle;
    }

    public Optional<AsignacionDetalleDevolucionDTO> obtenerAsignacionDevolucion(Integer id) {
        Optional<AsignacionDetalleDevolucionDTO> asignacionDetalleDevolucion =  asignacionRepository.findDetalleAsignacionDevolucionById(id);
        if (asignacionDetalleDevolucion.isEmpty()) return null;

        return asignacionDetalleDevolucion;
    }

    public Optional<ImagenesDTO> obtenerImagenesDevolucion(Integer id) {
        Optional<ImagenesDTO> imagenes =  asignacionRepository.findImagenesById(id);
        if (imagenes.isEmpty()) return null;

        return imagenes;
    }

    public AsignacionFinalizadaDTO obtenerIdEquipo(Integer id) {
        Optional<Asignacion> asignacion =  asignacionRepository.findAsignacionById(id);
        AsignacionFinalizadaDTO asignacionDto =  new AsignacionFinalizadaDTO();
        asignacionDto.setEquipoId(asignacion.get().getEquipo().getId());

        return asignacionDto;
    }

    @Transactional
    public Asignacion actualizarDevolucion(Integer id, AsignacionDevolucionDTO dto) {
        Optional<Asignacion> optAsignacion = asignacionRepository.findById(id);



        if (optAsignacion.isEmpty()) {
            throw new RuntimeException("No se encontró la asignación con ID: " + id);
        }

        Asignacion asignacion = optAsignacion.get();

        asignacion.setFechaDevolucion(dto.getFechaDevolucion());
        asignacion.setEstadoAsignacion(EstadoAsignacion.Finalizada);
        asignacion.setObservacionesDevolucion(dto.getObservacionesDevolucion());
        asignacion.setImagenDevolucion1(dto.getImagenDevolucion1());
        asignacion.setImagenDevolucion2(dto.getImagenDevolucion2());
        asignacion.setImagenDevolucion3(dto.getImagenDevolucion3());


        return asignacionRepository.save(asignacion);
    }

    @Transactional
    public AsignacionResponse subirActasFirmadas(Integer id, AsignacionActasRequest request) {
        Optional<Asignacion> optAsignacion = asignacionRepository.findById(id);

        if (optAsignacion.isEmpty()) {
            throw new RuntimeException("No se encontró la asignación con ID: " + id);
        }

        Asignacion asignacion = optAsignacion.get();
        if (!request.getActaFirmadaPath().isEmpty()){
            asignacion.setActaFirmadaPath(request.getActaFirmadaPath());
        }else{
            asignacion.setActaFirmadaPath(request.getActaDevolucionPath());
        }


        asignacionRepository.save(asignacion);
        return new AsignacionResponse(
                id,
                200,
                "Se subio acta correctamente",
                null
        );
    }


}
