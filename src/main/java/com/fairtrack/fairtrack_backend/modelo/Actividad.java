package com.fairtrack.fairtrack_backend.modelo;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDateTime;

@Entity
@Table(name = "actividades")
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class Actividad {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "curso_id", nullable = false)
    private Curso curso;

    @Column(nullable = false, length = 150)
    private String titulo;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(name = "max_integrantes", nullable = false)
    private Integer maxIntegrantes;

    @Enumerated(EnumType.STRING)
    @Column(name = "modo_armado", nullable = false, length = 20)
    private ModoArmado modoArmado = ModoArmado.AUTOINSCRIPCION;

    @Column(name = "fecha_limite_grupos", nullable = false)
    private LocalDateTime fechaLimiteGrupos;

    @Column(name = "fecha_limite_entrega", nullable = false)
    private LocalDateTime fechaLimiteEntrega;

    @Column(name = "creado_en", insertable = false, updatable = false)
    private LocalDateTime creadoEn;
}