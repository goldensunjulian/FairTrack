package com.fairtrack.fairtrack_backend.modelo;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "tarea_evidencias")
@Getter @Setter
@NoArgsConstructor @AllArgsConstructor
@Builder
public class TareaEvidencia {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "tarea_id", nullable = false)
    private Tarea tarea;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "subido_por_id")
    private Usuario subidoPor;

    @Column(columnDefinition = "TEXT")
    private String descripcion;

    @Column(length = 500)
    private String url;

    @Column(name = "resumen_auto", columnDefinition = "TEXT")
    private String resumenAuto;

    @Column(name = "creado_en", insertable = false, updatable = false)
    private LocalDateTime creadoEn;
}