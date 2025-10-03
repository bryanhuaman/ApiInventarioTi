package com.is.inventarioti.SInventarioTi.entity;


import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Table(name = "bajas")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Baja {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "fecha_baja")
    private LocalDate fechaBaja;
    @Column(name = "motivo")
    private String motivo;
    @Column(name = "descripcion_motivo")
    private String descripcionMotivo;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    @ManyToOne
    @JoinColumn(name = "id_usuario_responsable")
    private Usuario usuarioResponsable;
}
