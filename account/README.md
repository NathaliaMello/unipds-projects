# Account

> Class project. This application was built during a UNIPDS class to demonstrate possible uses of transactional - commit or rollback of multiple database operations - using Spring Data's JpaRepository. It is a learning exercise and is not intended for production use.

> Ref: Module 2 - Backend development with Quarkus and Spring Classes 6

## Overview

A REST API for managing money transfers between accounts.

## Tech Stack

- Java 25
- Spring Boot 4.2.1 (Web MVC, Data JPA, DevTools)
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

   This starts only MySQL (database `account`, credentials `root`/`root`, for development only). The application does not start it automatically. On the first run, wait until MySQL is ready.

2. On the first run, the tables will be created, since the project has a `ddl-auto` setting.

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
| POST | `/transfer` | Transfer money from the debit account to the credit account | 201 |


## Examples

First, create two accounts on the database and set some amount to then. 
After, create a transfer between them.

```bash
curl -X POST http://localhost:8080/transfer \
  -H "Content-Type: application/json" \
  -d '{"debitAccountNumber": 1,"creditAccountNumber": 2,"amount": 200}'
```

## Data Model

| Table | Description |
|-------|-------------|
| `tbl_account` | Bank accounts |
| `tbl_transaction` | The exchange between two accounts |

A transfer has to reference two accounts, and the amount must be positive. If the debit account has insufficient funds, the transfer fails and returns 400.

## Project Structure

Main packages: `controller`, `service` (and `service.impl`), `repository`, `model`, `dto`, and `exception`.

