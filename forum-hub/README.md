# Fórum Hub - Sprint 01 (mínimo viável)
Implementação **mínima** da API: CRUD de tópicos com autenticação JWT. Endpoints e regras essenciais como na transcrição.

## Stack
Java 17 + Spring Boot 3.3 · Spring Web · Spring Data JPA · Validation · Spring Security (JWT) · H2 (memória)

## Rodando
```bash
./mvnw spring-boot:run   # Linux/Mac (ou: mvn spring-boot:run)
mvnw.cmd spring-boot:run # Windows (ou: mvn spring-boot:run)
```
Sobe em `http://localhost:8080`.

## Fluxo (Insomnia):
1) `POST /auth/register` → `{ "username": "ana", "password": "senha123" }`
2) `POST /auth/login` → `{ "username": "ana", "password": "senha123" }` → **token Bearer**
3) `GET /topicos` (público)
4) `GET /topicos/{id}` (público)
5) `POST /topicos` (autenticado) → `{ "titulo": "...", "mensagem": "...", "curso": "Java" }`
6) `PUT /topicos/{id}` (apenas autor) → `{ "titulo": "...", "mensagem": "..." }`
7) `DELETE /topicos/{id}` (apenas autor)

Campos obrigatórios: `titulo`, `mensagem`, `curso`. Data de criação é automática no backend.
