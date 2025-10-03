package com.is.inventarioti.SInventarioTi.entity;

import com.is.inventarioti.SInventarioTi.enums.EstadoCargo;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "cargos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Cargo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nombre;

    @Enumerated(EnumType.STRING)
    private EstadoCargo estado = EstadoCargo.Activo;

    @ManyToOne
    @JoinColumn(name = "id_area")
    private Area area;
}
