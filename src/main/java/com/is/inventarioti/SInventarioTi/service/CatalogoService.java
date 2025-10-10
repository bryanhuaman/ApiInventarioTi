package com.is.inventarioti.SInventarioTi.service;

import com.is.inventarioti.SInventarioTi.dao.*;
import com.is.inventarioti.SInventarioTi.entity.*;
import com.is.inventarioti.SInventarioTi.enums.*;
import jakarta.transaction.Transactional;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
@AllArgsConstructor
public class CatalogoService {

    private final SucursalRepository sucursalRepository;
    private final MarcaRepository marcaRepository;
    private final ModeloRepository modeloRepository;
    private final AreaRepository areaRepository;
    private final CargoRepository cargoRepository;
    private final TipoEquipoRepository tipoEquipoRepository;

    @Transactional
    public void cambiarEstado(String action,Integer id, String type) {
        String estado = action.equalsIgnoreCase("desactivate") ? "Inactivo" : "Activo";

        switch (type.toLowerCase()) {
            case "sucursal" -> sucursalRepository.findById(id).ifPresent(s -> {
                s.setEstado(EstadoSucursal.valueOf(estado));
                sucursalRepository.save(s);
            });
            case "marca" -> marcaRepository.findById(id).ifPresent(m -> {
                m.setEstado(EstadoMarca.valueOf(estado));
                marcaRepository.save(m);
            });
            case "modelo" -> modeloRepository.findById(id).ifPresent(m -> {
                m.setEstado(EstadoModelo.valueOf(estado));
                modeloRepository.save(m);
            });
            case "area" -> areaRepository.findById(id).ifPresent(a -> {
                a.setEstado(EstadoArea.valueOf(estado));
                areaRepository.save(a);
            });
            case "cargo" -> cargoRepository.findById(id).ifPresent(c -> {
                c.setEstado(EstadoCargo.valueOf(estado));
                cargoRepository.save(c);
            });
            case "tipo" -> tipoEquipoRepository.findById(id).ifPresent(t -> {
                t.setEstado(EstadoTipoEquipo.valueOf(estado));
                tipoEquipoRepository.save(t);
            });
            default -> throw new IllegalArgumentException("Tipo no soportado: " + type);
        }
    }

    @Transactional
    public void agregarElemento(String catalogo, Map<String, Object> data) {
        switch (catalogo) {
            case "tipo":
                TipoEquipo tipo = new TipoEquipo();
                tipo.setNombre((String) data.get("nombre"));
                tipoEquipoRepository.save(tipo);
                break;

            case "marca":
                Marca marca = new Marca();
                marca.setNombre((String) data.get("nombre"));
                marcaRepository.save(marca);
                break;

            case "area":
                Area area = new Area();
                area.setNombre((String) data.get("nombre"));
                areaRepository.save(area);
                break;

            case "modelo":
                Integer idMarca = Integer.parseInt(data.get("id_marca").toString());
                Marca marcaModelo = new Marca();
                marcaModelo.setId(idMarca);

                Modelo modelo = new Modelo();
                modelo.setNombre((String) data.get("nombre"));
                modelo.setMarca(marcaModelo);
                modeloRepository.save(modelo);
                break;

            case "cargo":
                Integer idArea = Integer.parseInt(data.get("id_area").toString());
                Area areaCargo = new Area();
                areaCargo.setId(idArea);

                Cargo cargo = new Cargo();
                cargo.setNombre((String) data.get("nombre"));
                cargo.setArea(areaCargo);
                cargoRepository.save(cargo);
                break;

            case "sucursal":
                Sucursal sucursal = new Sucursal();
                sucursal.setNombre((String) data.get("nombre_sucursal"));
                sucursal.setDireccion((String) data.get("direccion_sucursal"));
                sucursalRepository.save(sucursal);
                break;

            default:
                throw new IllegalArgumentException("Catálogo no válido: " + catalogo);
        }
    }





}
