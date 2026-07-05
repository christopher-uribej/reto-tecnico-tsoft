# Exam — Ssr Backend Developer / Technical Interview

API REST en Spring Boot que orquesta la API externa de
[Petstore Swagger](https://petstore.swagger.io/#/) para consultar y crear mascotas.

Ver [TAREAS.md](TAREAS.md) para el detalle de las actividades del reto.

## Stack
- Java 17
- Spring Boot 3.2.7 (Spring Web)
- Gradle (Groovy DSL)

## Estructura del proyecto
El código se organiza por capas (actividad 3):

```
src/main/java/com/example/exam
├── controller/   # Clases que definen las APIs REST (PetController)
├── service/      # Lógica de negocio (PetService)
├── client/       # Conexión a APIs de terceros (PetStoreClient)
├── model/        # Almacenamiento de datos en objetos (PetStorePet)
└── dto/          # Objetos de entrada/salida de las APIs propias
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

- **Entrada:** `id`, `status`, `name`
- **Salida:** `transactionId` (UUIDv4), `dateCreated` (fecha del sistema), `status`, `name`

```bash
curl -X POST http://localhost:8080/api/pet \
  -H 'Content-Type: application/json' \
  -d '{"id":10000023,"status":"available","name":"testingPet1"}'
```
```json
{
  "transactionId": "ebbebaf1-99fc-45e8-a5a9-08b10cf1ba10",
  "dateCreated": "2026-07-04T08:07:45.034707565",
  "status": true,
  "name": "testingPet1"
}
```

La capa Service imprime en consola la información obtenida de Petstore antes de
regresarla como respuesta (actividades 6 y 10.a).

## Cómo ejecutar

```bash
# Construir
./gradlew build

# Ejecutar (puerto 8080 por defecto)
./gradlew bootRun

# Ejecutar en otro puerto
./gradlew bootRun --args='--server.port=8899'
```

## Nota sobre el entorno de build
El reto especifica **Java 17 + Spring Boot 3.2.7**, respetado en el código y en
`build.gradle` (toolchain Java 17). Como en esta máquina solo hay instalado un
JDK 25 —incompatible con el plugin de Spring Boot 3.2.7, que requiere Gradle 8—,
el wrapper usa Gradle 8.5 corriendo sobre un JDK 17, fijado en `gradle.properties`
vía `org.gradle.java.home`. Ajusta o elimina esa propiedad si tu entorno ya tiene
un JDK 17 en el PATH.
