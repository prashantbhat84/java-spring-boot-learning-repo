# main

A Spring Boot REST API exposing order, payment, pricing, and product endpoints.

## Tech Stack

- Java 27
- Spring Boot 4.2.1 (Web MVC, DevTools)
- Maven (wrapper included)

## Getting Started

### Prerequisites

- JDK 27

### Run

```bash
./mvnw spring-boot:run
```

The application starts on `http://localhost:8080`.

### Build

```bash
./mvnw clean package
```

### Test

```bash
./mvnw test
```

## API Endpoints

| Method | Path              | Description          |
|--------|-------------------|----------------------|
| GET    | `/`               | Hello world message  |
| GET    | `/orders`         | List orders          |
| POST   | `/orders/{id}`    | Create/submit order  |
| GET    | `/payments`       | List payments        |
| GET    | `/payments/{id}`  | Get payment by id    |
| GET    | `/pricing`        | List pricing         |
| GET    | `/pricing/{id}`   | Get pricing by id    |
| GET    | `/products`       | List products        |

## Project Structure

```
src/main/java/
├── com/duesteer/main/
│   ├── MainApplication.java      # Entry point
│   ├── controller/               # Order, Payment, Pricing controllers
│   └── service/                  # Order, Payment services
└── com/prashant/
    ├── controller/               # Products controller
    └── service/                  # Pricing, Products services
```

Code lives in two base packages. Both are registered via `scanBasePackages` on `@SpringBootApplication` in `MainApplication`.

## Configuration

`src/main/resources/application.properties` currently sets only:

```properties
spring.application.name=main
```

## License

Copyright (c) 2026 Prashant Bhat. All rights reserved.

This software and its source code are proprietary. No permission is granted to use, copy, modify, merge, publish, distribute, sublicense, or sell any part of this project, in whole or in part, for any purpose, without prior written permission from the copyright holder.
