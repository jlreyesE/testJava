# Generations & Decisions (resumen)

- La IA sugirió campos básicos: instructionId, debtorAccount, creditorAccount, amount, currency.
- Se generó un borrador OpenAPI (ver openapi/payment-initiation.yaml).
- Se generó un esqueleto de capas. Decisiones manuales:
  - Se eligió WebFlux para mostrar opción reactiva (nice-to-have).
  - Se simuló la interfaz generada por openapi-generator en paquete `generated`.
  - Persistencia en memoria para facilitar ejecución y tests locales.
- Correcciones manuales:
  - Ajuste de tipos numéricos y validaciones `@NotBlank/@NotNull`.
  - Simplificación del flujo de estado: PROCESSING -> COMPLETED en repo in-memory.
