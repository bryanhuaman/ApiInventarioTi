package com.is.inventarioti.SInventarioTi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.is.inventarioti.SInventarioTi.enums.EstadoArea;
import com.is.inventarioti.SInventarioTi.enums.EstadoModelo;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "modelos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Modelo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @ManyToOne
    @JoinColumn(name = "id_marca")
    private Marca marca;

    private String nombre;
    @Enumerated(EnumType.STRING)
    private EstadoModelo estado = EstadoModelo.Activo;

    @OneToMany(mappedBy = "modelo")
    @JsonIgnore
    private List<Equipo> equipos;
}
