package com.example.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Respuesta del API GET /api/pet/{petId}.
 * Parámetros de salida: id, name, status.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Información de la mascota consultada")
public class PetResponse {

	@Schema(example = "10000023")
	private Long id;

	@Schema(example = "testingPet1")
	private String name;

	@Schema(example = "available")
	private String status;
}
