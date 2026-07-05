package com.example.exam.service;

import com.example.exam.client.PetStoreClient;
import com.example.exam.dto.AddPetRequest;
import com.example.exam.dto.AddPetResponse;
import com.example.exam.dto.PetResponse;
import com.example.exam.mapper.PetMapper;
import com.example.exam.model.PetStorePet;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Capa de negocio: orquesta el consumo de la API externa de Petstore,
 * imprime la información en consola y construye la respuesta del API.
 */
@Slf4j
@Service
@RequiredArgsConstructor
public class PetService {

	private final PetStoreClient petStoreClient;
	private final PetMapper petMapper;

	/**
	 * Obtiene una mascota consumiendo la API externa, la imprime en consola
	 * y la mapea a la respuesta del API.
	 */
	public PetResponse getPet(Long petId) {
		PetStorePet pet = petStoreClient.getPetById(petId);

		// Actividad 6: pintar la información obtenida en la consola antes de regresarla.
		log.info("Información obtenida desde Petstore (GET): {}", pet);

		return petMapper.toPetResponse(pet);
	}

	/**
	 * Almacena una mascota en el sistema externo, imprime la información en
	 * consola y construye la respuesta con transactionId (UUIDv4) y dateCreated.
	 */
	public AddPetResponse addPet(AddPetRequest request) {
		PetStorePet toStore = petMapper.toPetStorePet(request);

		PetStorePet stored = petStoreClient.addPet(toStore);

		// Actividad 10.a: pintar la información obtenida en la consola antes de regresarla.
		log.info("Información almacenada en Petstore (POST): {}", stored);

		return AddPetResponse.builder()
				// Actividad 10.b: transactionId con formato UUIDv4 generado en la capa service.
				.transactionId(UUID.randomUUID().toString())
				// Actividad 10.c: dateCreated con la fecha actual del sistema.
				.dateCreated(LocalDateTime.now())
				.status(stored != null)
				.name(stored != null ? stored.getName() : request.getName())
				.build();
	}
}
