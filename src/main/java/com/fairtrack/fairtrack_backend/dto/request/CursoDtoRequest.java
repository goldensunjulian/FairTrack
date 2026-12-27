package com.fairtrack.fairtrack_backend.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CursoDtoRequest(
        @Schema(description = "Nombre de la materia", example = "Física Mecánica")
        @NotBlank(message = "El nombre de la materia no puede estar vacío")
        @Size(max = 100, message = "El nombre de la materia no puede superar 100 caracteres")
        String nombreMateria,

        @Schema(description = "Grado o grupo del curso", example = "11-A")
        @NotBlank(message = "El grado o grupo no puede estar vacío")
        @Size(max = 30, message = "El grado o grupo no puede superar 30 caracteres")
        String gradoGrupo
) {
}