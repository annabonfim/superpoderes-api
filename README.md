# Superpowers (backend)

API REST de superpoderes feita com Spring Boot. O frontend consome os dados via Spring Data REST.

## Stack

- Java 17
- Spring Boot 4
- Spring Data JPA
- Spring Data REST
- Flyway (migrations)
- H2 (banco em memória, configurável)

## Como rodar

    ./gradlew bootRun

A API sobe em `http://localhost:8080`. Os superpoderes ficam em:

- `GET http://localhost:8080/superpoders` (formato Spring Data REST, com _embedded)

## Estrutura

- `model/Superpoder.java` — entidade JPA
- `repository/SuperpoderRepository.java` — repositório (exposto como REST)
- `CorsConfig.java` — CORS para o frontend
- `db/migration/` — scripts Flyway (tabela + dados iniciais)

## Frontend

O front Angular consome essa API. Repo do front: [superpoderes-front](https://github.com/annabonfim/superpoderes-front)
