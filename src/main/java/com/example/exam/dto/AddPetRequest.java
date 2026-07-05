package com.example.exam.dto;

/**
 * Cuerpo de entrada del API POST /api/pet.
 * Parámetros de entrada: id, status, name.
 */
public record AddPetRequest(Long id, String status, String name) {
}
