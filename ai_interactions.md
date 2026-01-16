# AI Interactions Disclosure

## Uso de herramientas de IA

Durante el desarrollo de este proyecto se utilizó ChatGPT como herramienta de apoyo puntual.

La arquitectura, decisiones técnicas y la implementación general fueron definidas y controladas por mí como desarrollador principal. La herramienta de IA se usó principalmente como apoyo en aspectos específicos y de mayor complejidad técnica.

---

## Tipo de asistencia solicitada

El uso de IA se centró en:

- Consultas sobre buenas prácticas en Spring Boot 3 y Spring Security.
- Validación de enfoques correctos para autenticación JWT stateless.
- Revisión de patrones de diseño (filtros, separación de responsabilidades, manejo de excepciones).
- Aclaración de configuraciones específicas (H2, SecurityFilterChain, OpenAPI).
- Ayuda puntual para estructurar documentación (README, ejemplos de requests).

---

## Decisiones tomadas por el desarrollador

Las siguientes decisiones fueron tomadas y ejecutadas directamente por mí:

- Definición de la arquitectura general del proyecto siguiendo la guía entregada.
- Separación de capas (controller, service, repository, security, config, exception).
- Implementación del control de acceso basado en `clearance` (COMMANDER / OPERATOR).
- Diseño de los endpoints `/api/auth` y `/api/sync`.
- Elección del enfoque stateless con JWT y claims personalizados.
- Manejo centralizado de errores mediante un `GlobalExceptionHandler`.
- Ajuste final de nombres, paquetes y estructura para cumplir estrictamente el documento de la prueba.
- Pruebas funcionales completas usando Postman.

---

## Código generado vs. código ajustado

La IA fue utilizada como apoyo para generar borradores o ejemplos de implementación, los cuales fueron posteriormente:

- Revisados
- Adaptados
- Integrados
- Refactorizados

para cumplir con los requisitos específicos del documento y mantener coherencia en el diseño final del sistema.

---

## Conclusión

La herramienta de IA fue utilizada como un asistente técnico y de consulta, no como un sustituto del diseño ni de la toma de decisiones.  
La responsabilidad completa del diseño, implementación y validación del proyecto recae en el desarrollador.