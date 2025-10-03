package com.is.inventarioti.SInventarioTi.entity;

import com.is.inventarioti.SInventarioTi.enums.EstadoArea;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "areas")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Area {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "nombre")
    private String nombre;

    @Column(name = "estado")
    @Enumerated(EnumType.STRING)
    private EstadoArea estado = EstadoArea.Activo;


}
