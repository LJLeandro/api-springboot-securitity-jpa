# api-base

A Spring Boot 3 REST API with an H2 database, Flyway migrations and JWT-based authentication, meant to be used as a starting point for new projects.

## Tech stack

- Java 21
- Spring Boot 3.5 (Web, Data JPA, Validation, Security)
- H2 database (in-memory by default)
- Flyway for schema migrations
- JWT authentication with [java-jwt](https://github.com/auth0/java-jwt)
- Maven

## Getting started

### Prerequisites

- JDK 21
- Maven 3.9+ (check with `mvn -v`)

### Run the application

```bash
mvn spring-boot:run
```

The API starts on `http://localhost:8080`.

### Run the tests

```bash
mvn test
```

## Configuration

Main settings live in `src/main/resources/application.properties`.

| Property | Description | Default |
|---|---|---|
| `server.port` | HTTP port | `8080` |
| `spring.datasource.url` | JDBC URL | `jdbc:h2:mem:apidb` |
| `spring.jpa.hibernate.ddl-auto` | Schema handling (`validate` when using Flyway) | `validate` |
| `api.security.token.secret` | Secret used to sign JWTs | `${JWT_SECRET:change-me-in-dev}` |

> **Never commit a real secret.** In any shared or production environment, set the `JWT_SECRET` environment variable to a long, random value (32+ characters).

## Database

The default database is H2 **in memory**: data is lost every time the application stops, and Flyway recreates the schema from scratch on each startup.

To keep data between restarts, switch to a file-based database:

```properties
spring.datasource.url=jdbc:h2:file:./data/apidb;AUTO_SERVER=TRUE
```

### H2 console

Available at http://localhost:8080/h2-console while the application is running.

| Field | Value |
|---|---|
| Saved Settings | Generic H2 (Embedded) |
| Driver Class | `org.h2.Driver` |
| JDBC URL | `jdbc:h2:mem:apidb` (must match `spring.datasource.url`) |
| User Name | `sa` |
| Password | *(empty)* |

The console is intended for development only. Disable it in production with `spring.h2.console.enabled=false`.

### Migrations

Flyway applies the SQL files in `src/main/resources/db/migration` in version order.

- Name files `V<number>__<description>.sql` (two underscores), e.g. `V2__create_users_table.sql`.
- Never edit a migration that has already been applied; create a new one instead.

## Authentication

The API is stateless and secured with JWT bearer tokens.

### Log in

```bash
curl -X POST http://localhost:8080/auth/login \
  -H "Content-Type: application/json" \
  -d '{"login":"admin","password":"admin123"}'
```

The response contains a token. Send it on protected requests:

```bash
curl http://localhost:8080/api/items \
  -H "Authorization: Bearer <token>"
```

### Default user (development only)

An `admin` user is created at startup for local development. Change or remove it before deploying anywhere real.

### Roles

| Role | Access |
|---|---|
| `USER` | Authenticated read access |
| `ADMIN` | Everything `USER` can do, plus creating items |

## API endpoints

| Method | Path | Auth | Description |
|---|---|---|---|
| POST | `/auth/login` | Public | Authenticate and receive a token |
| GET | `/api/items` | Authenticated | List all items |
| GET | `/api/items/{id}` | Authenticated | Get an item by id |
| POST | `/api/items` | `ADMIN` | Create an item |
| PUT | `/api/items/{id}` | Authenticated | Update an item |
| DELETE | `/api/items/{id}` | Authenticated | Delete an item |

## Project structure

```
src/main/java/com/example/apibase
├── ApiBaseApplication.java
├── item/                  # Example entity, repository and controller
└── infra/security/        # Security configuration, JWT filter and token service
src/main/resources
├── application.properties
└── db/migration/          # Flyway migrations
```

## Adding your own resources

1. Create a migration with the new table (`V<next>__create_<name>_table.sql`).
2. Copy the `item` package (entity, repository, controller) and adjust the fields.
3. Add access rules for the new routes in the security configuration.

## Commit convention

This project follows [Conventional Commits](https://www.conventionalcommits.org/): `feat:`, `fix:`, `docs:`, `refactor:`, `test:`, `chore:`.

## License

Add a license of your choice.