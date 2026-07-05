# Exam — Ssr Backend Developer / Technical Interview

API REST en Spring Boot que orquesta la API externa de
[Petstore Swagger](https://petstore.swagger.io/#/) para consultar y crear mascotas.

> **Ramas**
> - `main`: implementación exactamente como se solicitó en el reto.
> - `feature/production-ready` (esta rama): la misma solución llevada a un
>   enfoque más productivo — Lombok, MapStruct, validación `@Valid`,
>   resiliencia con Resilience4j, documentación OpenAPI/Swagger y pruebas
>   unitarias con Mockito.

## Stack
- Java 17
- Spring Boot 3.2.7 (Spring Web, Validation, AOP)
- Gradle (Groovy DSL)
- Lombok · MapStruct · Resilience4j · springdoc-openapi

## Estructura del proyecto
El código se organiza por capas (actividad 3):

```
src/main/java/com/example/exam
├── controller/   # APIs REST + manejo de errores (PetController, ApiExceptionHandler)
├── service/      # Lógica de negocio (PetService)
├── client/       # Conexión a APIs de terceros (PetStoreClient)
├── mapper/       # Conversión de objetos con MapStruct (PetMapper)
├── model/        # Objetos de la API externa (PetStorePet)
├── dto/          # Objetos de entrada/salida de las APIs propias
└── config/       # Configuración de OpenAPI
```

## Endpoints

### GET /api/pet/{petId}
Consulta una mascota. Consume `GET /pet/{petId}` de Petstore.
- **Entrada:** `petId` (path parameter)
- **Salida:** `id`, `name`, `status`

```bash
curl http://localhost:8080/api/pet/10000023
```
```json
{ "id": 10000023, "name": "testingPet1", "status": "available" }
```

### POST /api/pet
Crea/almacena una mascota. Consume `POST /pet` de Petstore.
- **Entrada:** `id`, `status`, `name` (validados con `@Valid`)
- **Salida:** `transactionId` (UUIDv4), `dateCreated` (fecha del sistema), `status`, `name`

```bash
curl -X POST http://localhost:8080/api/pet \
  -H 'Content-Type: application/json' \
  -d '{"id":10000023,"status":"available","name":"testingPet1"}'
```
```json
{
  "transactionId": "60cc5c22-3250-4e07-a519-a6dab99c6713",
  "dateCreated": "2024-06-25T19:22:42.181753",
  "status": true,
  "name": "testingPet1"
}
```

La capa Service imprime en consola la información obtenida de Petstore antes de
regresarla como respuesta (actividades 6 y 10.a).

### Manejo de errores
| Situación | Código |
|---|---|
| Entrada inválida (`@Valid`) | `400 Bad Request` |
| Mascota inexistente (404 de Petstore) | `404 Not Found` |
| Petstore no disponible (circuito abierto / reintentos agotados) | `502 Bad Gateway` |

## Mejoras de esta rama
- **Lombok**: elimina el boilerplate de getters/setters/builders/constructores.
- **MapStruct**: mapeo entre el modelo externo y los DTOs en `PetMapper`, generado en compilación.
- **`@Valid`**: validación declarativa de la entrada del POST.
- **Resilience4j**: `@Retry` + `@CircuitBreaker` sobre las llamadas a Petstore, con
  fallback. Los errores 4xx (p. ej. 404) se ignoran para no reintentar ni abrir el
  circuito por peticiones de negocio válidas.
- **OpenAPI / Swagger UI**: documentación interactiva en `/swagger-ui.html`.
- **Pruebas unitarias** con JUnit 5 + Mockito (`PetServiceTest`) y de la capa web
  con MockMvc (`PetControllerTest`).

## Documentación de la API
Con la aplicación en ejecución:
- Swagger UI: <http://localhost:8080/swagger-ui.html>
- OpenAPI JSON: <http://localhost:8080/v3/api-docs>

## Cómo ejecutar

```bash
# Construir y ejecutar pruebas
./gradlew build

# Ejecutar (puerto 8080 por defecto)
./gradlew bootRun

# Ejecutar en otro puerto
./gradlew bootRun --args='--server.port=8899'
```

Requiere JDK 17. El proyecto usa el wrapper de Gradle 8.5, compatible con
Spring Boot 3.2.7.
