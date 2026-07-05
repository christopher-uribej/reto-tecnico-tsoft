package com.example.exam.controller;

import com.example.exam.dto.AddPetRequest;
import com.example.exam.dto.AddPetResponse;
import com.example.exam.dto.PetResponse;
import com.example.exam.service.PetService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * APIs REST expuestas por el proyecto.
 */
@RestController
@RequestMapping("/api/pet")
@RequiredArgsConstructor
@Tag(name = "Pet", description = "Operaciones sobre mascotas (proxy de Petstore)")
public class PetController {

	private final PetService petService;

	/**
	 * GET /api/pet/{petId}
	 * Parámetro de entrada: petId (Path Parameter).
	 * Salida: id, name, status.
	 */
	@GetMapping("/{petId}")
	@Operation(summary = "Consultar una mascota por id")
	@ApiResponses({
			@ApiResponse(responseCode = "200", description = "Mascota encontrada"),
			@ApiResponse(responseCode = "404", description = "Mascota no encontrada"),
			@ApiResponse(responseCode = "502", description = "Error con la API externa")
	})
	public ResponseEntity<PetResponse> getPet(@PathVariable("petId") Long petId) {
		return ResponseEntity.ok(petService.getPet(petId));
	}

	/**
	 * POST /api/pet
	 * Entrada: id, status, name.
	 * Salida: transactionId, dateCreated, status, name.
	 */
	@PostMapping
	@Operation(summary = "Registrar una mascota")
	@ApiResponses({
			@ApiResponse(responseCode = "201", description = "Mascota registrada"),
			@ApiResponse(responseCode = "400", description = "Datos de entrada inválidos"),
			@ApiResponse(responseCode = "502", description = "Error con la API externa")
	})
	public ResponseEntity<AddPetResponse> addPet(@Valid @RequestBody AddPetRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(petService.addPet(request));
	}
}
