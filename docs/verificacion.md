# Verificación final del examen Spire

Fecha: 9 de diciembre de 2026, America/Lima.

**Resultado: 47 comprobaciones correctas.** La matriz se ejecutó contra la aplicación real y MySQL, no contra un repositorio simulado. Se verificaron cuerpos JSON, códigos HTTP y restricciones SQL. No se incluye una suite de tests automatizados en la entrega, conforme al alcance; los comandos auxiliares de comprobación quedaron en .local/, excluida de Git.

## Entorno

- Java 24.0.2, Spring Boot 3.5.8 y Maven 3.9.11.
- MySQL Community Server 8.4.13, esquema spire.
- Servidor local en http://localhost:8080.
- Compilación y generación de JavaDoc: BUILD SUCCESS.

## Casos y resultados

| N.º | Caso | Esperado | Observado | Resultado |
| ---: | --- | --- | --- | --- |
| 1 | GET initial alerts | 200 | 200 | Correcto |
| 2 | LEO duration 59 | 201 | 201 | Correcto |
| 3 | LEO alerts for 59 | 200 | 200 | Correcto |
| 4 | LEO duration 60 | 201 | 201 | Correcto |
| 5 | LEO alerts for 60 | 200 | 200 | Correcto |
| 6 | MEO duration 89 | 201 | 201 | Correcto |
| 7 | MEO alerts for 89 | 200 | 200 | Correcto |
| 8 | MEO duration 90 | 201 | 201 | Correcto |
| 9 | MEO alerts for 90 | 200 | 200 | Correcto |
| 10 | GEO duration 119 | 201 | 201 | Correcto |
| 11 | GEO alerts for 119 | 200 | 200 | Correcto |
| 12 | GEO duration 120 | 201 | 201 | Correcto |
| 13 | GEO alerts for 120 | 200 | 200 | Correcto |
| 14 | Late-night requested day | 201 | 201 | Correcto |
| 15 | Duplicate at early hour on same day | 409 | 409 | Correcto |
| 16 | Same satellite on following day | 201 | 201 | Correcto |
| 17 | Malformed UUID | 400 | 400 | Correcto |
| 18 | UUID v1 | 400 | 400 | Correcto |
| 19 | Nil UUID | 400 | 400 | Correcto |
| 20 | Wrong UUID variant | 400 | 400 | Correcto |
| 21 | Noncanonical UUID | 400 | 400 | Correcto |
| 22 | Null UUID | 400 | 400 | Correcto |
| 23 | Empty UUID | 400 | 400 | Correcto |
| 24 | Zero duration | 400 | 400 | Correcto |
| 25 | Fractional duration | 400 | 400 | Correcto |
| 26 | Negative duration | 400 | 400 | Correcto |
| 27 | Null duration | 400 | 400 | Correcto |
| 28 | Integer overflow | 400 | 400 | Correcto |
| 29 | Null requestedAt | 400 | 400 | Correcto |
| 30 | Future requestedAt | 400 | 400 | Correcto |
| 31 | Invalid date | 400 | 400 | Correcto |
| 32 | Null status | 400 | 400 | Correcto |
| 33 | Unknown status | 400 | 400 | Correcto |
| 34 | Empty orbit | 400 | 400 | Correcto |
| 35 | Null orbit | 400 | 400 | Correcto |
| 36 | Unknown orbit | 400 | 400 | Correcto |
| 37 | Client-supplied generated ID rejected | 400 | 400 | Correcto |
| 38 | Malformed JSON | 400 | 400 | Correcto |
| 39 | Empty request object | 400 | 400 | Correcto |
| 40 | Unsupported content type | 415 | 415 | Correcto |
| 41 | GET missions not exposed | 405 | 405 | Correcto |
| 42 | POST alerts not exposed | 405 | 405 | Correcto |
| 43 | Unknown resource | 404 | 404 | Correcto |
| 44 | Declared REJECTED state and no invented maximum rejection | 201 | 201 | Correcto |
| 45 | Concurrent same satellite/day | 201+409; one mission and one alert | 201+409; one mission and one alert | Correcto |
| 46 | GET all alerts with auditing | 200 | 200 | Correcto |
| 47 | GET does not change audit timestamps | 200 | 200 | Correcto |

## Comprobaciones adicionales

- LEO 59/60, MEO 89/90 y GEO 119/120: solamente el valor inferior crea SYSTEM_ERROR; todos los registros válidos devuelven 201.
- La misión conserva el estado suministrado. No se inventó una regla para rechazar duraciones superiores al máximo.
- GET de alertas incluyó registeredAt, createdAt y updatedAt; una segunda lectura no cambió sus valores.
- Se comprobó una lista inicialmente vacía: 200 con [].
- Duplicidad por día: se verificaron horas cercanas a medianoche y un día distinto para el mismo satélite.
- Concurrencia: 201 y 409, una fila de misión y una alerta, protegidas por restricción única.
- OpenAPI contiene exactamente POST /api/v1/mission-assignments y GET /api/v1/alerts.
- Tabla orbit_thresholds: 1 LEO 300, 2 MEO 450, 3 GEO 600; el reinicio no duplicó filas.
- Las tablas usan nombres plurales y columnas snake_case; PK BIGINT autogeneradas, UUID VARCHAR(36) y campos obligatorios NOT NULL.
- Limpieza restringida a los UUID generados por las comprobaciones; se preservaron los umbrales y los registros no relacionados.

## Repetir el ejercicio a mano

Abrir [solicitudes.http](solicitudes.http) o usar Swagger. Crear primero una misión LEO de 59 con un UUID v4 nuevo, consultar las alertas, repetir la misión para observar 409 y registrar otra con duración 60 para comprobar el límite. El [README](../README.md) explica cada bloque y sus clases.

## Alcance de la evaluación

Esta evidencia cubre los escenarios indicados; no garantiza una calificación. Los nombres y apellidos se omitieron por instrucción del estudiante y la autoría del código se identifica como u20221e121.
