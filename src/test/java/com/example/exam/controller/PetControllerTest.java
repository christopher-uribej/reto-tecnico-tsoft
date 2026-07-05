package com.example.exam.controller;

import com.example.exam.dto.AddPetResponse;
import com.example.exam.dto.PetResponse;
import com.example.exam.service.PetService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.web.client.HttpClientErrorException;

import java.time.LocalDateTime;
import java.util.UUID;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(PetController.class)
class PetControllerTest {

	@Autowired
	private MockMvc mockMvc;

	@MockBean
	private PetService petService;

	@Test
	void getPet_ok() throws Exception {
		when(petService.getPet(10000023L))
				.thenReturn(PetResponse.builder().id(10000023L).name("testingPet1").status("available").build());

		mockMvc.perform(get("/api/pet/10000023"))
				.andExpect(status().isOk())
				.andExpect(jsonPath("$.id").value(10000023L))
				.andExpect(jsonPath("$.name").value("testingPet1"))
				.andExpect(jsonPath("$.status").value("available"));
	}

	@Test
	void getPet_inexistente_devuelve404() throws Exception {
		when(petService.getPet(any()))
				.thenThrow(HttpClientErrorException.create(org.springframework.http.HttpStatus.NOT_FOUND,
						"Not Found", null, null, null));

		mockMvc.perform(get("/api/pet/999"))
				.andExpect(status().isNotFound())
				.andExpect(jsonPath("$.message").value("Pet not found"));
	}

	@Test
	void addPet_creado() throws Exception {
		when(petService.addPet(any()))
				.thenReturn(AddPetResponse.builder()
						.transactionId(UUID.randomUUID().toString())
						.dateCreated(LocalDateTime.now())
						.status(true)
						.name("testingPet1")
						.build());

		String body = "{\"id\":10000023,\"status\":\"available\",\"name\":\"testingPet1\"}";

		mockMvc.perform(post("/api/pet").contentType(MediaType.APPLICATION_JSON).content(body))
				.andExpect(status().isCreated())
				.andExpect(jsonPath("$.transactionId").isNotEmpty())
				.andExpect(jsonPath("$.status").value(true));
	}

	@Test
	void addPet_entradaInvalida_devuelve400() throws Exception {
		// name en blanco viola @NotBlank
		String body = "{\"id\":10000023,\"status\":\"available\",\"name\":\"\"}";

		mockMvc.perform(post("/api/pet").contentType(MediaType.APPLICATION_JSON).content(body))
				.andExpect(status().isBadRequest());
	}
}
