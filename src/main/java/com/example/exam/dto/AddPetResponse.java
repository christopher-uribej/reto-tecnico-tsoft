package com.example.exam.dto;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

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
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "Resultado del registro de la mascota")
public class AddPetResponse {

	@Schema(example = "60cc5c22-3250-4e07-a519-a6dab99c6713")
	private String transactionId;

	@Schema(example = "2024-06-25T19:22:42.181753")
	private LocalDateTime dateCreated;

	@Schema(example = "true")
	private Boolean status;

	@Schema(example = "testingPet1")
	private String name;
}
