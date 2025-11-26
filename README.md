# Hello World Spring Boot API - Clean Architecture

Una aplicación Hello World desarrollada con Spring Boot implementando Clean Architecture con una cobertura completa de tests.

## Arquitectura

El proyecto sigue los principios de **Clean Architecture** con la siguiente estructura de capas:

```
Domain Layer (Dominio)
  ├── Entities: Greeting, HealthStatus
  └── Ports: Interfaces que definen los contratos

Application Layer (Aplicación)
  ├── Use Cases: GetGreetingUseCase, GetHealthUseCase
  └── DTOs: Objetos de transferencia de datos

Infrastructure Layer (Infraestructura)
  ├── Adapters: Implementaciones de los puertos
  ├── Controllers: Endpoints REST
  └── Config: Configuración de Spring
```

## Endpoints

### GET /
Retorna un saludo en español.

**Respuesta:**
```json
{
  "message": "¡Hola Mundo!",
  "timestamp": 1700000000000
}
```

### GET /health
Endpoint de health check para verificar que la aplicación está en funcionamiento.

**Respuesta:**
```json
{
  "status": "healthy",
  "timestamp": 1700000000000
}
```

## Tests

El proyecto implementa una estrategia completa de testing con la siguiente distribución:

- **Unit Tests (80%)**: Tests de unidades individuales
  - `GetGreetingUseCaseTest`
  - `GetHealthUseCaseTest`
  - `GreetingAdapterTest`
  - `HealthAdapterTest`
  - `GreetingEntityTest`
  - `HealthStatusEntityTest`

- **Integration Tests (15%)**: Tests de integración de componentes
  - `GreetingControllerIntegrationTest`
  - `HealthControllerIntegrationTest`

- **End-to-End Tests (5%)**: Tests del flujo completo
  - `HelloWorldEndToEndTest`

Ejecutar todos los tests:
```bash
mvn test
```

Ejecutar tests específicos:
```bash
# Solo unit tests
mvn test -Dtest=**/unit/**

# Solo integration tests
mvn test -Dtest=**/integration/**

# Solo E2E tests
mvn test -Dtest=**/e2e/**
```

Ver cobertura de código:
```bash
mvn test jacoco:report
```

## Requisitos

- Java 17 o superior
- Maven 3.8.0 o superior
- Docker (opcional, para containerizar)

## Instalación y ejecución local

### 1. Compilar el proyecto

```bash
mvn clean package
```

### 2. Ejecutar la aplicación

```bash
java -jar target/hello-world-api-1.0.0.jar
```

La aplicación estará disponible en `http://localhost:8080`

### 3. Pruebas de los endpoints

```bash
# Greeting endpoint
curl http://localhost:8080/

# Health check
curl http://localhost:8080/health
```

## Uso con Docker

### 1. Construir la imagen

```bash
docker build -t hello-world-api .
```

### 2. Ejecutar el contenedor

```bash
docker run -p 8080:8080 hello-world-api
```

La aplicación estará disponible en `http://localhost:8080`

### 3. Verificar que la aplicación está corriendo

```bash
curl http://localhost:8080/health
```

## Estructura del proyecto

```
.
├── pom.xml                              # Configuración de Maven
├── Dockerfile                           # Configuración de Docker
├── README.md                            # Este archivo
├── src/
│   ├── main/
│   │   ├── java/com/helloworld/
│   │   │   ├── HelloWorldApplication.java    # Clase principal
│   │   │   ├── domain/
│   │   │   │   ├── entities/               # Entidades del dominio
│   │   │   │   │   ├── Greeting.java
│   │   │   │   │   └── HealthStatus.java
│   │   │   │   └── ports/                 # Puertos (interfaces)
│   │   │   │       ├── GreetingServicePort.java
│   │   │   │       └── HealthServicePort.java
│   │   │   ├── application/
│   │   │   │   ├── usecases/              # Casos de uso
│   │   │   │   │   ├── GetGreetingUseCase.java
│   │   │   │   │   └── GetHealthUseCase.java
│   │   │   │   └── dto/                   # Data Transfer Objects
│   │   │   │       ├── GreetingDTO.java
│   │   │   │       └── HealthStatusDTO.java
│   │   │   └── infrastructure/
│   │   │       ├── adapters/              # Implementaciones de puertos
│   │   │       │   ├── GreetingAdapter.java
│   │   │       │   └── HealthAdapter.java
│   │   │       ├── controllers/           # Controllers REST
│   │   │       │   ├── GreetingController.java
│   │   │       │   └── HealthController.java
│   │   │       └── config/               # Configuración
│   │   └── resources/
│   │       └── application.properties     # Propiedades de la aplicación
│   └── test/
│       └── java/com/helloworld/
│           ├── unit/                    # Tests unitarios
│           ├── integration/             # Tests de integración
│           └── e2e/                     # Tests end-to-end
```

## Dependencias principales

- **Spring Boot 3.2.0**: Framework para aplicaciones Java
- **JUnit 5**: Framework de testing
- **Mockito**: Mock framework para testing
- **AssertJ**: Fluent assertions
- **Lombok**: Reduce boilerplate code
- **JaCoCo**: Code coverage

## Build y Deploy

### Compilar sin ejecutar tests
```bash
mvn clean package -DskipTests
```

### Ejecutar solo los tests
```bash
mvn test
```

### Generar reporte de cobertura
```bash
mvn test jacoco:report
```

El reporte estará disponible en `target/site/jacoco/index.html`

## Publicar imagen en Docker Hub

### 1. Compilar el proyecto
```bash
mvn clean package
```

### 2. Construir la imagen con tu usuario de Docker Hub

Reemplaza `tu_usuario` con tu nombre de usuario en Docker Hub:

```bash
docker build -t tu_usuario/hello-world-api:1.0.0 .
docker build -t tu_usuario/hello-world-api:latest .
```

### 3. Loguéate en Docker Hub

```bash
docker login
```

Ingresa tu usuario y contraseña de Docker Hub.

### 4. Subir la imagen a Docker Hub

```bash
docker push tu_usuario/hello-world-api:1.0.0
docker push tu_usuario/hello-world-api:latest
```

### 5. Verificar en Docker Hub

La imagen estará disponible en: `https://hub.docker.com/r/tu_usuario/hello-world-api`

### 6. Descargar y ejecutar desde Docker Hub

Una vez publicada, cualquiera puede descargarla y ejecutarla:

```bash
docker pull tu_usuario/hello-world-api:latest
docker run -p 8080:8080 tu_usuario/hello-world-api:latest
```

### Ejemplo con usuario real

Si tu usuario de Docker Hub es `mariomiguelsb`:

```bash
# Construir
docker build -t mariomiguelsb/hello-world-api:1.0.0 .
docker build -t mariomiguelsb/hello-world-api:latest .

# Subir
docker push mariomiguelsb/hello-world-api:1.0.0
docker push mariomiguelsb/hello-world-api:latest

# Ejecutar desde Docker Hub
docker run -p 8080:8080 mariomiguelsb/hello-world-api:latest
```

## Licencia

MIT
