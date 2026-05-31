# Coupon API

A Spring Boot application for managing coupons

## Run locally with Maven

```bash
./mvnw spring-boot:run
```

## Run tests with Maven

```bash
./mvnw test
```

## Build the application jar

```bash
./mvnw package
```

The executable jar is generated in `target/couponapi-0.0.1-SNAPSHOT.jar`.

## Docker

### Build the Docker image

```bash
docker build -t couponapi .
```

### Run the Docker image

```bash
docker run --rm -p 8080:8080 couponapi
```

## Docker Compose

Use Docker Compose to build and start the service:

```bash
docker compose up --build
```

## OpenAPI

The OpenAPI spec is available in this repository at:

- `openapi.yaml`

Use it for API documentation, client generation, or import into tools like Swagger UI and Postman.
