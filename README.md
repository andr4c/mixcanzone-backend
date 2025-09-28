# Mixcanzone Backend

NB! Still in development.

## Tech Stack

- Java 17
- Spring Boot (Web, Security, Data JPA)
- PostgreSQL
- Lombok
- Liquibase (db.changelog)
- JWT (stateless auth)
- Docker & Docker Compose

## Project Structure

- src/main/java/com.demo.mixcanzonebackend
  - controller: REST endpoints (Auth, Quiz, Song, User, Dog API)
  - service: business logic (JWT, Quiz, Song, User, Dog API)
  - repository: Spring Data JPA repositories
  - entity: JPA entities
  - dto: request/response DTOs
  - config/filter/security: security setup (JWT filter, user details)
- src/main/resources
  - application.properties
  - db.changelog (Liquibase)

## Prerequisites

- Java 17
- Gradle (wrapper included)
- Docker (optional, for containerized run)
- PostgreSQL (if not using Docker)

## Quick Start

- API base URL: http://localhost:${SERVER_PORT:-8080}/api
- PostgreSQL: localhost:5432 (persisted volume)

### Style & Conventions

- Jakarta imports
- Lombok for boilerplate (enable annotation processing in IDE)
- DTOs at API boundaries

### Health & Observability

- If Actuator is enabled:
  - Health: `/actuator/health`
  - Info: `/actuator/info`
- Logging:
  - Configure levels via `logging.level.*` properties.
  - Default logs to console; add appenders as needed.

### Run with Docker (recommended)

- `POST ("/api/songs")`: You can add a song
- `GET ("/api/songs")`: You can get all songs from our database
- `POST ("/api/register")`: Will put users information in our database
- `POST ("/api/login")`: Authentication - will check if user is in our database or not
- `GET ("/profile/{username}")`: You can get users profile in front end
- `POST ("/generate-playlist")`: Generates playlist

## API Overview

Base path: `/api`

- Auth
  - POST `/authenticate` → returns JWT token
- Quiz
  - GET `/admin/questions`
  - POST `/admin/question`
  - POST `/admin/answer`
  - POST `/admin/quiz`
  - POST `/admin/{quizId}/question/{questionId}`
  - POST `/admin/{questionId}/answer/{answerId}`
  - GET `/user/quiz/{id}`
  - POST `/user/quiz/{quizId}/submit`
- Songs, Users, Dog API: see respective controllers.

### Authentication

- Request:

- Endpoint: `POST /api/authenticate`
- Response:

### Production Notes

- Provide a production `.env` or override file with secure credentials.
- Consider `SPRING_PROFILES_ACTIVE=prod`.
- Externalize JWT secret and rotate periodically.

## Versioning & Releases

- Tag releases: `vMAJOR.MINOR.PATCH`
- Optionally publish Docker images tagged with the version.

## Contributing

- Branching: feature/_, fix/_, chore/\*
- PR checklist:
  - Build passes
  - Tests updated/added
  - Docs updated
- Commit convention: Conventional Commits recommended (`feat:`, `fix:`, etc.)

## Troubleshooting

- 401 Unauthorized
  - Authenticate first; include `Authorization: Bearer <token>`.
- DB connection errors
  - Verify datasource settings and DB availability.
- CORS issues
  - Configure allowed origins in security config if calling from a frontend.
- Liquibase failures
  - Ensure changelog paths are correct; check the DATABASECHANGELOG table.

## License & Credits

- License: MIT (see LICENSE)
- External APIs acknowledge usage (e.g., Dog API endpoints).

- Use:

If not using `.env`, set the same keys in `application.properties` or as environment variables.

## Database

- Default (docker-compose) DB:
  - Database: mixcanzone
  - User: mixcanzone
  - Password: mixcanzone
- Liquibase runs changelogs automatically on startup.
- Reset schema:
  - Option A: drop and recreate the database.
  - Option B: adjust Liquibase changelog or use a new database for development.

Seed data: if you use any seed changesets, they run via Liquibase at startup.

## Security

- Public endpoints: `/api/authenticate` (login)
- Protected endpoints: admin/user routes under `/api` (JWT required)
- Roles: `ROLE_ADMIN`, `ROLE_USER` (token embeds roles)
- Token expiry: controlled by `JWT_COOKIEEXPIRY` (milliseconds). No refresh endpoint by default.

## Configuration

Common properties:

- spring.datasource.url
- spring.datasource.username
- spring.datasource.password
- spring.jpa.hibernate.ddl-auto
- jwt.cookieExpiry
- server.port

Override via `application.properties` or environment variables.

## API Docs

- If Swagger/OpenAPI is enabled, expose UI at: `/swagger-ui.html` or `/swagger-ui/index.html`
- Otherwise, use:
  - `src/main/request.http` (IntelliJ/IDEA HTTP client)
  - Postman/cURL

## Development

### Run with Docker Compose (App + PostgreSQL + Persisted Volume)

Use Docker Compose to run the application and PostgreSQL with a persisted data volume.

1. Build images (optional): `docker compose build`
2. Start services: `docker compose up -d`
3. View logs: `docker compose logs -f`
4. Stop services: `docker compose down`

### Persisted Volumes

- The PostgreSQL data volume preserves the database between restarts.
- To reset the database:
  1. Stop services: `docker compose down`
  2. Remove the volume: `docker volume rm <postgres_volume_name>`
  3. Start fresh: `docker compose up -d`
