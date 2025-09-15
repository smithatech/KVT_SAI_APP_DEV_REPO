# Exhibition Management System API (Spring Boot)

Implements the OpenAPI spec for managing exhibitions, modules, stalls, content, questionnaires, and user preferences.

## Quick start

Requirements: Java 17+, Maven 3.9+

```bash
mvn spring-boot:run
```

- Base URL (as per spec): `http://localhost:8080/kvcapp/v1/event`
- Swagger UI: `http://localhost:8080/kvcapp/v1/event/swagger-ui.html`
- H2 Console: `http://localhost:8080/kvcapp/v1/event/h2-console` (JDBC URL: `jdbc:h2:mem:ems`)

### Auth (mock)
- Register: `POST /auth/register`
- Login: `POST /auth/login`

Use the returned token (default `mock-jwt`) as a Bearer token in the `Authorization` header for all other endpoints.
Also set a user id via header `X-User-Id: user-1` for `/me/*` endpoints.

### Sample curl

```bash
# login
curl -s -X POST 'http://localhost:8080/kvcapp/v1/event/auth/login'   -H 'Content-Type: application/json' -d '{"email":"user@example.com","password":"password"}'

# list exhibitions (protected)
curl -s 'http://localhost:8080/kvcapp/v1/event/exhibitions'   -H 'Authorization: Bearer mock-jwt'
```

### Switch database
All DB config is in `src/main/resources/application.properties`. To point to Postgres or MySQL, comment H2 and set the JDBC URL, driver, username, and password, then add the driver to `pom.xml`.

### Notes
- Security is intentionally mocked with a simple filter to honor the OpenAPI `BearerAuth` without a real JWT server.
- Entities map closely to the OpenAPI schemas. For brevity, DTOs and entities are lightly separated.
- data.sql seeds sample data you can immediately query.

