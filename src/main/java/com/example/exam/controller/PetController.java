package com.example.exam.controller;

import com.example.exam.dto.AddPetRequest;
import com.example.exam.dto.AddPetResponse;
import com.example.exam.dto.PetResponse;
import com.example.exam.service.PetService;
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
public class PetController {

	private final PetService petService;

	public PetController(PetService petService) {
		this.petService = petService;
	}

	/**
	 * GET /api/pet/{petId}
	 * Parámetro de entrada: petId (Path Parameter).
	 * Salida: id, name, status.
	 */
	@GetMapping("/{petId}")
	public ResponseEntity<PetResponse> getPet(@PathVariable("petId") Long petId) {
		return ResponseEntity.ok(petService.getPet(petId));
	}

	/**
	 * POST /api/pet
	 * Entrada: id, status, name.
	 * Salida: transactionId, dateCreated, status, name.
	 */
	@PostMapping
	public ResponseEntity<AddPetResponse> addPet(@RequestBody AddPetRequest request) {
		return ResponseEntity.status(HttpStatus.CREATED).body(petService.addPet(request));
	}
}
