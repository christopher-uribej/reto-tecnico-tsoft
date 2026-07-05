package com.example.exam.controller;

import com.example.exam.dto.ErrorResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

/**
 * Manejo de errores de las APIs propias: traduce los fallos del sistema
 * externo (Petstore) a códigos HTTP apropiados en lugar de un 500 genérico.
 */
@RestControllerAdvice
public class ApiExceptionHandler {

	private static final Logger log = LoggerFactory.getLogger(ApiExceptionHandler.class);

	/** La API externa respondió 404: la mascota no existe. */
	@ExceptionHandler(HttpClientErrorException.NotFound.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorResponse handleNotFound(HttpClientErrorException.NotFound ex) {
		return new ErrorResponse("Pet not found");
	}

	/** La API externa no está disponible o respondió con error. */
	@ExceptionHandler(RestClientException.class)
	@ResponseStatus(HttpStatus.BAD_GATEWAY)
	public ErrorResponse handleExternalError(RestClientException ex) {
		log.error("Error al consumir la API externa de Petstore", ex);
		return new ErrorResponse("Error communicating with external Petstore API");
	}
}
