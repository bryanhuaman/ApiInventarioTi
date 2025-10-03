package com.is.inventarioti.SInventarioTi.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.is.inventarioti.SInventarioTi.enums.EstadoMarca;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Entity
@Table(name = "marcas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Marca {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;
    @Enumerated(EnumType.STRING)
    private EstadoMarca estado = EstadoMarca.Activo;

    @OneToMany(mappedBy = "marca")
    @JsonIgnore
    private List<Modelo> modelos;

    @OneToMany(mappedBy = "marca")
    @JsonIgnore
    private List<Equipo> equipos;
}
