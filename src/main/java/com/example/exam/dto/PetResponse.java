package com.example.exam.dto;

/**
 * Respuesta del API GET /api/pet/{petId}.
 * Parámetros de salida: id, name, status.
 */
public record PetResponse(Long id, String name, String status) {
}
