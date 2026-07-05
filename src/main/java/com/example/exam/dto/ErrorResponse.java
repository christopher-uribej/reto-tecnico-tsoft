package com.example.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;

/**
 * Respuesta estándar de error de las APIs propias.
 */
@Schema(description = "Detalle de un error")
public record ErrorResponse(@Schema(example = "Pet not found") String message) {
}
