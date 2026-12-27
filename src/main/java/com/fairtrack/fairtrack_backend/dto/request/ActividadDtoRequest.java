package com.fairtrack.fairtrack_backend.dto.request;

import com.fairtrack.fairtrack_backend.modelo.ModoArmado;
import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDateTime;

public record ActividadDtoRequest(
        @Schema(description = "ID del curso al que pertenece la actividad", example = "1")
        @NotNull(message = "El ID del curso no puede ser nulo")
        Long cursoId,

        @Schema(description = "Título de la actividad grupal", example = "Laboratorio de Caída Libre")
        @NotBlank(message = "El título no puede estar vacío")
        @Size(max = 150, message = "El título no puede superar 150 caracteres")
        String titulo,

        @Schema(description = "Instrucciones detalladas de la actividad", example = "Medir tiempos de caída y entregar informe con gráficas.")
        String descripcion,

        @Schema(description = "Cantidad máxima de integrantes por grupo", example = "4")
        @NotNull(message = "El máximo de integrantes no puede ser nulo")
        @Min(value = 2, message = "El máximo de integrantes debe ser al menos 2")
        Integer maxIntegrantes,

        @Schema(description = "Modo de armado de grupos (AUTOINSCRIPCION o ASIGNADO)", example = "AUTOINSCRIPCION")
        @NotNull(message = "El modo de armado no puede ser nulo")
        ModoArmado modoArmado,

        @Schema(description = "Fecha y hora límite para conformar grupos", example = "2027-01-10T23:59:00")
        @NotNull(message = "La fecha límite de grupos no puede ser nula")
        LocalDateTime fechaLimiteGrupos,

        @Schema(description = "Fecha y hora límite para entregar la actividad", example = "2027-01-17T23:59:00")
        @NotNull(message = "La fecha límite de entrega no puede ser nula")
        LocalDateTime fechaLimiteEntrega
) {
}