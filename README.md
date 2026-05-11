# Java Docker API

API REST desenvolvida para estudo de arquitetura backend moderna utilizando Java + Spring Boot.

## Tecnologias utilizadas

- Java 21
- Spring Boot
- Maven
- PostgreSQL
- Redis
- Docker
- Docker Compose
- JPA / Hibernate

---

# Arquitetura

```text
Controller
↓
Service
↓
Repository
↓
PostgreSQL
```

---

## Infraestrutura

A aplicação utiliza containers Docker para:

- PostgreSQL
- Redis
- pgAdmin

---

## Banco de dados

### PostgreSQL

- Host: localhost
- Porta: 5432
- Database: appdb

### Redis

- Host: localhost
- Porta: 6379

---

## Como executar o projeto

### Subir containers

```bash
docker compose up -d
```

---

### Executar aplicação

```bash
./mvnw spring-boot:run
```

---

## Endpoints

### Buscar usuários

```http
GET /users
```

---

### Criar usuário

```http
POST /users
```

Body:

```json
{
  "name": "Fernanda",
  "email": "fernanda@email.com"
}
```

---

## Objetivo do projeto

Projeto criado para aprendizado de:

- APIs REST
- Arquitetura Spring Boot
- Docker
- PostgreSQL
- Redis
- JPA/Hibernate
- DTO
- Service Layer
- Boas práticas backend

---

## Próximas implementações

- DTO
- Validation
- Exception Handler
- Swagger/OpenAPI
- Spring Security
- JWT
- Cache com Redis
- Testes automatizados
- Dockerização completa da API