package com.example.exam.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Representa el objeto Pet tal como lo maneja la API externa de Petstore
 * (https://petstore.swagger.io/#/). Se ignoran los campos que no utilizamos
 * (category, photoUrls, tags) para no acoplarnos a todo el contrato externo.
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class PetStorePet {

	private Long id;
	private String name;
	private String status;
}
