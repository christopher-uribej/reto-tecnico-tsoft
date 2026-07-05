package com.example.exam.client;

/**
 * Se lanza cuando la API externa de Petstore no está disponible
 * (fallo sostenido, circuito abierto o reintentos agotados).
 */
public class PetStoreUnavailableException extends RuntimeException {

	public PetStoreUnavailableException(String message, Throwable cause) {
		super(message, cause);
	}
}
