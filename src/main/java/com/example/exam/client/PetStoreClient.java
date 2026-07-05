package com.example.exam.client;

import com.example.exam.model.PetStorePet;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;

/**
 * Cliente encargado de conectarse a la API externa de Petstore
 * (<a href="https://petstore.swagger.io/#/">...</a>).
 */
@Component
public class PetStoreClient {

	private final RestClient restClient;

	public PetStoreClient(@Value("${petstore.base-url}") String baseUrl) {
		this.restClient = RestClient.builder()
				.baseUrl(baseUrl)
				.build();
	}

	/**
	 * Consume GET /pet/{petId} de la API externa.
	 */
	public PetStorePet getPetById(Long petId) {
		return restClient.get()
				.uri("/pet/{petId}", petId)
				.retrieve()
				.body(PetStorePet.class);
	}

	/**
	 * Consume POST /pet de la API externa para almacenar la mascota.
	 */
	public PetStorePet addPet(PetStorePet pet) {
		return restClient.post()
				.uri("/pet")
				.body(pet)
				.retrieve()
				.body(PetStorePet.class);
	}
}
