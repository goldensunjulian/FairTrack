package com.fairtrack.fairtrack_backend.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record GrupoDtoResponse(
        @Schema(description = "ID único del grupo", example = "1")
        Long id,

        @Schema(description = "Actividad a la que pertenece el grupo")
        ActividadDtoResponse actividad,

        @Schema(description = "Nombre del grupo", example = "Equipo Alpha")
        String nombre,

        @Schema(description = "Fecha de creación del grupo", example = "2026-12-26T12:00:00")
        LocalDateTime creadoEn
) {
}