package com.fairtrack.fairtrack_backend.dto.response;

import com.fairtrack.fairtrack_backend.modelo.EstadoTarea;
import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record TareaDtoResponse(
        @Schema(description = "ID único de la tarea", example = "1")
        Long id,

        @Schema(description = "Grupo al que pertenece la tarea")
        GrupoDtoResponse grupo,

        @Schema(description = "Título de la tarea", example = "Graficar velocidad vs tiempo")
        String titulo,

        @Schema(description = "Descripción de la tarea", example = "Usar los datos tomados en el laboratorio y generar la gráfica en Excel.")
        String descripcion,

        @Schema(description = "Estudiante responsable de la tarea (puede ser nulo)")
        UsuarioDtoResponse responsable,

        @Schema(description = "Estado actual de la tarea", example = "PENDIENTE")
        EstadoTarea estado,

        @Schema(description = "Fecha límite de la tarea", example = "2027-01-15T23:59:00")
        LocalDateTime fechaLimite,

        @Schema(description = "Última fecha de actualización", example = "2026-12-26T12:10:00")
        LocalDateTime actualizadoEn
) {
}