package com.fairtrack.fairtrack_backend.dto.request;

import com.fairtrack.fairtrack_backend.modelo.EstadoTarea;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record TareaDtoRequest(
        @Schema(description = "ID del grupo al que pertenece la tarea", example = "1")
        @NotNull(message = "El ID del grupo no puede ser nulo")
        Long grupoId,

        @Schema(description = "Título de la tarea", example = "Graficar velocidad vs tiempo")
        @NotBlank(message = "El título de la tarea no puede estar vacío")
        @Size(max = 150, message = "El título no puede superar 150 caracteres")
        String titulo,

        @Schema(description = "Descripción detallada de la tarea", example = "Usar los datos tomados en el laboratorio y generar la gráfica en Excel.")
        String descripcion,

        @Schema(description = "ID del estudiante responsable (opcional al crear)", example = "5")
        Long responsableId,

        @Schema(description = "Estado de la tarea (PENDIENTE, EN_PROGRESO, COMPLETADA)", example = "PENDIENTE")
        EstadoTarea estado,

        @Schema(description = "Fecha límite de la tarea (opcional)", example = "2027-01-15T23:59:00")
        LocalDateTime fechaLimite
) {
}