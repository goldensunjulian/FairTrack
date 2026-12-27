package com.fairtrack.fairtrack_backend.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record CursoDtoResponse(
        @Schema(description = "ID único del curso", example = "1")
        Long id,

        @Schema(description = "Nombre de la materia", example = "Física Mecánica")
        String nombreMateria,

        @Schema(description = "Grado o grupo del curso", example = "11-A")
        String gradoGrupo,

        @Schema(description = "Docente titular del curso")
        UsuarioDtoResponse docente,

        @Schema(description = "Cantidad de estudiantes inscritos", example = "28")
        int cantidadEstudiantes,

        @Schema(description = "Fecha de creación del curso", example = "2026-12-26T11:00:00")
        LocalDateTime creadoEn
) {
}