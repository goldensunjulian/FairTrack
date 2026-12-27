package com.fairtrack.fairtrack_backend.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record TareaEvidenciaDtoRequest(
        @Schema(description = "ID de la tarea a la que pertenece la evidencia", example = "1")
        @NotNull(message = "El ID de la tarea no puede ser nulo")
        Long tareaId,

        @Schema(description = "Descripción del avance o aporte realizado", example = "Subí el documento con las gráficas y el análisis de error.")
        @NotBlank(message = "La descripción de la evidencia no puede estar vacía")
        String descripcion,

        @Schema(description = "Enlace externo al archivo o repositorio (opcional)", example = "https://drive.google.com/file/d/abc123")
        @Size(max = 500, message = "La URL no puede superar 500 caracteres")
        String url
) {
}