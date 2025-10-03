package com.is.inventarioti.SInventarioTi.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "equipos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Equipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "codigo_inventario")
    private String codigoInventario;
    @Column(name = "numero_serie")
    private String numeroSerie;
    @Column(name = "caracteristicas")
    private String caracteristicas;
    @Column(name = "tipo_adquisicion")
    private String tipoAdquisicion;
    @Column(name = "fecha_adquisicion")
    private LocalDate fechaAdquisicion;
    @Column(name = "proveedor")
    private String proveedor;
    @Column(name = "estado")
    private String estado;
    @Column(name = "observaciones")
    private String observaciones;
    @Column(name = "fecha_registro")
    private LocalDate fechaRegistro;

    @ManyToOne
    @JoinColumn(name = "id_sucursal")
    private Sucursal sucursal;

    @ManyToOne
    @JoinColumn(name = "id_tipo_equipo")
    private TipoEquipo tipoEquipo;

    @ManyToOne
    @JoinColumn(name = "id_marca")
    private Marca marca;

    @ManyToOne
    @JoinColumn(name = "id_modelo")
    private Modelo modelo;

    @OneToMany(mappedBy = "equipo")
    private List<Asignacion> asignaciones;

    @OneToMany(mappedBy = "equipo")
    private List<Baja> bajas;
}
