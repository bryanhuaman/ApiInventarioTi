package com.is.inventarioti.SInventarioTi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import com.is.inventarioti.SInventarioTi.enums.EstadoEmpleado;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "empleados")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Empleado {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String dni;
    private String nombres;
    private String apellidos;

    @Enumerated(EnumType.STRING)
    private EstadoEmpleado estado = EstadoEmpleado.Activo;

    @ManyToOne
    @JoinColumn(name = "id_sucursal")
    @JsonManagedReference
    @JsonIgnore
    private Sucursal sucursal;

    @ManyToOne
    @JoinColumn(name = "id_cargo")
    private Cargo cargo;

    @ManyToOne
    @JoinColumn(name = "id_area")
    private Area area;

    @OneToMany(mappedBy = "empleado")
    private List<Asignacion> asignaciones;
}
