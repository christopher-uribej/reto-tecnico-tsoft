package com.example.exam.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

/**
 * Representa el objeto Pet tal como lo maneja la API externa de Petstore
 * (<a href="https://petstore.swagger.io/#/">...</a>). Se ignoran los campos que no utilizamos
 * (category, photoUrls, tags) para no acoplarnos a todo el contrato externo.
 */
@JsonIgnoreProperties(ignoreUnknown = true)
public class PetStorePet {

	private Long id;
	private String name;
	private String status;

	public PetStorePet() {
	}

	public PetStorePet(Long id, String name, String status) {
		this.id = id;
		this.name = name;
		this.status = status;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	@Override
	public String toString() {
		return "PetStorePet{id=" + id + ", name='" + name + "', status='" + status + "'}";
	}
}
