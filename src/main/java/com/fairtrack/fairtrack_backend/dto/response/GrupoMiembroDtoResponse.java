package com.fairtrack.fairtrack_backend.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record GrupoMiembroDtoResponse(
        @Schema(description = "ID único del registro de miembro", example = "1")
        Long id,

        @Schema(description = "Grupo al que pertenece el estudiante")
        GrupoDtoResponse grupo,

        @Schema(description = "Estudiante integrante del grupo")
        UsuarioDtoResponse estudiante,

        @Schema(description = "Fecha y hora en que se unió al grupo", example = "2026-12-26T12:05:00")
        LocalDateTime unidoEn
) {
}