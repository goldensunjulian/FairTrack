package com.fairtrack.fairtrack_backend.dto.response;

import com.fairtrack.fairtrack_backend.modelo.ModoArmado;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record ActividadDtoResponse(
        @Schema(description = "ID único de la actividad", example = "1")
        Long id,

        @Schema(description = "Curso al que pertenece la actividad")
        CursoDtoResponse curso,

        @Schema(description = "Título de la actividad", example = "Laboratorio de Caída Libre")
        String titulo,

        @Schema(description = "Descripción de la actividad", example = "Medir tiempos de caída y entregar informe con gráficas.")
        String descripcion,

        @Schema(description = "Máximo de integrantes por grupo", example = "4")
        Integer maxIntegrantes,

        @Schema(description = "Modo de armado de grupos", example = "AUTOINSCRIPCION")
        ModoArmado modoArmado,

        @Schema(description = "Fecha límite para armar grupos", example = "2027-01-10T23:59:00")
        LocalDateTime fechaLimiteGrupos,

        @Schema(description = "Fecha límite de entrega", example = "2027-01-17T23:59:00")
        LocalDateTime fechaLimiteEntrega,

        @Schema(description = "Fecha de creación de la actividad", example = "2026-12-26T11:15:00")
        LocalDateTime creadoEn
) {
}