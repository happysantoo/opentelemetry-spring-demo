# OpenTelemetry Spring Boot Demo

A Spring Boot 3.5.0 application with Java 23 and Gradle build system.

## Project Details

- **Spring Boot Version**: 3.5.0
- **Java Version**: 23 (compatible with Java 21+)
- **Build Tool**: Gradle
- **Dependencies**: Spring Web, Spring Actuator

## Prerequisites

- Java 21 or higher (Java 23 recommended)
- No need to install Gradle (using Gradle Wrapper)

## Getting Started

### Build the Project

```bash
./gradlew build
```

### Run the Application

```bash
./gradlew bootRun
```

The application will start on port 8080.

### Test Endpoints

Once the application is running, you can test the following endpoints:

- **Hello Endpoint**: `GET http://localhost:8080/api/hello`
- **Health Check**: `GET http://localhost:8080/api/health`
- **Spring Actuator Health**: `GET http://localhost:8080/actuator/health`
- **Spring Actuator Metrics**: `GET http://localhost:8080/actuator/metrics`

## Project Structure

```
src/
├── main/
│   ├── java/
│   │   └── com/example/opentelemetryspringdemo/
│   │       ├── OpentelemetrySpringDemoApplication.java
│   │       └── controller/
│   │           └── HelloController.java
│   └── resources/
│       └── application.properties
└── test/
    └── java/
        └── com/example/opentelemetryspringdemo/
            └── OpentelemetrySpringDemoApplicationTests.java
```

## Development

### Running Tests

```bash
./gradlew test
```

### Building JAR

```bash
./gradlew bootJar
```

The built JAR will be available in `build/libs/opentelemetry-spring-demo-0.0.1-SNAPSHOT.jar`

## Next Steps

This project is ready for OpenTelemetry integration. You can add:

- OpenTelemetry Java Agent
- Custom tracing and metrics
- Distributed tracing setup
- Integration with observability platforms

## Useful Commands

- `./gradlew --version` - Check Gradle version
- `./gradlew dependencies` - Show project dependencies
- `./gradlew clean` - Clean build artifacts
- `./gradlew bootRun --debug-jvm` - Run with remote debugging
