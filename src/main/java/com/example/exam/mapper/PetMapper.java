package com.example.exam.mapper;

import com.example.exam.dto.AddPetRequest;
import com.example.exam.dto.PetResponse;
import com.example.exam.model.PetStorePet;
import org.mapstruct.Mapper;

/**
 * Mapeo entre los objetos de la API externa (PetStorePet) y los DTOs propios.
 * MapStruct genera la implementación en tiempo de compilación.
 */
@Mapper(componentModel = "spring")
public interface PetMapper {

	/** Convierte la mascota de Petstore a la respuesta del GET. */
	PetResponse toPetResponse(PetStorePet pet);

	/** Convierte la petición del POST al objeto que espera Petstore. */
	PetStorePet toPetStorePet(AddPetRequest request);
}
