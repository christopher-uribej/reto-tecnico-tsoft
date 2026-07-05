package com.example.exam.controller;

import com.example.exam.client.PetStoreUnavailableException;
import com.example.exam.dto.ErrorResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestControllerAdvice;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.RestClientException;

import java.util.stream.Collectors;

/**
 * Manejo de errores de las APIs propias: traduce los fallos del sistema
 * externo (Petstore) y de validación a códigos HTTP apropiados en lugar
 * de un 500 genérico.
 */
@Slf4j
@RestControllerAdvice
public class ApiExceptionHandler {

	/** Validación de entrada fallida (@Valid). */
	@ExceptionHandler(MethodArgumentNotValidException.class)
	@ResponseStatus(HttpStatus.BAD_REQUEST)
	public ErrorResponse handleValidation(MethodArgumentNotValidException ex) {
		String message = ex.getBindingResult().getFieldErrors().stream()
				.map(err -> err.getField() + ": " + err.getDefaultMessage())
				.collect(Collectors.joining(", "));
		return new ErrorResponse(message);
	}

	/** La API externa respondió 404: la mascota no existe. */
	@ExceptionHandler(HttpClientErrorException.NotFound.class)
	@ResponseStatus(HttpStatus.NOT_FOUND)
	public ErrorResponse handleNotFound(HttpClientErrorException.NotFound ex) {
		return new ErrorResponse("Pet not found");
	}

	/** La API externa no está disponible (circuito abierto / reintentos agotados). */
	@ExceptionHandler(PetStoreUnavailableException.class)
	@ResponseStatus(HttpStatus.BAD_GATEWAY)
	public ErrorResponse handleUnavailable(PetStoreUnavailableException ex) {
		log.error("Petstore no disponible", ex);
		return new ErrorResponse(ex.getMessage());
	}

	/** Cualquier otro error al consumir la API externa. */
	@ExceptionHandler(RestClientException.class)
	@ResponseStatus(HttpStatus.BAD_GATEWAY)
	public ErrorResponse handleExternalError(RestClientException ex) {
		log.error("Error al consumir la API externa de Petstore", ex);
		return new ErrorResponse("Error communicating with external Petstore API");
	}
}
