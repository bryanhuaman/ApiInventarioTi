package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.Dto.EquipoDTO;
import com.is.inventarioti.SInventarioTi.Dto.EquipoDashboardDTO;
import com.is.inventarioti.SInventarioTi.Dto.EquipoPorSucursalDTO;
import com.is.inventarioti.SInventarioTi.Dto.FiltroEquipoDTO;
import com.is.inventarioti.SInventarioTi.dao.*;
import com.is.inventarioti.SInventarioTi.entity.*;
import com.is.inventarioti.SInventarioTi.enums.EstadoEquipo;
import com.is.inventarioti.SInventarioTi.enums.EstadoTipoAdquisicion;
import com.is.inventarioti.SInventarioTi.request.EquipoRequest;
import com.is.inventarioti.SInventarioTi.response.ApiResponse;
import com.is.inventarioti.SInventarioTi.response.AsignacionResponse;
import com.is.inventarioti.SInventarioTi.response.EquipoResponse;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Objects;
import java.util.Optional;

@Service
@AllArgsConstructor
public class EquipoService {

    private final EquipoRepository equipoRepository;
    private final SucursalRepository sucursalRepository;
    private final MarcaRepository marcaRepository;
    private final ModeloRepository modeloRepository;
    private final TipoEquipoRepository tipoEquipoRepository;


    public List<FiltroEquipoDTO> obtenerEquiposFiltrados(Integer sucursalId, Integer tipoId, Integer marcaId,
                                                         String estado, String codigo, String serie,
                                                         LocalDate fechaDesde, LocalDate fechaHasta) {
        return equipoRepository.filtrarEquipos(sucursalId, tipoId, marcaId, estado, codigo, serie, fechaDesde, fechaHasta);
    }

    public List<EquipoDTO> listarEquiposActivosCodigos(){
        return equipoRepository.findEquiposActivosCodigos();
    }

    public List<EquipoDashboardDTO> equiposPorTipo(Integer idSucursal, boolean esAdminGeneral) {
        // si no es admin general, filtro por su sucursal
        return equipoRepository.equiposDisponiblesPorTipo(esAdminGeneral ? null : idSucursal);
    }

    public long obtenerTotalEquipos(Long idSucursal) {
        return equipoRepository.contarPorSucursal(idSucursal);
    }

    public long obtenerTotalEquiposAsignados(Long idSucursal) {
        return equipoRepository.contarEquiposAsignados(idSucursal);
    }
    public long obtenerTotalEquiposDisponibles(Long idSucursal) {
        return equipoRepository.contarEquiposDisponibles(idSucursal);
    }

    @Transactional
    public Equipo guardarEquipo(EquipoRequest request) {
        // Validar código inventario duplicado
        if (equipoRepository.existsEquipoByCodigoInventario(request.getCodigoInventario())) {
            throw new IllegalArgumentException("El código de inventario ya existe.");
        }

        // Validar número de serie duplicado
        if (equipoRepository.existsEquipoByNumeroSerie(request.getNumeroSerie())) {
            throw new IllegalArgumentException("El número de serie ya existe.");
        }


        Sucursal sucursal = sucursalRepository.findById(request.getIdSucursal())
                .orElseThrow(() -> new RuntimeException("Error: Sucursal no encontrada"));
        Marca marca = marcaRepository.findById(request.getIdMarca())
                .orElseThrow(() -> new RuntimeException("Error: Marca no encontrada"));
        Modelo modelo = modeloRepository.findById(request.getIdModelo())
                .orElseThrow(() -> new RuntimeException("Error: Modelo no encontrado"));
        TipoEquipo tipoEquipo = tipoEquipoRepository.findById(request.getIdTipoEquipo())
                .orElseThrow(() -> new RuntimeException("Error: Tipo de equipo no encontrado"));

        Equipo equipo =  Equipo.builder()
                .codigoInventario(request.getCodigoInventario())
                .numeroSerie(request.getNumeroSerie())
                .caracteristicas(request.getCaracteristicas())
                .tipoAdquisicion(EstadoTipoAdquisicion.valueOf(request.getTipoAdquisicion()))
                .fechaAdquisicion(request.getFechaAdquisicion())
                .proveedor(request.getProveedor())
                .observaciones(request.getObservaciones())
                .fechaRegistro(request.getFechaRegistro())
                .sucursal(sucursal)
                .estado("Disponible")
                .tipoEquipo(tipoEquipo)
                .marca(marca)
                .modelo(modelo)
                .build();
        return equipoRepository.save(equipo);
    }

    public Optional<Equipo> obtenerEquipoPorId(Integer id) {
        if(id == null || id <= 0) {
            throw new IllegalArgumentException("El ID del equipo no es válido.");
        }

        return equipoRepository.findById(id);
    }

    @Transactional
    public Equipo actualizarEquipo(Integer id, EquipoRequest request) {
        Equipo equipoOpt = equipoRepository.findEquipoById(id);

        // Validar código inventario duplicado
        if (equipoRepository.existsEquipoByCodigoInventario(request.getCodigoInventario()) && !Objects.equals(request.getCodigoInventario(), equipoOpt.getCodigoInventario())) {
            throw new IllegalArgumentException("El código de inventario ya existe.");
        }

        // Validar número de serie duplicado
        if (equipoRepository.existsEquipoByNumeroSerie(request.getNumeroSerie()) && !request.getNumeroSerie().equals(equipoOpt.getNumeroSerie())) {
            throw new IllegalArgumentException("El número de serie ya existe.");
        }


        Sucursal sucursal = sucursalRepository.findById(request.getIdSucursal())
                .orElseThrow(() -> new RuntimeException("Error: Sucursal no encontrada"));
        Marca marca = marcaRepository.findById(request.getIdMarca())
                .orElseThrow(() -> new RuntimeException("Error: Marca no encontrada"));
        Modelo modelo = modeloRepository.findById(request.getIdModelo())
                .orElseThrow(() -> new RuntimeException("Error: Modelo no encontrado"));
        TipoEquipo tipoEquipo = tipoEquipoRepository.findById(request.getIdTipoEquipo())
                .orElseThrow(() -> new RuntimeException("Error: Tipo de equipo no encontrado"));


        equipoOpt.setCodigoInventario(request.getCodigoInventario());
        equipoOpt.setNumeroSerie(request.getNumeroSerie());
        equipoOpt.setCaracteristicas(request.getCaracteristicas());
        equipoOpt.setTipoAdquisicion(EstadoTipoAdquisicion.valueOf(request.getTipoAdquisicion()));
        equipoOpt.setFechaAdquisicion(request.getFechaAdquisicion());
        equipoOpt.setProveedor(request.getProveedor());
        equipoOpt.setObservaciones(request.getObservaciones());
        equipoOpt.setFechaRegistro(request.getFechaRegistro());
        equipoOpt.setSucursal(sucursal);
        equipoOpt.setEstado(request.getEstado());
        equipoOpt.setTipoEquipo(tipoEquipo);
        equipoOpt.setMarca(marca);
        equipoOpt.setModelo(modelo);
        return equipoRepository.save(equipoOpt);
    }

    public List<EquipoPorSucursalDTO> obtenerEquiposDisponiblesPorSucursal(Integer idSucursal) {
        List<Equipo> equipos = equipoRepository.obtenerEquiposDisponiblesPorSucursal(idSucursal);
        return equipos.stream()
                .map(e -> new EquipoPorSucursalDTO(
                        e.getId(),
                        e.getCodigoInventario(),
                        e.getMarca().getNombre(),
                        e.getModelo().getNombre()
                ))
                .toList();
    }

    @Transactional
    public AsignacionResponse actualizarEstadoEquipo(Integer id, EquipoRequest request) {

        Equipo equipo = equipoRepository.findEquipoById(id);

        if (equipo == null) {
            return new AsignacionResponse(
                    null,
                    404,
                    "No se encontró un equipo con el ID " + id,
                    null
            );
        }

        equipo.setEstado(request.getEstado());
        equipoRepository.save(equipo);

        return new AsignacionResponse(
                null,
                200,
                "Equipo actualizado correctamente",
                equipo.getMarca().getNombre() + " - " + equipo.getModelo().getNombre() + " - " + equipo.getCodigoInventario()
        );

    }
}
