package com.example.exam.dto;

import java.time.LocalDateTime;

/**
 * Respuesta del API POST /api/pet.
 * Parámetros de salida: transactionId, dateCreated, status, name.
 *
 * - transactionId: UUIDv4 generado en la capa service.
 * - dateCreated: fecha actual del sistema.
 * - status: indica si la mascota se almacenó correctamente en el sistema externo.
 * - name: nombre de la mascota almacenada.
 */
public record AddPetResponse(String transactionId, LocalDateTime dateCreated, Boolean status, String name) {
}
