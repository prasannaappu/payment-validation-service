<<<<<<< HEAD

# Payment Validation Service (PVS)

## Overview
A Spring Boot microservice that validates payment requests before payment processing.

## Technology Stack
- Java 21
- Spring Boot
- Maven
- PostgreSQL
- Spring Data JPA
- JUnit 5 and Mockito
- Swagger / OpenAPI
- Docker

## Features
- Customer ID validation
- Payment amount validation
- Currency validation
- Payment method validation
- Idempotency key validation
- Payment validation history
- Global exception handling
- REST API documentation
- Unit and controller tests

## API Endpoint

**POST** `/api/v1/validations`

Example request:

```json
{
  "customerId": "CUST1001",
  "amount": 1000.00,
  "currency": "INR",
  "paymentMethod": "UPI",
  "idempotencyKey": "PAY-1001"
}
```

## Run Locally

Start PostgreSQL:

```bash
docker compose up -d
```

Run the application:

```bash
mvn spring-boot:run
```

## Swagger Documentation

http://localhost:8080/swagger-ui/index.html

## Run Tests

```bash
mvn clean test
```
=======
# payment-validation-service
>>>>>>> 953587991de6c04260ed143ecb75c7a69e184a69




## Run with Docker Compose

### Prerequisites
- Docker Desktop
- Git

### Start the services

```bash
docker compose up -d --build
```

### Check running containers

```bash
docker compose ps
```

### Stop the services

```bash
docker compose down
```

### Swagger API Documentation

http://localhost:8081/swagger-ui/index.html

### API Endpoint

POST /api/v1/validations

Example request:

```json
{
  "customerId": "CUST1001",
  "amount": 1500.00,
  "currency": "INR",
  "paymentMethod": "UPI",
  "idempotencyKey": "PAY-1001"
}
```
