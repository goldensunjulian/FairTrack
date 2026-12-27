package com.fairtrack.fairtrack_backend.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record GrupoDtoRequest(
        @Schema(description = "ID de la actividad a la que pertenece el grupo", example = "1")
        @NotNull(message = "El ID de la actividad no puede ser nulo")
        Long actividadId,

        @Schema(description = "Nombre del grupo de trabajo", example = "Equipo Alpha")
        @NotBlank(message = "El nombre del grupo no puede estar vacío")
        @Size(max = 80, message = "El nombre del grupo no puede superar 80 caracteres")
        String nombre
) {
}