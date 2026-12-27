package com.fairtrack.fairtrack_backend.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record UsuarioDtoResponse(
        @Schema(description = "ID único del usuario", example = "1")
        Long id,

        @Schema(description = "Nombre completo del usuario", example = "Laura Gómez")
        String nombre,

        @Schema(description = "Correo electrónico del usuario", example = "laura.gomez@colegio.edu.co")
        String correo,

        @Schema(description = "Nombre del rol asignado", example = "DOCENTE")
        String rol,

        @Schema(description = "Fecha de registro del usuario", example = "2026-12-26T10:30:00")
        LocalDateTime creadoEn
) {
}