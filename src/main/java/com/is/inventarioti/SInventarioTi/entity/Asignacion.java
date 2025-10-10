package com.is.inventarioti.SInventarioTi.entity;

import com.is.inventarioti.SInventarioTi.enums.EstadoAsignacion;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "asignaciones")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Asignacion {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;
    @Column(name = "fecha_entrega")
    private LocalDate fechaEntrega;
    @Column(name = "fecha_devolucion")
    private LocalDate fechaDevolucion;
    @Column(name = "estado_asignacion")
    @Enumerated(EnumType.STRING)
    private EstadoAsignacion estadoAsignacion;
    @Column(name = "observaciones_entrega")
    private String observacionesEntrega;
    @Column(name = "observaciones_devolucion")
    private String observacionesDevolucion;
    @Column(name = "acta_firmada_path")
    private String actaFirmadaPath;
    @Column(name = "acta_devolucion_path")
    private String actaDevolucionPath;
    @Column(name = "imagen_devolucion_1")
    private String imagenDevolucion1;
    @Column(name = "imagen_devolucion_2")
    private String imagenDevolucion2;
    @Column(name = "imagen_devolucion_3")
    private String imagenDevolucion3;

    @ManyToOne
    @JoinColumn(name = "id_equipo")
    private Equipo equipo;

    @ManyToOne
    @JoinColumn(name = "id_empleado")
    private Empleado empleado;
}
