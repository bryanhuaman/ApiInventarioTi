package com.is.inventarioti.SInventarioTi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.is.inventarioti.SInventarioTi.enums.EstadoSucursal;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "sucursales")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Sucursal {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    private String direccion;
    private String telefono;

    @Enumerated(EnumType.STRING)
    private EstadoSucursal estado = EstadoSucursal.Activo;

    @OneToMany(mappedBy = "sucursal")
    @JsonIgnore
    private List<Usuario> usuarios;

    @OneToMany(mappedBy = "sucursal")
    @JsonManagedReference
    @JsonIgnore
    private List<Empleado> empleados;

    @OneToMany(mappedBy = "sucursal")
    @JsonIgnore
    private List<Equipo> equipos;
}
