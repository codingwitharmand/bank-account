# Bank Account

A Spring Boot REST API for managing bank accounts, backed by MongoDB.

## Tech stack

- Java 21
- Spring Boot 4.1 (Web MVC, Validation, Actuator, Data MongoDB)
- MongoDB 7
- MapStruct + Lombok
- springdoc-openapi (Swagger UI / Scalar)

## Prerequisites

- JDK 21
- Docker (for MongoDB, or to run the whole stack)

## Configuration

Copy `.env.example` to `.env` and adjust if needed:

```bash
cp .env.example .env
```

`SPRING_DATA_MONGODB_URI` must be exported before running the app, and its host depends on the active Spring profile:

| Profile  | Mongo host                          |
|----------|--------------------------------------|
| `local`  | `localhost` (Mongo exposed by Docker Compose) |
| `docker` | `mongodb` (Compose service name)     |
| `prod`   | set via environment                  |

## Running

### Option A — app on the host, MongoDB in Docker

```bash
docker compose up -d mongodb
export SPRING_DATA_MONGODB_URI=mongodb://root:example@localhost:27017/bank-account?authSource=admin
./mvnw spring-boot:run -Dspring-boot.run.profiles=local
```

### Option B — everything in Docker

```bash
docker compose up -d --build
```

This starts the app on `http://localhost:8080`, MongoDB on `27017`, and [mongo-express](http://localhost:8081) for browsing the database.

## API

Base path: `/api/v1/accounts`

| Method | Path   | Description                                  |
|--------|--------|-----------------------------------------------|
| POST   | `/`    | Create a bank account                          |
| GET    | `/{id}`| Get an account by id                           |
| GET    | `/`    | List accounts (paginated, filter by `status`/`accountType`) |
| PUT    | `/{id}`| Fully update an account                        |
| PATCH  | `/{id}`| Update an account's status                     |
| DELETE | `/{id}`| Soft delete (marks the account `CLOSED`)       |

Account types: `CHECKING`, `SAVINGS`
Account statuses: `ACTIVE`, `SUSPENDED`, `CLOSED`
Currencies: `EUR`, `USD`, `GBP`

Sample requests are in [`src/test/resources/account/bank-account.http`](src/test/resources/account/bank-account.http).

### Docs

With the app running:

- Swagger UI: http://localhost:8080/swagger-ui.html
- Scalar UI: http://localhost:8080/scalar
- Health: http://localhost:8080/actuator/health

## Testing

```bash
./mvnw test
```

## Project structure

```
src/main/java/com/cwa/bankaccount/
├── account/
│   ├── api/              REST controller and request/response DTOs
│   ├── application/      Service layer and MapStruct mapper
│   ├── domain/            Entity, enums, and domain exceptions
│   └── infrastructure/    Mongo repository, indexes, seeder
└── shared/error/          Global exception handling
```
