
# Copilot Instructions for AI Coding Agents

## Big Picture Architecture

This repository is a multi-service Java Spring Boot system, with each service representing a distinct business domain:
- `api-compra-pacote-viagem`: Main orchestrator for travel package purchases.
- `api-reserva-carro`, `api-reserva-hotel`, `api-reserva-voo`: Independent services for car, hotel, and flight reservations.

Each service is fully autonomous, with its own source, resources, tests, and build files. Integration between services is via HTTP calls, simulating a microservices environment. The root `docker-compose.yaml` coordinates all services for local integration testing.

## Developer Workflows

- **Build:** Always use the Maven Wrapper (`./mvnw clean package`) in each service directory for builds.
- **Test:** Run tests with `./mvnw test` in the respective service folder.
- **Run Locally:** Start a service with `./mvnw spring-boot:run`.
- **Integration Testing:** Use `docker-compose up` from the root to launch all services together.

## Project-Specific Conventions

- **Package Structure:** All code uses the `com.matera` base namespace, with domain-specific subpackages.
- **Configuration:** Each service has its own `application.properties` in `src/main/resources`.
- **Dependencies:** Each service manages its own dependencies in its `pom.xml`.
- **Testing:** Unit and integration tests are in `src/test/java/com/matera/`.
- **Service Boundaries:** No shared code between services; all cross-service communication is via HTTP.

## Key Files & Patterns

- `api-compra-pacote-viagem/pom.xml`: Orchestrator dependencies and plugins.
- `api-compra-pacote-viagem/src/main/resources/application.properties`: Main service configuration.
- `docker-compose.yaml`: Multi-service orchestration for integration tests.

## Integration Points

- Services communicate only via HTTP endpoints; no direct database or shared library access.
- To modify or add integration logic, update the orchestrator (`api-compra-pacote-viagem`) and validate with `docker-compose`.

## Agent Guidance

- Use Maven Wrapper for all builds and tests.
- Validate integration changes using `docker-compose`.
- Maintain strict domain separation—never introduce cross-service dependencies.
- Document any non-standard patterns or new conventions in this file for future contributors.

---

Please review and suggest improvements or add project-specific details as needed.
