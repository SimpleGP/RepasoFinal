# Examen final: desarrollo paso a paso

## Datos y duración

- Examen: **170 minutos = 2 horas y 50 minutos**.
- NRC: **7747**. Código: **u20221e121**.
- Proyecto y ZIP: `eb7747u20221e121` y `eb7747u20221e121.zip`.
- Paquete: `com.spire.platform.u20221e121`.
- Autoría identificada con u20221e121; se omiten nombres y apellidos por indicación del estudiante.

El ejercicio se reinició a pedido del estudiante. Este historial comienza con un nuevo primer commit. El anterior se conservó en un bundle externo y una rama local de archivo que no forman parte del historial publicado.

El [README](../README.md#registro-paso-a-paso-de-cada-commit) contiene el registro detallado de los once commits: contexto, archivos, explicación, comprobaciones y avance estimado. El proyecto completo incluye regulations, missions, monitoring, shared, endpoints, ACL y eventos. El [informe final](verificacion.md) registra 47 comprobaciones correctas. Las notas parciales históricas representan cada momento; la estimación final es 19-20/20, sujeta a evaluación docente. Los [ejemplos HTTP](solicitudes.http) permiten practicar a mano.

## Paso 1: identificar los bounded contexts

Hay **3 contextos de negocio**, contando shared por separado:

| Contexto | Modelos | Responsabilidad |
| --- | --- | --- |
| regulations | OrbitThreshold | Límites LEO=300, MEO=450, GEO=600; carga inicial y consulta del límite |
| missions | MissionAssignment, SatelliteCode, MissionAssignmentStatus | Validación y registro de misiones; evento de subutilización |
| monitoring | Alert, AlertType | Registro y consulta de alertas |
| shared (común) | Bases y configuración reutilizables | Auditoría, nombres y OpenAPI |

Primero dividimos por responsabilidad del negocio. Cada contexto tendrá sus propias capas:

```text
com.spire.platform.u20221e121
|-- SpirePlatformApplication
|-- regulations
|   |-- domain
|   |-- application
|   |-- infrastructure
|   '-- interfaces
|-- missions
|   |-- domain
|   |-- application
|   |-- infrastructure
|   '-- interfaces
|-- monitoring
|   |-- domain
|   |-- application
|   |-- infrastructure
|   '-- interfaces
'-- shared
    |-- domain
    |-- infrastructure
    '-- interfaces
```

Este es el mapa previsto. En el primer commit no se implementan los contextos. Se crearán los paquetes cuando existan clases que los necesiten.

## Paso 2: distribuir cada responsabilidad por capas

| Capa | Qué hace | Ejemplos previstos |
| --- | --- | --- |
| domain | Modelo, invariantes, comandos, consultas, eventos y contratos de servicios | MissionAssignment, CreateMissionAssignmentCommand |
| application | Ejecuta casos de uso, coordina repositorios y maneja eventos | MissionAssignmentCommandServiceImpl, manejadores y acceso externo por ACL |
| infrastructure | Persistencia y configuración técnica | Repositorios JPA, estrategia de nombres, OpenAPI |
| interfaces | Contrato REST y capacidades públicas de un contexto | Controllers, resources, assemblers, context facades |

Seguimos Learning Center Platform: repositorios JPA en infraestructura y contratos de servicios en dominio. La comunicación entre contextos usará interfaces públicas y ACL cuando corresponda; no se accederá directamente al repositorio del otro contexto.

## Paso 3: primer commit, minutos simulados 0-15

| Minutos | Qué se hizo | Resultado |
| --- | --- | --- |
| 0-2 | Leer el caso e identificar contextos y alcance | Mapa de tres contextos más shared y los dos endpoints |
| 2-5 | Configurar proyecto, paquete, Maven y Java 24 | pom.xml y clase principal |
| 5-8 | Añadir Web, JPA, Validation, MySQL, Lombok, OpenAPI y pluralización | Dependencias y procesador de Lombok |
| 8-11 | Configurar puerto 8080 y MySQL spire | Conexión sin contraseñas en Git |
| 11-13 | Compilar, arrancar y comprobar documentación | JAR, conexión y Swagger HTTP 200 |
| 13-15 | Documentar, revisar, hacer commit y subir | Primer avance publicable |

La preparación previa de herramientas se distingue de estos 15 minutos: se preparó JDK 24 y MySQL Community Server 8.4.13 portátil. MySQL escucha solo en 127.0.0.1 y no se instaló como servicio ni al inicio de Windows.

Archivos de este commit:

- pom.xml: dependencias, versiones y procesamiento de Lombok.
- SpirePlatformApplication.java: arranque y habilitación de auditoría JPA. La base de auditoría viene después.
- application.properties: puerto, nombre y conexión por variables de entorno.
- Maven Wrapper: compilación reproducible sin Maven global.
- .gitignore: excluye compilados, archivos del IDE, .local/ y .run/.
- scripts/run-local.ps1: volver a ejecutar en esta computadora usando la configuración local.
- README.md y esta guía: arquitectura, ejecución y avance.

Commit: `chore: restart Spire exam with runnable project bootstrap`.

Las fechas de Git son reales. Los bloques simulan la organización del examen y no falsifican timestamps.

## Paso 4: abrir y comprobar

1. Abrir el proyecto o pom.xml en IntelliJ IDEA y seleccionar JDK 24. Las imágenes no exigen WebStorm.
2. La aplicación está iniciada para esta sesión. Abrir http://localhost:8080/swagger-ui/index.html.
3. Revisar el JSON en http://localhost:8080/v3/api-docs.
4. Swagger todavía no tiene operaciones de negocio: corresponde a este primer bloque.
5. La ruta / puede devolver 404 porque no existe una página de inicio.
6. En otra sesión, detener la aplicación anterior y ejecutar scripts/run-local.ps1 -Build.

Las contraseñas están en .local/ y no se suben. Las herramientas y los datos de MySQL están fuera del repositorio, en la carpeta local de herramientas de estudio del usuario.

## Paso 5: nota estimada ahora

| Criterio | Máximo | Avance contabilizado |
| --- | ---: | ---: |
| C01. Building y ejecución | 2 | 2 provisionales: compilación, conexión y arranque |
| C02. POST mission assignments | 4 | 0 |
| C03. GET alerts | 4 | 0 |
| C04. Reglas de negocio | 4 | 0 |
| C05. Organización | 3 | 0: implementación pendiente |
| C06. Calidad | 3 | 0: faltan funcionalidades |
| **Acumulado estimado** | **20** | **2/20** |

La nota real la asigna el docente. Swagger demuestra arranque, pero no acredita los endpoints ni las reglas. C02-C06 se evaluarán con evidencia de las siguientes entregas.

Verificación real: Java 24.0.2, Spring Boot 3.5.8, Maven BUILD SUCCESS, arranque en 8080 conectado con MySQL 8.4.13, JPA inicializado, Swagger HTTP 200 y OpenAPI con cero rutas de negocio. No se agregaron pruebas automatizadas, conforme al alcance del examen.

## Paso 6: distribución de los 170 minutos

| Bloque | Minutos | Qué se hará | Criterios que alimenta |
| --- | --- | --- | --- |
| 01 | 0-15 | Base ejecutable y mapa | C01: 2/20 estimados ahora |
| 02 | 15-30 | Shared: auditoría, nombres y OpenAPI | Parte de C05 y C06 |
| 03 | 30-45 | Regulations: OrbitThreshold y carga inicial | Parte de C04 y C05 |
| 04 | 45-60 | Missions: agregado, UUID, estados y comando | Parte de C04 y C05 |
| 05 | 60-75 | Missions: repositorio, validaciones, duplicados y ACL | Parte de C04 |
| 06 | 75-90 | POST, recursos, assemblers y errores | C02 sujeto a verificación |
| 07 | 90-105 | Monitoring: Alert, tipos, comando y persistencia | Parte de C03 y C04 |
| 08 | 105-120 | Evento de subutilización y registro de alerta | Parte de C04 |
| 09 | 120-135 | GET de alertas con auditoría | C03 sujeto a verificación |
| 10 | 135-150 | Integración, JavaDoc y documentación | C04, C05 y C06 |
| 11 | 150-165 | Verificación manual de casos y correcciones | Evidencia final |
| Entrega | 165-170 | Revisión y ZIP con nombre correcto | Restricciones de entrega |

Las duraciones son orientativas. No se prometen puntos futuros por crear clases aisladas.

## Reglas a conservar

- UUID versión 4 embebido, obligatorio y proporcionado por el cliente; no autogenerar satelliteCode.
- No registrar el mismo satélite dos veces en un día; documentar la interpretación del día al implementar la regla.
- requestedAt no futuro y duración positiva.
- Límites LEO 300, MEO 450, GEO 600.
- Duración estrictamente menor al 20 %: registrar normalmente y emitir OrbitWindowUnderutilizedEvent.
- Su manejador guarda una alerta SYSTEM_ERROR para el satélite. En LEO, 59 activa el evento y 60 no.
- Las imágenes no especifican cuándo usar REJECTED; no inventar un rechazo por superar el límite.
- Auditoría automática para misiones y alertas; registeredAt automático en Alert.
- Solo POST /api/v1/mission-assignments y GET /api/v1/alerts.
- CORS, Security y Testing fuera del alcance.
