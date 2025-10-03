package com.is.inventarioti.SInventarioTi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.is.inventarioti.SInventarioTi.enums.EstadoArea;
import com.is.inventarioti.SInventarioTi.enums.EstadoTipoEquipo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "tipos_equipo")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class TipoEquipo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    @Column(name = "estado")
    @Enumerated(EnumType.STRING)
    private EstadoTipoEquipo estado = EstadoTipoEquipo.Activo;

    @OneToMany(mappedBy = "tipoEquipo")
    @JsonIgnore
    private List<Equipo> equipos;
}
