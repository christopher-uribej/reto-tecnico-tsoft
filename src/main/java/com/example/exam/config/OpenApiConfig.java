package com.example.exam.config;

import io.swagger.v3.oas.models.OpenAPI;
import io.swagger.v3.oas.models.info.Info;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Metadatos de la documentación OpenAPI (visible en /swagger-ui.html).
 */
@Configuration
public class OpenApiConfig {

	@Bean
	public OpenAPI examOpenAPI() {
		return new OpenAPI()
				.info(new Info()
						.title("Pet API")
						.description("API REST que consume Petstore Swagger — Reto técnico Ssr Backend Developer")
						.version("v1"));
	}
}
