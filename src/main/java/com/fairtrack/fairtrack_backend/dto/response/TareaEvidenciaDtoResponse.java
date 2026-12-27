package com.fairtrack.fairtrack_backend.dto.response;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.LocalDateTime;

public record TareaEvidenciaDtoResponse(
        @Schema(description = "ID único de la evidencia", example = "1")
        Long id,

        @Schema(description = "Tarea asociada a la evidencia")
        TareaDtoResponse tarea,

        @Schema(description = "Usuario que subió la evidencia")
        UsuarioDtoResponse subidoPor,

        @Schema(description = "Descripción del avance o evidencia", example = "Subí el documento con las gráficas y el análisis de error.")
        String descripcion,

        @Schema(description = "Enlace externo de la evidencia", example = "https://drive.google.com/file/d/abc123")
        String url,

        @Schema(description = "Resumen automático generado sobre la evidencia", example = "El estudiante completó las gráficas de velocidad y el análisis de error.")
        String resumenAuto,

        @Schema(description = "Fecha de subida de la evidencia", example = "2026-12-26T12:15:00")
        LocalDateTime creadoEn
) {
}