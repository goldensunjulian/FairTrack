package com.fairtrack.fairtrack_backend.dto.request;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record UsuarioDtoRequest(
        @Schema(description = "Nombre completo del usuario", example = "Laura Gómez")
        @NotBlank(message = "El nombre no puede estar vacío")
        @Size(max = 100, message = "El nombre no puede superar 100 caracteres")
        String nombre,

        @Schema(description = "Correo electrónico institucional o personal", example = "laura.gomez@colegio.edu.co")
        @NotBlank(message = "El correo no puede estar vacío")
        @Email(message = "El formato del correo no es válido")
        @Size(max = 150, message = "El correo no puede superar 150 caracteres")
        String correo
) {
}