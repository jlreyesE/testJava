# Payment Initiation — Hexagonal Sample (Java 21, Spring Boot)

Proyecto de ejemplo para la **Prueba Técnica Java**: migración contract-first desde un servicio SOAP legacy a REST
alineado al Service Domain BIAN Payment Initiation (BQ: PaymentOrder).

## Qué incluye
- Proyecto Maven con Java 21 y Spring Boot (WebFlux).
- Arquitectura hexagonal (dominio, aplicación, puertos, adaptadores, config).
- OpenAPI contract-first scaffold (`openapi/payment-initiation.yaml`).
- Controladores que implementan la interfaz "generada" (simulada en `generated`).
- Pruebas unitarias y de integración (JUnit5, AssertJ, Mockito, WebTestClient).
- Calidad: JaCoCo, Checkstyle, SpotBugs (configurados en `pom.xml`).
- Dockerfile (multi-stage) y `docker-compose.yml`.
- Carpeta `ai/` con prompts y resumen de generaciones (evidencia de IA).
- In-memory repository para facilitar ejecución local sin DB.

## Ejecutar localmente
Requisitos: Java 21, Maven 3.8+

```bash
# compilar y ejecutar tests (incluye checkstyle & jacoco report)
mvn clean verify

# ejecutar la aplicación
mvn spring-boot:run

# o con java -jar
java -jar target/payment-initiation-0.0.1-SNAPSHOT.jar
```

La API estará disponible en `http://localhost:8080`.

## Docker
Construir imagen:
```bash
docker build -t payment-initiation:latest .
```

Levantar con docker-compose:
```bash
docker-compose up --build
```

## OpenAPI / Contract-first
El archivo `openapi/payment-initiation.yaml` contiene el contrato. En un flujo real con `openapi-generator`:
- Generar interfaces/DTOs con `openapi-generator` (contract-first).
- Ajustes manuales: mapping entre DTOs y modelo de dominio, validaciones y ajustar estados BIAN.

En este repositorio se incluyen versiones "simuladas" de las interfaces que normalmente genera `openapi-generator` en `src/main/java/generated`.

## IA (evidencias)
Ver carpeta `ai/`:
- `prompts.md`: prompts usados para resumir WSDL, proponer mapeos y generar artefactos.
- `generations/decisions.md`: resumen de respuestas y decisiones manuales.

## Qué falta para producción
- Persistencia R2DBC/Postgres (opcional).
- Testcontainers para pruebas E2E con DB real.
- Seguridad (OAuth2/OpenID Connect).
- Más validaciones, idempotencia y observabilidad avanzada.

