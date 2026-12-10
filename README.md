# Spire Constellation Management Platform

Final exam practice for Open Source Applications Development.

- Student code: `u20221e121`; NRC: `7747`.
- Project and ZIP: `eb7747u20221e121` and `eb7747u20221e121.zip`.
- Root package: `com.spire.platform.u20221e121`.
- Repository: `RepasoFinal`.
- Author identifier: `u20221e121`; personal names are omitted at the student's request.

## Current milestone

All 11 implementation and verification blocks are complete. Regulations, missions, monitoring, shared components, both requested endpoints, and event/ACL integration are implemented and verified. The final report records 47 successful checks. Commit timestamps are real; the 15-minute intervals describe simulated exam milestones.

## Bounded contexts

There are three business bounded contexts, plus reusable shared components:

| Context | Responsibility | Main model |
| --- | --- | --- |
| `regulations` | Orbit thresholds and startup seeding | `OrbitThreshold` |
| `missions` | Mission registration, validation, and underutilization events | `MissionAssignment` |
| `monitoring` | Alert registration and retrieval | `Alert` |
| `shared` | Auditing, naming strategy, API configuration | Common building blocks |

Each context uses domain, application, infrastructure, and interfaces as needed, following Learning Center Platform. Regulations supplies its lookup facade; missions uses ACL adapters to consult regulations and register monitoring alerts. SatelliteCode is a shared immutable UUID value object. There is no regulations REST endpoint or alert creation endpoint because neither is requested.

## Requirements

JDK 24, MySQL Server, and network access for the first Maven Wrapper download. Spring Boot is pinned to 3.5.8. Dependencies include Web, JPA, Validation, MySQL, Lombok, SpringDoc OpenAPI, and pluralization. Lombok's annotation processor is explicitly configured for JDK 24.

## Open and run on the prepared computer

Open the project or its pom.xml in IntelliJ IDEA and select JDK 24 for the project and Maven runner. The exam images do not require WebStorm.

The application and isolated MySQL 8.4.13 instance are running for this practice session:

- Swagger: <http://localhost:8080/swagger-ui/index.html>
- OpenAPI JSON: <http://localhost:8080/v3/api-docs>

Use POST `/api/v1/mission-assignments` and GET `/api/v1/alerts`. The Swagger examples can be sent directly; repeating a satellite/day returns 409. A 404 at / is expected because there is no home page.

To run again on this prepared computer:

```powershell
.\scripts\run-local.ps1 -Build
```

The helper reads tool paths from .local/settings.json, starts the prepared MySQL instance if its port is free, builds the JAR, and runs it in your terminal. Stop any earlier application copy before starting another. Ctrl+C stops the terminal's application, while MySQL remains running. No Windows service or automatic startup was installed.

Local database credentials are in .local/application-local.properties. The entire .local/ directory is excluded from Git.

## Build and run on another computer

With JDK 24 selected:

```powershell
.\mvnw.cmd clean package
```

Start MySQL Server and create the spire schema. Set your own credentials:

```powershell
$env:DATABASE_USERNAME = 'YOUR_MYSQL_USER'
$env:DATABASE_PASSWORD = 'YOUR_MYSQL_PASSWORD'
.\mvnw.cmd spring-boot:run
```

The default URL is jdbc:mysql://localhost:3306/spire?createDatabaseIfNotExist=true&connectionTimeZone=LOCAL&preserveInstants=false. Override DATABASE_URL if necessary. The server port is 8080. No local passwords are committed.

## Verified result

- Maven package: BUILD SUCCESS with Java 24.0.2.
- Spring Boot started with MySQL 8.4.13 and initialized JPA.
- Swagger HTTP 200 and valid OpenAPI JSON with zero business paths.

Both requested operations and their supporting rules are implemented. The final verification and provisional rubric assessment are recorded at the end of this README. The instructor assigns the actual grade. Security, CORS, and automated testing are outside the delivered exam scope; manual HTTP and SQL verification is documented.

See [the Spanish step-by-step guide](docs/paso-a-paso.md).

For manual practice, use [the HTTP request examples](docs/solicitudes.http). The [final verification report](docs/verificacion.md) records observed results. The delivered ZIP is named `eb7747u20221e121.zip`, with the same-named project folder inside. It excludes Git history, compiled output, IDE settings, local credentials, tools, and database files.

## Registro paso a paso de cada commit

Al iniciar cada bloque indicaremos el contexto que se avanzará, su objetivo y sus dependencias. Este registro se actualizará con qué se hizo, cómo se hizo y cómo comprobarlo. El orden de trabajo es **shared → regulations → missions → monitoring**, seguido de la integración. Son **tres contextos de negocio**, más shared como contexto común.

Los bloques representan intervalos simulados de 15 minutos dentro de un examen de 170 minutos. Las fechas de Git son reales. La preparación previa de herramientas se distingue del tiempo de programación.

| Commit | Minutos | Contexto o responsabilidad |
| --- | --- | --- |
| 01 | 0-15 | Base del proyecto y mapa de contextos |
| 02 | 15-30 | Shared: auditoría, nombres y OpenAPI |
| 03 | 30-45 | Regulations: límites y carga inicial |
| 04 | 45-60 | Missions: agregado, UUID, estado y comando |
| 05 | 60-75 | Missions: persistencia, duplicidad y ACL de regulations |
| 06 | 75-90 | Missions: POST, recursos, assemblers y errores |
| 07 | 90-105 | Monitoring: agregado, servicios y facade |
| 08 | 105-120 | Integración del evento y ACL de monitoring |
| 09 | 120-135 | Monitoring: GET de alertas |
| 10 | 135-150 | Calidad, JavaDoc y contrato OpenAPI |
| 11 | 150-165 | Verificación integrada y correcciones |
| Entrega | 165-170 | Inspección y ZIP |

Conceptos para repasar antes de escribir clases:

- **Aggregate root:** unidad de negocio que protege sus invariantes y registra eventos; aquí MissionAssignment y Alert.
- **Value object:** valor inmutable con sus propias reglas; aquí SatelliteCode valida el UUID.
- **Command y query:** representan intenciones de escritura y lectura; CQRS las separa.
- **Resource:** contrato de datos de entrada o salida de la API.
- **Assembler:** transforma entre recursos, comandos y entidades sin ejecutar el caso de uso.
- **Repository:** acceso a persistencia dentro del contexto que posee los datos.
- **Application service:** coordina reglas que necesitan repositorios o capacidades externas.
- **Facade y ACL (Anti-Corruption Layer):** la facade expone capacidades públicas de un contexto y el adaptador ACL las traduce para el contexto consumidor.

### Commit 01: base ejecutable, minutos 0-15

**Contexto trabajado:** configuración general del proyecto y análisis de los tres contextos; todavía sin implementar los modelos de negocio. Referencia: `1a393e0`, `chore: restart Spire exam with runnable project bootstrap`.

1. **Leer el caso.** Identificar regulations para límites orbitales, missions para misiones y monitoring para alertas. Separar shared para elementos comunes.
2. **Crear el proyecto.** En IntelliJ IDEA, New Project → Spring Boot; elegir Java, Maven y JDK 24. Configurar nombre `eb7747u20221e121` y paquete `com.spire.platform.u20221e121` en [pom.xml](pom.xml).
3. **Agregar dependencias.** Web para endpoints; JPA y MySQL para persistencia; Validation para entradas; Lombok para métodos; SpringDoc para documentación; Pluralize para nombres. Configurar el procesador de anotaciones de Lombok en Maven para Java 24.
4. **Crear la clase principal.** [SpirePlatformApplication](src/main/java/com/spire/platform/u20221e121/SpirePlatformApplication.java) usa `@SpringBootApplication` y `@EnableJpaAuditing`. La segunda habilita la auditoría; la base con sus campos se implementa después.
5. **Configurar la conexión.** En [application.properties](src/main/resources/application.properties), establecer nombre, puerto 8080 y esquema spire. Las contraseñas locales van en `.local/`, excluida por Git.
6. **Comprobar.** Ejecutar `mvnw.cmd -B clean package`, iniciar con [run-local.ps1](scripts/run-local.ps1) y comprobar arranque, MySQL, Swagger HTTP 200 y OpenAPI sin rutas de negocio.
7. **Publicar.** Revisar archivos y exclusiones, crear el commit y subir a `codex/examen-final`.

Resultado: base ejecutable. Estimación conservadora **2/20** por C01, sujeta a evaluación del docente.

### Commit 02: shared, minutos 15-30

**Contexto trabajado: `shared` (común).** Objetivo: preparar auditoría, nombres de tablas, metadatos de OpenAPI y un recurso de mensaje. Se sigue la estructura de Learning Center Platform. Los tres contextos de negocio todavía no se implementan.

Mensaje de commit: `feat(shared): add auditing, naming strategy and OpenAPI`.

| Minutos | Qué se hace |
| --- | --- |
| 15-20 | Bases de auditoría y registro de eventos |
| 20-25 | Estrategia física de nombres |
| 25-28 | Metadatos OpenAPI y recurso de mensaje |
| 28-30 | Compilación, reinicio, comprobación y commit |

#### Paso 02.1: base de aggregate roots

En IntelliJ, sobre `src/main/java`, usar New → Package y crear `com.spire.platform.u20221e121.shared.domain.model.aggregates`. Dentro crear [AuditableAbstractAggregateRoot.java](src/main/java/com/spire/platform/u20221e121/shared/domain/model/aggregates/AuditableAbstractAggregateRoot.java).

Declarar una clase abstracta genérica que extienda `AbstractAggregateRoot<T>` de Spring Data y añadir:

- `@Getter` de Lombok para generar los getters.
- `@MappedSuperclass` para heredar sus campos en las entidades, sin crear una tabla propia.
- `@EntityListeners(AuditingEntityListener.class)` para que JPA complete las fechas, junto con `@EnableJpaAuditing` de la aplicación.
- `Long id` con `@Id` y `@GeneratedValue(strategy = GenerationType.IDENTITY)`.
- `LocalDateTime createdAt` con `@CreatedDate` y `@Column(nullable = false, updatable = false)`.
- `LocalDateTime updatedAt` con `@LastModifiedDate` y `@Column(nullable = false)`.
- `addDomainEvent(Object event)`, que llama a `registerEvent(event)`.

Los futuros MissionAssignment y Alert heredarán esta base. Registrar un evento lo deja pendiente para que Spring Data lo publique cuando guarde el agregado mediante su repositorio; no ejecuta inmediatamente un manejador.

#### Paso 02.2: base de otras entidades

Crear `shared.domain.model.entities` y [AuditableModel.java](src/main/java/com/spire/platform/u20221e121/shared/domain/model/entities/AuditableModel.java). Añadir el mismo ID autogenerado, las fechas y las anotaciones de auditoría, pero sin heredar de AbstractAggregateRoot ni registrar eventos.

Se conserva el componente del ejemplo de clase como base reutilizable para entidades que lo necesiten. No se obliga a todos los modelos a usarlo y tampoco crea una tabla propia.

#### Paso 02.3: nombres físicos de Hibernate

Crear `shared.infrastructure.persistence.jpa.configuration.strategy` y [SnakeCaseWithPluralizedTablePhysicalNamingStrategy.java](src/main/java/com/spire/platform/u20221e121/shared/infrastructure/persistence/jpa/configuration/strategy/SnakeCaseWithPluralizedTablePhysicalNamingStrategy.java).

1. Implementar `PhysicalNamingStrategy`.
2. Convertir camel case y límites de acrónimos a snake case mediante expresiones regulares y `Locale.ROOT`.
3. En `toPhysicalTableName`, pluralizar además con la biblioteca Pluralize.
4. Para columnas, catálogos, esquemas y secuencias, convertir a snake case sin pluralizar.
5. Admitir identificadores nulos y conservar su marca de entrecomillado.
6. Activar la estrategia en `application.properties`:

```properties
spring.jpa.hibernate.naming.physical-strategy=com.spire.platform.u20221e121.shared.infrastructure.persistence.jpa.configuration.strategy.SnakeCaseWithPluralizedTablePhysicalNamingStrategy
```

| Entrada | Tipo | Resultado |
| --- | --- | --- |
| MissionAssignment | Tabla | mission_assignments |
| OrbitThreshold | Tabla | orbit_thresholds |
| Alert | Tabla | alerts |
| createdAt | Columna | created_at |

Hibernate aplicará la conversión al mapear las entidades de los siguientes bloques. Estas tablas todavía no se crean en este commit.

#### Paso 02.4: documentación general de OpenAPI

Crear `shared.infrastructure.documentation.openapi.configuration` y [OpenApiConfiguration.java](src/main/java/com/spire/platform/u20221e121/shared/infrastructure/documentation/openapi/configuration/OpenApiConfiguration.java).

1. Marcar la clase con `@Configuration`.
2. Añadir un método `@Bean` que devuelva un objeto `OpenAPI`.
3. Recibir título, descripción y versión mediante `@Value` y construir el objeto `Info`.
4. Añadir las propiedades siguientes y reiniciar la aplicación:

```properties
documentation.application.title=Spire Constellation Management API
documentation.application.description=REST API for registering mission assignments and querying satellite alerts.
documentation.application.version=1.0.0
```

Swagger debe mostrar ese título y versión. La documentación de cada endpoint se añadirá junto con su controller; este paso configura solo los metadatos generales.

#### Paso 02.5: mensaje común de respuesta

Crear `shared.interfaces.rest.resources` y el record [MessageResource.java](src/main/java/com/spire/platform/u20221e121/shared/interfaces/rest/resources/MessageResource.java):

```java
public record MessageResource(String message) {
}
```

Es un valor inmutable que podrá usarse en respuestas de la API. Por ejemplo, un controller podría devolverlo como `{"message":"Mission not found"}`. Todavía no hay un endpoint que lo utilice.

#### Paso 02.6: comprobar y publicar

1. Detener la copia anterior de esta aplicación antes de compilar: en Windows el JAR abierto impide que Maven lo borre. Mantener MySQL iniciado.
2. Con JDK 24, ejecutar `mvnw.cmd -B clean package` y confirmar BUILD SUCCESS.
3. Consultar con `javap` que Lombok generó `getId`, `getCreatedAt` y `getUpdatedAt`, y comprobar directamente los cuatro ejemplos de nombres anteriores.
4. Ejecutar `scripts/run-local.ps1` para arrancar el JAR nuevo.
5. Abrir [Swagger](http://localhost:8080/swagger-ui/index.html) y comprobar el título y la versión.
6. Abrir [OpenAPI JSON](http://localhost:8080/v3/api-docs): revisar `info.title`, `info.version` y que `paths` todavía esté vacío.
7. Revisar `git diff --check`, preparar los archivos y publicar el commit.

La escritura automática de fechas y la entrega de eventos se verificarán cuando existan entidades, repositorios y casos de uso. No se añadieron pruebas automatizadas, conforme al alcance del examen.

**Resultado verificado del commit 02:** BUILD SUCCESS con Java 24; getters generados en las dos bases; los cuatro nombres de ejemplo coinciden; Spring Boot volvió a arrancar conectado a MySQL; Swagger devolvió HTTP 200 y mostró `Spire Constellation Management API` versión `1.0.0`. El documento OpenAPI conserva cero rutas de negocio. La pestaña abierta de Swagger se recargó con estos metadatos.

#### Paso 02.7: avance de nota

| Criterio | Máximo | Contabilizado en este bloque |
| --- | ---: | --- |
| C01. Building y ejecución | 2 | 2 provisionales tras verificar nuevamente el arranque |
| C02. POST mission assignments | 4 | 0: pendiente |
| C03. GET alerts | 4 | 0: pendiente |
| C04. Reglas de negocio | 4 | 0: pendiente |
| C05. Organización | 3 | Avance parcial, sin sumar criterio completo |
| C06. Calidad | 3 | Avance parcial, sin sumar criterio completo |
| **Acumulado conservador estimado** | **20** | **2/20** |

La estructura y los componentes avanzan, pero no se acreditan criterios completos por clases aisladas. La nota real la asigna el docente.

### Commit 03: regulations, minutos 30-45

**Contexto trabajado: `regulations`, el primer contexto de negocio.** Los commits anteriores prepararon la aplicación y shared; no habían implementado regulations. Aquí se modelan los límites orbitales y se registran automáticamente al iniciar. No se añade un endpoint REST para límites porque el examen solo solicita POST de misiones y GET de alertas.

Mensaje: `feat(regulations): seed and query orbit thresholds`.

| Minutos | Actividad |
| --- | --- |
| 30-34 | Entidad OrbitThreshold, comando y consulta |
| 34-37 | Repositorio JPA y contratos de servicios |
| 37-41 | Implementaciones y manejador de ApplicationReadyEvent |
| 41-45 | Compilar, consultar MySQL, reiniciar y documentar |

#### Paso 03.1: crear la entidad OrbitThreshold

En IntelliJ, sobre `src/main/java`, usar New → Package y crear `com.spire.platform.u20221e121.regulations.domain.model.entities`. Allí crear [OrbitThreshold.java](src/main/java/com/spire/platform/u20221e121/regulations/domain/model/entities/OrbitThreshold.java).

1. Marcar la clase con `@Entity` para mapearla a MySQL.
2. Añadir `@Getter` y `@NoArgsConstructor(access = AccessLevel.PROTECTED)` de Lombok: se generan los getters y el constructor vacío que JPA necesita, manteniendo un constructor público validado para crear datos nuevos.
3. Añadir `Long id` con `@Id` y `@GeneratedValue(strategy = GenerationType.IDENTITY)`.
4. Añadir `String orbitClass` con `@NotBlank` y `@Column(nullable = false, unique = true)`.
5. Añadir `Integer maxSafeDuration` con `@NotNull`, `@Positive` y `@Column(nullable = false)`.
6. En el constructor público, rechazar orbitClass nulo o en blanco y duración nula, cero o negativa mediante IllegalArgumentException con mensajes en inglés.

Las validaciones del constructor protegen la creación del objeto y las anotaciones permiten validar antes de persistir. La restricción única de la clase orbital protege la configuración frente a duplicados en la base de datos.

La estrategia de shared convierte el nombre automáticamente: `OrbitThreshold` → `orbit_thresholds`, `orbitClass` → `orbit_class` y `maxSafeDuration` → `max_safe_duration`. No se especifica manualmente una tabla para evitar depender de nombres escritos a mano.

OrbitThreshold conserva los tres atributos pedidos. No hereda la base auditable: en las imágenes se exige esa auditoría para MissionAssignment y Alert, y aquí se trata de una entidad de configuración.

#### Paso 03.2: separar escritura y lectura con records

Crear los paquetes `regulations.domain.model.commands` y `regulations.domain.model.queries`:

- [SeedOrbitThresholdsCommand.java](src/main/java/com/spire/platform/u20221e121/regulations/domain/model/commands/SeedOrbitThresholdsCommand.java): record sin campos que solicita cargar los valores iniciales. No recibe datos del usuario.
- [GetOrbitThresholdByOrbitClassQuery.java](src/main/java/com/spire/platform/u20221e121/regulations/domain/model/queries/GetOrbitThresholdByOrbitClassQuery.java): record con `String orbitClass`, que rechaza valores nulos o en blanco y representa una consulta por clase orbital.

CQRS se aplica separando el comando que modifica datos de la consulta que los lee, usando la misma base de datos.

#### Paso 03.3: crear los contratos de dominio

En `regulations.domain.services` crear estas interfaces:

- [OrbitThresholdCommandService.java](src/main/java/com/spire/platform/u20221e121/regulations/domain/services/OrbitThresholdCommandService.java): `void handle(SeedOrbitThresholdsCommand command)`.
- [OrbitThresholdQueryService.java](src/main/java/com/spire/platform/u20221e121/regulations/domain/services/OrbitThresholdQueryService.java): `Optional<OrbitThreshold> handle(GetOrbitThresholdByOrbitClassQuery query)`.

Estos contratos declaran qué operaciones ofrece el dominio. Sus implementaciones, anotaciones Spring y coordinación con persistencia van en application.

#### Paso 03.4: crear el repositorio JPA

Crear `regulations.infrastructure.persistence.jpa.repositories` y [OrbitThresholdRepository.java](src/main/java/com/spire/platform/u20221e121/regulations/infrastructure/persistence/jpa/repositories/OrbitThresholdRepository.java).

Extender `JpaRepository<OrbitThreshold, Long>` y declarar:

```java
boolean existsByOrbitClass(String orbitClass);
Optional<OrbitThreshold> findByOrbitClass(String orbitClass);
```

Spring Data implementa esas consultas a partir de los nombres de métodos. La primera evita volver a insertar una clase orbital al reiniciar. La segunda permitirá consultar su límite cuando se implemente missions. El repositorio permanece dentro de regulations; missions accederá después mediante una ACL y la interfaz pública que se añadirá en su integración.

#### Paso 03.5: implementar los servicios

En `regulations.application.internal.commandservices` crear [OrbitThresholdCommandServiceImpl.java](src/main/java/com/spire/platform/u20221e121/regulations/application/internal/commandservices/OrbitThresholdCommandServiceImpl.java).

1. Implementar OrbitThresholdCommandService, usar `@Service` e inyectar el repositorio por constructor.
2. En `handle`, usar `@Transactional` y preparar LEO 300, MEO 450 y GEO 600, en ese orden.
3. Para cada valor, llamar a `existsByOrbitClass` y guardar solamente si no existe.

Así se completan valores iniciales faltantes sin duplicar ni sobrescribir configuración existente. Los IDs se generan en MySQL: no se asignan manualmente.

En `regulations.application.internal.queryservices` crear [OrbitThresholdQueryServiceImpl.java](src/main/java/com/spire/platform/u20221e121/regulations/application/internal/queryservices/OrbitThresholdQueryServiceImpl.java). Implementar el contrato de consulta, inyectar el repositorio y delegar en `findByOrbitClass`, usando `@Transactional(readOnly = true)`. Una clase no registrada devuelve Optional.empty; no se inventa un límite.

#### Paso 03.6: cargar valores al iniciar

En `regulations.application.internal.eventhandlers` crear [ApplicationReadyEventHandler.java](src/main/java/com/spire/platform/u20221e121/regulations/application/internal/eventhandlers/ApplicationReadyEventHandler.java).

1. Marcar el manejador con `@Service` e inyectar OrbitThresholdCommandService.
2. Añadir `@EventListener` a un método que recibe ApplicationReadyEvent.
3. Desde ese método, ejecutar `orbitThresholdCommandService.handle(new SeedOrbitThresholdsCommand())`.
4. Escribir mensajes de inicio y finalización en el log, en inglés.

Flujo implementado:

```text
ApplicationReadyEvent
  → ApplicationReadyEventHandler
  → SeedOrbitThresholdsCommand
  → OrbitThresholdCommandServiceImpl
  → existsByOrbitClass / save
  → MySQL: orbit_thresholds
```

Es el mismo patrón de la carga inicial de roles de Learning Center Platform, adaptado a los límites orbitales. No se inserta la información desde un controller ni desde un SQL ejecutado a mano.

#### Paso 03.7: comprobar en MySQL y después de reiniciar

1. Detener la copia anterior de esta aplicación antes de compilar el JAR en Windows, manteniendo MySQL iniciado.
2. Ejecutar `mvnw.cmd -B clean package` con JDK 24.
3. Ejecutar `scripts/run-local.ps1` y esperar el mensaje `Default orbit thresholds verified.`.
4. En MySQL Workbench, conectarse al servidor local con las credenciales configuradas y ejecutar:

```sql
USE spire;
SELECT id, orbit_class, max_safe_duration
FROM orbit_thresholds
ORDER BY id;
```

En una base nueva el resultado esperado es:

| id | orbit_class | max_safe_duration |
| ---: | --- | ---: |
| 1 | LEO | 300 |
| 2 | MEO | 450 |
| 3 | GEO | 600 |

5. Detener y volver a iniciar únicamente la aplicación, sin borrar la base de datos.
6. Repetir el SELECT: deben conservarse los mismos IDs y valores, con tres filas en total.
7. Comprobar además que no hay clases duplicadas:

```sql
SELECT orbit_class, COUNT(*) AS total
FROM orbit_thresholds
GROUP BY orbit_class
HAVING COUNT(*) > 1;
```

Esta última consulta debe devolver cero filas. `SHOW CREATE TABLE orbit_thresholds;` permite confirmar la llave primaria autogenerada, columnas obligatorias y la restricción única de orbit_class. No es necesario borrar ni volver a crear la tabla para verificar el reinicio.

Swagger seguirá sin operaciones de negocio: los límites se verifican en MySQL, no a través de un endpoint adicional. La consulta de servicio se utilizará al integrar missions.

**Resultado verificado del commit 03:** compilación y empaquetado correctos con Java 24; arranque conectado a MySQL; tabla `orbit_thresholds` con ID BIGINT autogenerado, campos obligatorios y restricción única de clase orbital. La carga automática guardó exactamente `1–LEO–300`, `2–MEO–450` y `3–GEO–600`. Tras reiniciar la aplicación, se compararon ambos resultados: mismos IDs y valores, tres filas en total y cero clases duplicadas. Swagger respondió HTTP 200 y OpenAPI mantuvo cero rutas de negocio. Las capturas de resultados y las credenciales de comprobación quedaron en `.local/`, fuera de Git.

#### Paso 03.8: avance de la rúbrica

La carga inicial de OrbitThreshold ya aporta una regla del enunciado y evidencia real de persistencia, nomenclatura y organización de regulations. C04 sigue parcial: aún faltan las reglas de misiones, alertas y la integración entre contextos. No se cuentan puntos de los endpoints porque no están implementados.

**Acumulado conservador estimado: 2/20**, correspondientes a C01; se registra el avance parcial de C04, C05 y C06 sin asignar una nota cerrada a esos criterios. La nota real la asigna el docente.

### Commit 04: dominio de missions, minutos 45-60

**Contexto trabajado: missions.** Se modela una misión válida antes de escribir repositorios o controllers. No hay endpoint de registro todavía.

1. En IntelliJ, crear `missions.domain.model.valueobjects` debajo del paquete raíz. Crear [SatelliteCode.java](src/main/java/com/spire/platform/u20221e121/shared/domain/model/valueobjects/SatelliteCode.java) como record `@Embeddable` que contiene un `UUID`. El constructor con String utiliza `UUID.fromString`, exige formato canónico 8-4-4-4-12 y verifica versión 4 y variante RFC 4122. No usar `UUID.randomUUID()`: el código del satélite lo proporciona el cliente.
2. En el mismo paquete crear [MissionAssignmentStatus.java](src/main/java/com/spire/platform/u20221e121/missions/domain/model/valueobjects/MissionAssignmentStatus.java), enum con SCHEDULED y REJECTED en el orden del enunciado. Se persiste como String para que la base sea legible y no dependa del ordinal. El enunciado no indica una condición de rechazo automático.
3. Crear `missions.domain.model.commands` y [CreateMissionAssignmentCommand.java](src/main/java/com/spire/platform/u20221e121/missions/domain/model/commands/CreateMissionAssignmentCommand.java). El record transporta satelliteCode como String, orbitClass, estimatedDuration, status y requestedAt. No incluye ID, createdAt ni updatedAt: esos valores los genera el sistema. El comando es un portador inmutable y el agregado verifica sus reglas locales.
4. Crear `missions.domain.model.aggregates` y [MissionAssignment.java](src/main/java/com/spire/platform/u20221e121/missions/domain/model/aggregates/MissionAssignment.java). Extender `AuditableAbstractAggregateRoot<MissionAssignment>` para heredar identidad, fechas y soporte de eventos.
5. Marcar el agregado con `@Entity` y `@Getter`, y generar un constructor JPA vacío protegido. Añadir SatelliteCode con `@Embedded`, `@Valid` y `@NotNull`. Usar `@AttributeOverride(name="value", ...)` para que el campo interno se guarde como `satellite_code`; su representación SQL será VARCHAR(36), mientras Java utiliza UUID.
6. Añadir orbitClass obligatorio y no vacío, duración obligatoria y positiva, status enum obligatorio con `@Enumerated(EnumType.STRING)` y requestedAt obligatorio con `@PastOrPresent`. Añadir también comprobaciones en el constructor para proteger la creación en memoria, antes de la persistencia.
7. El constructor recibe el comando, valida sus datos, construye el SatelliteCode y asigna los campos. No escribe ID ni auditoría, no consulta repositorios y no accede a regulations. La duplicidad diaria y la consulta de límites requieren otros registros/contextos y se resolverán en application en el siguiente bloque.
8. Detener la aplicación anterior, ejecutar `mvnw.cmd -B clean package` y volver a iniciar `scripts/run-local.ps1`. Revisar la tabla creada por Hibernate con `SHOW CREATE TABLE mission_assignments;`.

Orden para repetirlo solo: **value object → enum → command → aggregate → compilación → arranque → revisión de tabla**. No crees primero el controller: necesita un modelo y un caso de uso sobre los cuales trabajar.

| Decisión | Motivo |
| --- | --- |
| UUID embebido | Tipo del dominio validado dentro de la fila de la misión; no es otra tabla |
| Record para el comando | Intención de creación con datos inmutables |
| Herencia de la base auditable | Evitar repetir ID, fechas y eventos |
| Constructor JPA protegido | Permitir hidratación sin exponer una creación vacía al consumidor |
| Validaciones en constructor y anotaciones | Proteger creación en memoria y persistencia |
| Estado obligatorio en el comando | Conservar el atributo requerido; no inventar una regla automática de REJECTED |

**Resultado verificado:** BUILD SUCCESS, arranque con MySQL, tabla mission_assignments con ID BIGINT autogenerado, fechas de auditoría, UUID VARCHAR(36), duración, clase orbital, fecha solicitada y estado enum; campos obligatorios NOT NULL. La carga inicial conserva sus tres límites. La escritura y lectura del agregado y sus validaciones se comprobarán al integrar el registro en los siguientes bloques.

**Estimación conservadora en este punto: 2/20**, más avance parcial de C04-C06. No se acredita el POST antes de implementarlo y comprobarlo.

### Commit 05: servicio de missions y ACL, minutos 60-75

**Contexto trabajado: missions, con interfaz pública de regulations.** Mensaje: `feat(missions): enforce daily uniqueness and integrate regulations ACL`.

1. Crear `regulations.interfaces.acl.RegulationsContextFacade`, que ofrece `Optional<Integer> fetchMaxSafeDurationByOrbitClass(String)`. Implementarlo en `regulations.application.acl` utilizando el QueryService del propio contexto. Se devuelve un número, no la entidad JPA.
2. Crear `missions.application.internal.outboundservices.acl.ExternalOrbitThresholdService`. Inyectar solamente la facade pública anterior; traducir un Optional vacío a UnknownOrbitClassException. Este adaptador es la ACL que evita que missions acceda al repositorio de regulations.
3. Crear `missions.infrastructure.persistence.jpa.repositories.MissionAssignmentRepository`, extendiendo JpaRepository. Añadir `existsBySatelliteCode_ValueAndRequestedDay(UUID, LocalDate)`; el guion bajo indica que Spring Data debe recorrer el campo value del objeto embebido.
4. Definir qué significa "mismo día": se utiliza el día calendario de requestedAt, sin hora. Se permite al mismo satélite tener misiones en días distintos. La fecha solicitada es una LocalDateTime sin zona y se interpreta como hora local de la aplicación.
5. Proteger también la base: añadir al agregado un campo técnico `requestedDay` que MySQL calcula con `DATE(requested_at)`, insertable y updatable false. Añadir una restricción UNIQUE sobre satellite_code y requested_day. El cliente no manda este campo y la API no lo devuelve. Así dos peticiones concurrentes no pueden eludir la comprobación del servicio.
6. Crear DuplicateMissionAssignmentException y UnknownOrbitClassException con mensajes en inglés. El manejo HTTP se implementa en el siguiente bloque.
7. Crear el contrato MissionAssignmentCommandService en dominio y su implementación `@Service` en application. El método `@Transactional` construye el agregado, consulta el límite por ACL, comprueba duplicidad y guarda con saveAndFlush para obtener identidad y auditoría antes de devolver la respuesta.
8. Compilar y arrancar. Revisar SHOW CREATE TABLE mission_assignments: debe aparecer la columna calculada y la restricción única. El POST se añadirá a continuación para comprobar el comportamiento con peticiones reales.

Flujo que debes poder reconstruir: **comando → agregado válido → ACL de regulations → comprobación satélite/día → repositorio → MySQL**. La consulta de límite ya se utiliza para rechazar clases desconocidas; la regla del 20 % se conectará cuando monitoring esté preparado.

Este bloque aún no expone endpoints. La integración completa del caso de uso se verificará por HTTP en el bloque 06. Avance de reglas y organización parcial; estimación conservadora acumulada en esta etapa: **2/20**.

### Commit 06: POST de missions, minutos 75-90

**Contexto trabajado: missions, capa interfaces; shared para errores.** Mensaje: `feat(api): expose mission registration and structured errors`.

1. Crear `missions.interfaces.rest.resources.CreateMissionAssignmentResource` como record con los cinco datos de entrada. Aplicar @NotBlank, @NotNull, @Positive y @PastOrPresent con mensajes explícitos en inglés. El UUID versión 4 se valida al construir SatelliteCode, no solo con una expresión regular superficial.
2. Crear MissionAssignmentResource con ID, satelliteCode String, clase orbital, duración, estado, requestedAt y las dos fechas de auditoría. Excluir el campo técnico requestedDay y cualquier detalle de persistencia.
3. Crear `interfaces.rest.transform.CreateMissionAssignmentCommandFromResourceAssembler` con un método estático para transformar el recurso en comando. Crear MissionAssignmentResourceFromEntityAssembler para la salida, convirtiendo UUID a String. Los assemblers solo transforman: no consultan ni guardan datos.
4. Crear MissionAssignmentsController en interfaces.rest. Inyectar MissionAssignmentCommandService y definir @RequestMapping con `/api/v1/mission-assignments`. Añadir únicamente @PostMapping, consumes/produces application/json, @Valid y @RequestBody.
5. Dentro del método: transformar recurso → comando, invocar handle y transformar entidad → respuesta. Devolver ResponseEntity con HTTP 201. No incluir reglas del negocio dentro del controller.
6. Documentar el endpoint en inglés con @Tag, @Operation y respuestas 201, 400 y 409. SpringDoc obtiene el esquema de los records y el enum.
7. En shared.interfaces.rest crear ErrorResource y GlobalExceptionHandler con @RestControllerAdvice: datos inválidos y JSON malformado → 400, duplicidad diaria → 409, fallo inesperado → 500 sin detalles SQL ni stack trace. La restricción única de MySQL también se traduce a 409 si dos peticiones superan simultáneamente la comprobación previa.
8. Compilar, iniciar y enviar el siguiente cuerpo en Swagger o Postman a POST `/api/v1/mission-assignments`. Si repites el mismo satélite y día, usa otro UUID o cambia el día para crear otra misión válida.

```json
{
  "satelliteCode": "02c0ff08-e261-4e12-a602-5ad0eac4d801",
  "orbitClass": "LEO",
  "estimatedDuration": 100,
  "status": "SCHEDULED",
  "requestedAt": "2025-12-01T10:00:00"
}
```

**Comprobación real del bloque:** registro válido 201 con ID y auditoría; mismo satélite/día 409; UUID inválido 400. Se comprobó una escritura real del UUID embebido y los timestamps. La fecha solicitada se conserva; no se sustituye por la fecha de creación.

**Estimación provisional: 6/20** (C01 2 + C02 4), sujeta a verificación final e integración de las reglas y a evaluación del docente. Las alertas y el evento del 20 % siguen pendientes.

### Commit 07: dominio y servicios de monitoring, minutos 90-105

**Contexto trabajado: monitoring; shared para reutilizar SatelliteCode.** Mensaje: `feat(monitoring): model auditable alerts and context facade`.

1. Crear `monitoring.domain.model.valueobjects.AlertType`, enum con UNSAFE_ORBIT_TASK, NODE_COMMUNICATION_LOST, SYSTEM_ERROR y OTHER, en el orden indicado. Persistir nombres de enum, no ordinales.
2. SatelliteCode ahora lo necesitan missions y monitoring. Mover el archivo a `shared.domain.model.valueobjects` y actualizar su package e importaciones. El [archivo actual](src/main/java/com/spire/platform/u20221e121/shared/domain/model/valueobjects/SatelliteCode.java) conserva la validación UUID v4. El bloque 04 describe su creación original; este paso es el refactor posterior para evitar duplicarla.
3. Crear CreateAlertCommand como record con satelliteCode y AlertType, y GetAllAlertsQuery como record vacío. El comando no acepta registeredAt ni fechas de auditoría: son del sistema.
4. Crear `monitoring.domain.model.aggregates.Alert`, extendiendo AuditableAbstractAggregateRoot. Añadir SatelliteCode embebido, AlertType obligatorio y registeredAt obligatorio/no actualizable. En el constructor, validar el comando y establecer registeredAt con LocalDateTime.now(). Las otras dos fechas las completa JPA.
5. Crear AlertRepository en infrastructure, extendiendo JpaRepository y declarando findAllByOrderByIdAsc para devolver todas las alertas en orden estable.
6. Crear los contratos AlertCommandService y AlertQueryService en dominio. Implementarlos en application: registro transaccional con saveAndFlush y consulta readOnly. La creación se unirá a la transacción de la misión cuando se llame desde el evento.
7. Crear `monitoring.interfaces.acl.MonitoringContextFacade` e implementarla en application.acl. Acepta UUID String y nombre del tipo, los traduce a CreateAlertCommand y devuelve solo el ID, sin exponer la entidad ni el repositorio.
8. Compilar y arrancar; revisar SHOW CREATE TABLE alerts. Se verificaron ID autogenerado, satellite_code VARCHAR(36), alert_type, registered_at y las dos fechas de auditoría, todos obligatorios.

Este bloque todavía no tiene GET ni genera alertas desde las misiones. La escritura real de alertas se verificará con el evento. Estimación conservadora en este punto: **6/20**, más avances parciales de C04-C06.

### Commit 08: evento y ACL missions → monitoring, minutos 105-120

**Contextos trabajados: missions y monitoring, mediante contratos públicos.** Mensaje: `feat(events): register underutilization alerts through monitoring ACL`.

1. Crear `missions.domain.model.events.OrbitWindowUnderutilizedEvent` como record con código del satélite, clase orbital, duración y límite.
2. Añadir evaluateOrbitWindow al agregado MissionAssignment. Exigir un límite positivo y comparar `(long) estimatedDuration * 5 < maxSafeDuration`: equivale a estrictamente menor al 20 %, evita errores de redondeo y desbordamiento de int.
3. Si la condición se cumple, registrar el evento con addDomainEvent. No cambiar el status ni rechazar la misión. Para el resto de duraciones no registrar eventos.
4. En MissionAssignmentCommandServiceImpl obtener el límite por ACL y llamar al método antes de saveAndFlush. Spring Data publica los eventos del agregado al guardarlo.
5. Crear ExternalAlertService en la ACL saliente de missions. Depende solo de MonitoringContextFacade y solicita registrar SYSTEM_ERROR. El enum y la entidad de monitoring no salen de ese contexto.
6. Crear OrbitWindowUnderutilizedEventHandler en application.internal.eventhandlers. Usar @EventListener y delegar en ExternalAlertService. El manejador es síncrono, no @Async ni AFTER_COMMIT: el servicio de alertas se une a la transacción de registro, de modo que misión y alerta se confirman o fallan juntas.
7. Compilar, iniciar y enviar dos POST con satélites distintos: LEO 59 y LEO 60. Ambos deben devolver 201 y conservar SCHEDULED. Consultar alerts en MySQL: solo el satélite con duración 59 debe tener una alerta SYSTEM_ERROR con registeredAt y auditoría.
8. Al revisar SQL se detectó que forzar UTC en la conexión podía desplazar el día de un LocalDateTime. Se configuró `connectionTimeZone=LOCAL&preserveInstants=false` para conservar su representación local en columnas DATETIME. Esto es importante porque requested_day se calcula en MySQL; debe coincidir con el día de requestedAt. [Referencia de MySQL](https://dev.mysql.com/blog-archive/support-for-date-time-types-in-connector-j-8-0/).
9. Se verificó una misión de las 23:30 y un segundo intento del mismo satélite a las 00:05 del mismo día: 201 y 409 respectivamente; SQL conserva requested_at 23:30 y requested_day del día indicado.

```text
POST → servicio de missions → límite por ACL de regulations
  → agregado registra OrbitWindowUnderutilizedEvent → saveAndFlush
  → manejador → ExternalAlertService → MonitoringContextFacade
  → CreateAlertCommand → servicio de monitoring → alerts
```

**Resultado comprobado:** 59 → una alerta SYSTEM_ERROR; 60 → ninguna; ambas misiones se registran. La comprobación inicial de esos valores quedó en SQL. Se verificó además la duplicidad del día cerca de medianoche. Las pruebas finales repetirán las fronteras LEO, MEO y GEO por HTTP. Estimación conservadora antes del GET: **6/20**, con reglas e integración parcialmente cubiertas; la revisión completa vendrá al final.

### Commit 09: GET de monitoring, minutos 120-135

**Contexto trabajado: monitoring, interfaces REST.** Mensaje: `feat(api): expose stored alerts with auditing`.

1. Crear `monitoring.interfaces.rest.resources.AlertResource` como record con id, satelliteCode String, AlertType, registeredAt, createdAt y updatedAt. No devolver la entidad directamente.
2. Crear `interfaces.rest.transform.AlertResourceFromEntityAssembler` como clase final con constructor privado y método estático. Copiar los campos y convertir `entity.getSatelliteCode().value().toString()` a la representación pública.
3. Crear AlertsController en interfaces.rest con @RestController y @RequestMapping `/api/v1/alerts`, produces application/json.
4. Inyectar AlertQueryService por constructor. Añadir solo @GetMapping. El método crea GetAllAlertsQuery, obtiene la lista, transforma cada entidad con el assembler y responde 200 con la lista completa. Una base sin alertas devuelve `[]`, no 404.
5. Documentar @Tag, @Operation y respuesta 200 en inglés. No añadir POST de alertas: las genera el proceso interno del evento.
6. Compilar, arrancar y llamar a GET `/api/v1/alerts`. Comprobar que aparece la alerta SYSTEM_ERROR del bloque anterior y que contiene registeredAt y ambas fechas de auditoría.
7. Abrir `/v3/api-docs`: deben existir exactamente dos rutas de negocio y sus métodos: POST mission-assignments y GET alerts. No confundir estas rutas con los endpoints de documentación del framework.

**Verificado:** GET 200, UUID String y todos los campos requeridos en la alerta; OpenAPI enumera exactamente las dos operaciones pedidas. Estimación provisional: **10/20** (C01 2 + C02 4 + C03 4), sujeta a revisión final de todo el flujo y evaluación del docente. Las reglas e integración ya tienen evidencia parcial, que se revisará en los dos bloques finales.

### Commit 10: calidad y documentación, minutos 135-150

**Contextos revisados: shared y las interfaces de missions y monitoring.** Mensaje: `docs: complete JavaDoc and API contracts for final review`.

1. Revisar todos los JavaDoc: descripción en inglés, tags @param y @return en métodos relevantes, @author en los tipos principales. Separar los tags en líneas propias para que javadoc los interprete correctamente. Usar inheritDoc en implementaciones de contratos ya documentados.
2. Documentar los componentes de los records de entrada, salida y eventos: así cada campo tiene una finalidad consultable. Generar la documentación con `mvnw.cmd javadoc:javadoc` para detectar tags inválidos.
3. Sustituir importaciones con asterisco y expandir constructores para mejorar la lectura. Mantener contratos en dominio, implementación en application y persistencia en infrastructure.
4. Documentar los esquemas reales de ErrorResource en las respuestas OpenAPI 400, 409 y 500; no describir una misión como cuerpo de error. Añadir ejemplos de UUID, clase orbital, estado, duración y fecha al recurso de entrada.
5. Diferenciar errores del framework: ruta inexistente 404, método no permitido 405 y tipo de contenido incorrecto 415. Evitar que el manejador genérico los convierta en un 500.
6. Activar fail-on-unknown-properties para rechazar datos de entrada que el contrato no admite, como ID o auditoría enviados por el cliente. Configurar server.address=127.0.0.1 para la práctica local solicitada.
7. Consolidar las instrucciones de la conexión local de fechas y actualizar los enlaces de SatelliteCode después de moverlo a shared. Revisar que ninguna contraseña figure en archivos preparados para Git.
8. Compilar de nuevo, ejecutar, generar JavaDoc y revisar OpenAPI antes de comenzar la matriz final de casos. El siguiente bloque registra la verificación HTTP y SQL, no introduce nuevas funcionalidades.

Por indicación del estudiante, se omiten los nombres y apellidos y se conserva el código u20221e121 como identificador de autor. No queda pendiente otra solicitud de datos personales.

### Commit 11: verificación y entrega, minutos 150-170

**Contextos revisados: regulations, missions, monitoring y shared como sistema integrado.** Mensaje: `chore: finalize verified exam delivery and study guide`. Minutos 150-165: comprobación y revisión; 165-170: preparar el ZIP y confirmar los nombres.

#### Paso 11.1: preparar la comprobación sin modificar datos ajenos

1. Iniciar MySQL y la aplicación con la configuración documentada.
2. Utilizar UUID nuevos para cada escenario independiente. Conservar el mismo UUID solo cuando se quiera comprobar duplicidad o días distintos.
3. Registrar cuáles son los UUID usados en la comprobación, para poder retirar solamente esas filas después. No vaciar las tablas ni borrar los límites orbitales.
4. Consultar primero GET alerts y confirmar que una lista vacía produce 200 con `[]`.

#### Paso 11.2: verificar reglas y respuestas

1. Enviar una misión válida y revisar 201, ID generado, UUID String, datos enviados y fechas automáticas. No deben aparecer campos técnicos como requestedDay.
2. Verificar fronteras: LEO 59/60, MEO 89/90 y GEO 119/120. Los dos registros de cada pareja devuelven 201, pero solo el inferior genera una alerta SYSTEM_ERROR.
3. Enviar el mismo satélite con horas distintas del mismo día y comprobar 409. Cambiar el día y comprobar 201. Repetir cerca de medianoche para detectar conversiones horarias incorrectas.
4. Probar UUID malformado, v1, nulo, vacío, variante incorrecta y formato abreviado: todos 400. Un UUID sintácticamente parseable no es suficiente si no es versión 4 y canónico.
5. Probar duración nula, cero, negativa, fraccionaria o fuera de rango Integer; requestedAt nulo, futuro o malformado; estado nulo o desconocido; clase orbital vacía, nula o no registrada: todos 400. Se desactivó ACCEPT_FLOAT_AS_INT para impedir que Jackson convierta 59.5 silenciosamente a 59.
6. Enviar un ID en el request y comprobar 400. Probar JSON malformado y objeto vacío. Los atributos generados pertenecen al servidor.
7. Comprobar 415 para content type incorrecto, 405 para GET de misiones o POST de alertas y 404 para una ruta desconocida. No tratar esos errores como fallos internos 500.
8. Lanzar dos solicitudes simultáneas del mismo satélite/día con duración subutilizada. Verificar 201 y 409, y contar en SQL exactamente una misión y una alerta. Esto comprueba la protección de base de datos además de la comprobación previa del servicio.
9. Consultar las alertas dos veces: deben incluir registeredAt y auditoría, y la lectura no debe alterar timestamps ni orden.
10. Revisar OpenAPI: exactamente dos rutas de negocio, esquemas de entrada y salida, enum de estados y errores correctamente documentados.

**Resultado real:** las 47 comprobaciones pasaron. El [informe](docs/verificacion.md) contiene la matriz completa y los resultados observados. Se eliminaron únicamente las filas de los satélites creados para estas comprobaciones; la aplicación queda disponible para que practiques desde Swagger o [solicitudes.http](docs/solicitudes.http).

#### Paso 11.3: preparar el archivo de entrega

1. Revisar `git status` y `git diff --check`.
2. Confirmar que los archivos de .local, target, .idea y .run no estén versionados. Las contraseñas deben permanecer fuera del repositorio y del ZIP.
3. Registrar el último commit y subirlo a GitHub.
4. Desde la raíz, exportar solo los archivos versionados con el comando siguiente, eligiendo una ruta de salida fuera del proyecto:

```powershell
git archive --format=zip --prefix=eb7747u20221e121/ -o ../entrega/eb7747u20221e121.zip HEAD
```

5. Inspeccionar el ZIP: debe contener pom.xml, Maven Wrapper, src, README, scripts y docs dentro de eb7747u20221e121. No incluir target, archivos del IDE, Git ni datos locales.
6. En otra computadora, seleccionar JDK 24, preparar MySQL spire y variables de entorno, compilar y ejecutar según la sección inicial. El ZIP no transporta la configuración privada de esta computadora.

#### Evaluación orientativa final

| Criterio | Máximo | Cobertura estimada y evidencia |
| --- | ---: | --- |
| C01. Building y ejecución | 2 | 2: build, arranque y conexión real con MySQL |
| C02. Primer endpoint | 4 | 4: POST 201, datos y auditoría, validaciones y errores |
| C03. Segundo endpoint | 4 | 4: GET 200 con todas las alertas y auditoría, incluyendo lista vacía |
| C04. Reglas de negocio | 4 | 4: UUID v4, fechas, duración, duplicidad, seed, evento y ACL verificados |
| C05. Organización | 3 | 3: contextos, capas, CQRS, resources, assemblers y contratos públicos |
| C06. Calidad | 3 | 2-3: JavaDoc, records, Lombok, convenciones y documentación; valoración docente |
| **Total orientativo** | **20** | **19-20/20 estimados; no es una nota garantizada** |

Se identificó la autoría solo con el código del estudiante y se omitieron nombres por su instrucción. La rúbrica y las restricciones siguen siendo evaluadas por el docente; el cuadro expresa cobertura comprobada y una estimación, no una calificación oficial.

#### Cómo repasar para hacerlo solo

1. Crea otro proyecto vacío y mantén este como referencia de lectura.
2. Reproduce un bloque a la vez siguiendo este README, en el orden indicado.
3. Antes de consultar una clase, explica qué recibe, qué devuelve y a qué capa pertenece.
4. Compila tras cada bloque. A partir del POST, comprueba un caso válido y uno inválido antes del commit.
5. Para ver un avance aislado sin cambiar tus archivos usa `git log --oneline --reverse`, `git show <commit> --stat` y `git diff <anterior> <siguiente>`.
6. Realiza después un simulacro de 170 minutos, con once bloques de 15 y cinco minutos finales para empaquetar. Haz commits con avances reales; no alteres sus fechas.
