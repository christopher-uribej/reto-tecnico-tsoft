package com.example.exam.service;

import com.example.exam.client.PetStoreClient;
import com.example.exam.dto.AddPetRequest;
import com.example.exam.dto.AddPetResponse;
import com.example.exam.dto.PetResponse;
import com.example.exam.mapper.PetMapper;
import com.example.exam.model.PetStorePet;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.UUID;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class PetServiceTest {

	@Mock
	private PetStoreClient petStoreClient;

	@Mock
	private PetMapper petMapper;

	@InjectMocks
	private PetService petService;

	@Test
	void getPet_devuelveLaMascotaMapeada() {
		PetStorePet pet = PetStorePet.builder().id(1L).name("firulais").status("available").build();
		PetResponse mapped = PetResponse.builder().id(1L).name("firulais").status("available").build();
		when(petStoreClient.getPetById(1L)).thenReturn(pet);
		when(petMapper.toPetResponse(pet)).thenReturn(mapped);

		PetResponse result = petService.getPet(1L);

		assertThat(result).isEqualTo(mapped);
		verify(petStoreClient).getPetById(1L);
	}

	@Test
	void addPet_generaTransactionIdUuidV4YFecha() {
		AddPetRequest request = AddPetRequest.builder().id(1L).status("available").name("firulais").build();
		PetStorePet toStore = PetStorePet.builder().id(1L).name("firulais").status("available").build();
		when(petMapper.toPetStorePet(request)).thenReturn(toStore);
		when(petStoreClient.addPet(any(PetStorePet.class))).thenReturn(toStore);

		AddPetResponse result = petService.addPet(request);

		// transactionId debe ser un UUID válido (v4)
		UUID uuid = UUID.fromString(result.getTransactionId());
		assertThat(uuid.version()).isEqualTo(4);
		assertThat(result.getDateCreated()).isNotNull();
		assertThat(result.getStatus()).isTrue();
		assertThat(result.getName()).isEqualTo("firulais");
	}
}
