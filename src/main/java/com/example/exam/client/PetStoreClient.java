package com.example.exam.client;

import com.example.exam.model.PetStorePet;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import io.github.resilience4j.retry.annotation.Retry;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClient;

/**
 * Cliente encargado de conectarse a la API externa de Petstore
 * (https://petstore.swagger.io/#/).
 *
 * Las llamadas se protegen con Resilience4j:
 * - @Retry: reintenta ante fallos transitorios (timeouts, 5xx).
 * - @CircuitBreaker: abre el circuito si la API externa falla de forma sostenida.
 * Los errores 4xx (p. ej. 404) se ignoran para no reintentar ni abrir el circuito
 * por una petición inválida del cliente.
 */
@Slf4j
@Component
public class PetStoreClient {

	private static final String BACKEND = "petstore";

	private final RestClient restClient;

	public PetStoreClient(@Value("${petstore.base-url}") String baseUrl) {
		this.restClient = RestClient.builder()
				.baseUrl(baseUrl)
				.build();
	}

	/**
	 * Consume GET /pet/{petId} de la API externa.
	 */
	@Retry(name = BACKEND)
	@CircuitBreaker(name = BACKEND, fallbackMethod = "getPetByIdFallback")
	public PetStorePet getPetById(Long petId) {
		return restClient.get()
				.uri("/pet/{petId}", petId)
				.retrieve()
				.body(PetStorePet.class);
	}

	/**
	 * Consume POST /pet de la API externa para almacenar la mascota.
	 */
	@Retry(name = BACKEND)
	@CircuitBreaker(name = BACKEND, fallbackMethod = "addPetFallback")
	public PetStorePet addPet(PetStorePet pet) {
		return restClient.post()
				.uri("/pet")
				.body(pet)
				.retrieve()
				.body(PetStorePet.class);
	}

	// --- Fallbacks (se invocan cuando el circuito está abierto o se agotan los reintentos) ---

	@SuppressWarnings("unused")
	private PetStorePet getPetByIdFallback(Long petId, HttpClientErrorException ex) {
		// Un 4xx (p. ej. 404) es una respuesta legítima del negocio: se propaga tal cual.
		throw ex;
	}

	@SuppressWarnings("unused")
	private PetStorePet getPetByIdFallback(Long petId, Throwable ex) {
		log.error("Petstore no disponible al consultar la mascota {}", petId, ex);
		throw new PetStoreUnavailableException("No fue posible consultar la mascota en Petstore", ex);
	}

	@SuppressWarnings("unused")
	private PetStorePet addPetFallback(PetStorePet pet, HttpClientErrorException ex) {
		throw ex;
	}

	@SuppressWarnings("unused")
	private PetStorePet addPetFallback(PetStorePet pet, Throwable ex) {
		log.error("Petstore no disponible al registrar la mascota {}", pet, ex);
		throw new PetStoreUnavailableException("No fue posible registrar la mascota en Petstore", ex);
	}
}
