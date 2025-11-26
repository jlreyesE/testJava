# AI Prompts used (examples)

1) Resumir WSDL y proponer mapping a BIAN PaymentOrder
Prompt: |
  Resume este WSDL (se pega WSDL) y mapea los elementos al dominio BIAN PaymentOrder.
  Responde con: campos sugeridos, estados, BQ asociados y posibles validaciones.

2) Generar borrador OpenAPI
Prompt: |
  Con base en el mapping anterior, genera un borrador OpenAPI 3.0 para PaymentOrder con endpoints:
  POST /payment-initiation/payment-orders
  GET /payment-initiation/payment-orders/{id}
  GET /payment-initiation/payment-orders/{id}/status

3) Generar esqueleto de capas hexagonal (servicio, puertos, adaptadores)
Prompt: |
  Genera estructura de paquetes y nombres de clases para una arquitectura hexagonal en Java Spring Boot.
