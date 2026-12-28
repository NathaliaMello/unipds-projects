# authapi

> **Class project.** This application was built during a UNIPDS class to demonstrate possible uses of Spring Security. It is a learning exercise and is not intended for production use.

>**Ref:** Module 2 - Backend development with Quarkus and Spring **Classes** 7, 8 and 9

## Overview

A REST API for adding users and login, with one open endpoint and a restricted one.

## Tech Stack

- Java 25
- Spring Boot 4.2.1 (Web MVC, Data JPA, DevTools, Spring Security)
- MySQL 8.4
- Maven Wrapper (Maven 3.10.2)
- Docker Compose

## Prerequisites

- JDK 25 (with `JAVA_HOME` set)
- Docker
- Ports 3306 and 8080 available

## Running the Application

1. Start the database:

   ```bash
   docker compose up -d
   ```

   This starts only MySQL (database `authapi`, credentials `root`/`root`, for development only). The application does not start it automatically. On the first run, wait until MySQL is ready.

2. On the first run the tables will be created, since the project has a ddl-auto setting.

   Bash:

   ```bash
   ./mvnw spring-boot:run -Dspring-boot.run.arguments=--spring.jpa.hibernate.ddl-auto=update
   ```

   PowerShell:

   ```powershell
   .\mvnw.cmd spring-boot:run "-Dspring-boot.run.arguments=--spring.jpa.hibernate.ddl-auto=update"
   ```

3. On subsequent runs:

   ```bash
   ./mvnw spring-boot:run
   ```

To stop the database, run `docker compose down` (data is kept) or `docker compose down -v` (data is deleted).

## Tests

MySQL must be running.

```bash
./mvnw test
```

## Endpoints

Base URL: `http://localhost:8080`

| Method | Route | Description | Status |
|--------|-------|-------------|--------|
| POST | `/users` | Create a user with a encripted password | 201 |
| POST | `/login` | Authorize the user | 200 |
| GET | `/users/{username}` | Get a user by username | 200 |
| GET | `/open` | Public endpoint for testing authorization | 200 |
| GET | `/restricted` | Restricted endpoint for testing authorization | 200 |


## Examples

Run them in this order: conference, session, user, subscription. The commands use Bash syntax and assume the generated IDs are `1`.

```bash
curl -X POST http://localhost:8080/users \
  -H "Content-Type: application/json" \
  -d '{"username": "MyUser","password": "1234"}'

curl -X POST http://localhost:8080/login \
  -H "Content-Type: application/json" \
  -d '{"username": "MyUser","password": "1234"}'

curl -X POST http://localhost:8080/restricted \
  -H "Authorization: Bearer <TokenReturnedFromLogin>" \
  -H "Content-Type: application/json" 

```

## Data Model

| Table | Description |
|-------|-------------|
| `tbl_user` | User |

## Project Structure

Main packages: `controller`, `service` (and `service.impl`), `repository`, `model`, `dto`, and `exception`.
