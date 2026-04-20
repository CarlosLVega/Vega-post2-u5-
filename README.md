# Vega-post2-u5

Laboratorio de la Unidad 5: API REST con Spring Boot, DTOs, manejo global de errores y documentacion Swagger.

## Objetivo

Implementar una API REST para administrar un catalogo de libros aplicando una arquitectura por capas:

- `model`: entidad JPA `Libro`.
- `repository`: acceso a datos con `JpaRepository`.
- `service`: reglas de negocio, como evitar ISBN duplicados.
- `dto`: contrato publico de entrada y salida.
- `mapper`: conversion entre entidad y DTO.
- `controller`: endpoints REST versionados en `/api/v2/libros`.
- `exception`: manejo global de errores con `@RestControllerAdvice`.

## Tecnologias

- Java 17
- Spring Boot 3.2.5
- Spring Web
- Spring Data JPA
- Spring Validation
- H2 Database
- SpringDoc OpenAPI / Swagger UI
- Maven

## Ejecucion

Desde la raiz del proyecto:

```bash
mvn spring-boot:run
```

La aplicacion queda disponible en:

- API: `http://localhost:8080/api/v2/libros`
- Swagger UI: `http://localhost:8080/swagger-ui.html`
- OpenAPI JSON: `http://localhost:8080/api-docs`
- H2 Console: `http://localhost:8080/h2-console`

Datos para H2:

- JDBC URL: `jdbc:h2:mem:librosdb`
- User: `sa`
- Password: vacio

## Endpoints

| Metodo | Ruta | Descripcion |
| --- | --- | --- |
| GET | `/api/v2/libros` | Lista todos los libros |
| GET | `/api/v2/libros/{id}` | Obtiene un libro por ID |
| POST | `/api/v2/libros` | Crea un libro |
| DELETE | `/api/v2/libros/{id}` | Elimina un libro por ID |

## Ejemplos de prueba

Crear libro valido:

```bash
curl -X POST http://localhost:8080/api/v2/libros ^
  -H "Content-Type: application/json" ^
  -d "{\"titulo\":\"Refactoring\",\"autor\":\"Martin Fowler\",\"isbn\":\"978-0201485677\",\"anioPublicacion\":1999,\"categoria\":\"Software\"}"
```

Respuesta esperada: `201 Created`.

Buscar libro inexistente:

```bash
curl http://localhost:8080/api/v2/libros/999
```

Respuesta esperada:

```json
{
  "error": "Libro no encontrado: 999"
}
```

Crear libro con titulo vacio:

```bash
curl -X POST http://localhost:8080/api/v2/libros ^
  -H "Content-Type: application/json" ^
  -d "{\"titulo\":\"\",\"autor\":\"X\",\"isbn\":\"123\",\"anioPublicacion\":2020}"
```

Respuesta esperada: `400 Bad Request` con lista de errores de validacion.

## Verificacion

Ejecutar pruebas automatizadas:

```bash
mvn test
```

