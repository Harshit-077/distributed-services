# Distributed Services

A small polyglot backend experiment exploring communication between services written in different programming languages.

The current setup contains a **Spring Boot service written in Java** and a **FastAPI service written in Python**. The Spring Boot service acts as the entry point and communicates with the FastAPI service over HTTP.

## Architecture

```text
                    HTTP
┌──────────┐     ┌──────────────┐     ┌──────────────┐
│  Client  │────▶│ Spring Boot  │────▶│   FastAPI    │
│          │     │   :8080      │     │    :8000     │
└──────────┘     └──────────────┘     └──────────────┘
                       Java                Python
```

A request to the Spring Boot service is forwarded to the FastAPI service, and the response from FastAPI is returned to the client.

## Project Structure

```text
distributed-services/
│
├── backend-test/
│   ├── src/
│   │   └── main/
│   │       └── java/
│   │           └── com/example/backendtest/
│   │               ├── BackendTestApplication.java
│   │               ├── HelloController.java
│   │               └── RestClientConfig.java
│   ├── pom.xml
│   └── mvnw
│
├── fastproj/
│   ├── main.py
│   ├── pyproject.toml
│   └── uv.lock
│
└── README.md
```

## Technologies

### Spring Boot Service

* Java 21
* Spring Boot
* Spring Web
* Embedded Tomcat
* Maven

### FastAPI Service

* Python
* FastAPI
* Uvicorn
* `uv`

## Running Locally

### 1. Start FastAPI

Navigate to the Python service:

```bash
cd fastproj
```

Start the development server:

```bash
uv run fastapi dev main.py
```

FastAPI will be available at:

```text
http://127.0.0.1:8000
```

You can test it directly:

```bash
curl http://127.0.0.1:8000/
```

### 2. Start Spring Boot

Open another terminal:

```bash
cd backend-test
```

Start the application:

```bash
./mvnw spring-boot:run
```

Spring Boot will run on:

```text
http://127.0.0.1:8080
```

### 3. Test Service-to-Service Communication

Open:

```text
http://127.0.0.1:8080/
```

The request follows this path:

```text
Client
  │
  │ GET /
  ▼
Spring Boot :8080
  │
  │ HTTP GET /
  ▼
FastAPI :8000
  │
  │ "Hello from FastAPI!"
  ▼
Spring Boot
  │
  ▼
Client
```

## Why This Project?

This project is a starting point for learning how independently running services communicate across process and language boundaries.

The long-term goal is to experiment with concepts such as:

* REST communication
* Service-to-service communication
* RPC
* gRPC
* Serialization and deserialization
* Streaming
* Microservice architecture
* Polyglot services
* Service discovery
* Load balancing
* Observability
* Distributed systems

## Roadmap

* [x] Spring Boot Hello World service
* [x] FastAPI Hello World service
* [x] Spring Boot → FastAPI HTTP communication
* [ ] Introduce PostgreSQL
* [ ] Add persistence with JPA/Hibernate
* [ ] Add a Go service
* [ ] Introduce gRPC
* [ ] Experiment with Protocol Buffers
* [ ] Implement streaming
* [ ] Add service discovery
* [ ] Add caching
* [ ] Containerize services with Docker
* [ ] Add observability
* [ ] Deploy the system

## Status

🚧 **Early-stage learning project**

This repository is intentionally being built incrementally to understand the underlying concepts rather than hiding them behind frameworks and abstractions.
