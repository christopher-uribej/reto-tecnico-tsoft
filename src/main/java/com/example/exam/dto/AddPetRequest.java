package com.example.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Cuerpo de entrada del API POST /api/pet.
 * Parámetros de entrada: id, status, name.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Datos de la mascota a registrar")
public class AddPetRequest {

	@NotNull(message = "id es obligatorio")
	@Positive(message = "id debe ser positivo")
	@Schema(example = "10000023")
	private Long id;

	@NotBlank(message = "status es obligatorio")
	@Schema(example = "available")
	private String status;

	@NotBlank(message = "name es obligatorio")
	@Schema(example = "testingPet1")
	private String name;
}
