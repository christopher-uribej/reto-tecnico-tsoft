package com.example.exam.service;

import com.example.exam.client.PetStoreClient;
import com.example.exam.dto.AddPetRequest;
import com.example.exam.dto.AddPetResponse;
import com.example.exam.dto.PetResponse;
import com.example.exam.model.PetStorePet;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.UUID;

/**
 * Capa de negocio: orquesta el consumo de la API externa de Petstore,
 * imprime la información en consola y construye la respuesta del API.
 */
@Service
public class PetService {

	private static final Logger log = LoggerFactory.getLogger(PetService.class);

	private final PetStoreClient petStoreClient;

	public PetService(PetStoreClient petStoreClient) {
		this.petStoreClient = petStoreClient;
	}

	/**
	 * Obtiene una mascota consumiendo la API externa, la imprime en consola
	 * y la mapea a la respuesta del API.
	 */
	public PetResponse getPet(Long petId) {
		PetStorePet pet = petStoreClient.getPetById(petId);

		// Actividad 6: pintar la información obtenida en la consola antes de regresarla.
		log.info("Información obtenida desde Petstore (GET): {}", pet);

		return new PetResponse(pet.getId(), pet.getName(), pet.getStatus());
	}

	/**
	 * Almacena una mascota en el sistema externo, imprime la información en
	 * consola y construye la respuesta con transactionId (UUIDv4) y dateCreated.
	 */
	public AddPetResponse addPet(AddPetRequest request) {
		PetStorePet toStore = new PetStorePet(request.id(), request.name(), request.status());

		PetStorePet stored = petStoreClient.addPet(toStore);

		// Actividad 10.a: pintar la información obtenida en la consola antes de regresarla.
		log.info("Información almacenada en Petstore (POST): {}", stored);

		// Actividad 10.b: transactionId con formato UUIDv4 generado en la capa service.
		String transactionId = UUID.randomUUID().toString();

		// Actividad 10.c: dateCreated con la fecha actual del sistema.
		LocalDateTime dateCreated = LocalDateTime.now();

		boolean status = stored != null;
		String name = stored != null ? stored.getName() : request.name();

		return new AddPetResponse(transactionId, dateCreated, status, name);
	}
}
