package com.fairtrack.fairtrack_backend.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotNull;

public record GrupoMiembroDtoRequest(
        @Schema(description = "ID del grupo al que se unirá el estudiante", example = "1")
        @NotNull(message = "El ID del grupo no puede ser nulo")
        Long grupoId,

        @Schema(description = "ID del estudiante que se une o es asignado al grupo", example = "5")
        @NotNull(message = "El ID del estudiante no puede ser nulo")
        Long estudianteId
) {
}