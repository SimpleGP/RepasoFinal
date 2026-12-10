# Spire Constellation Management Platform

Final exam practice for Open Source Applications Development.

- Student code: `u20221e121`; NRC: `7747`.
- Project and ZIP: `eb7747u20221e121` and `eb7747u20221e121.zip`.
- Root package: `com.spire.platform.u20221e121`.
- Repository: `RepasoFinal`.
- Full JavaDoc author name: pending confirmation; the student code is provisional.

## Current milestone

This restarted history contains blocks 01 and 02: simulated minutes 0-30 of a 170-minute exam. Bootstrap, MySQL connectivity, and the shared audit, naming, and OpenAPI components are ready. Business endpoints remain pending. Commit timestamps are real.

## Bounded contexts

There are three business bounded contexts, plus reusable shared components:

| Context | Responsibility | Main model |
| --- | --- | --- |
| `regulations` | Orbit thresholds and startup seeding | `OrbitThreshold` |
| `missions` | Mission registration, validation, and underutilization events | `MissionAssignment` |
| `monitoring` | Alert registration and retrieval | `Alert` |
| `shared` | Auditing, naming strategy, API configuration | Common building blocks |

Each context will use domain, application, infrastructure, and interfaces as needed, following Learning Center Platform. The shared components are implemented; the three business contexts are still planned.

## Requirements

JDK 24, MySQL Server, and network access for the first Maven Wrapper download. Spring Boot is pinned to 3.5.8. Dependencies include Web, JPA, Validation, MySQL, Lombok, SpringDoc OpenAPI, and pluralization. Lombok's annotation processor is explicitly configured for JDK 24.

## Open and run on the prepared computer

Open the project or its pom.xml in IntelliJ IDEA and select JDK 24 for the project and Maven runner. The exam images do not require WebStorm.

The application and isolated MySQL 8.4.13 instance are running for this practice session:

- Swagger: <http://localhost:8080/swagger-ui/index.html>
- OpenAPI JSON: <http://localhost:8080/v3/api-docs>

There are no business operations yet. A 404 at / is expected because there is no home page.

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

The default URL is jdbc:mysql://localhost:3306/spire?createDatabaseIfNotExist=true&serverTimezone=UTC. Override DATABASE_URL if necessary. The server port is 8080. No local passwords are committed.

## Verified result

- Maven package: BUILD SUCCESS with Java 24.0.2.
- Spring Boot started with MySQL 8.4.13 and initialized JPA.
- Swagger HTTP 200 and valid OpenAPI JSON with zero business paths.

Provisional rubric coverage: **2/20**, attributed to build and execution, subject to the instructor's assessment. Endpoints, rules, complete organization, and full code quality remain pending. Security, CORS, and automated testing are outside the exam scope.

See [the Spanish step-by-step guide](docs/paso-a-paso.md).

## Registro paso a paso de cada commit

Al iniciar cada bloque indicaremos el contexto que se avanzará, su objetivo y sus dependencias. Este registro se actualizará con qué se hizo, cómo se hizo y cómo comprobarlo. El orden de trabajo es **shared → regulations → missions → monitoring**, seguido de la integración. Son **tres contextos de negocio**, más shared como contexto común.

Los bloques representan intervalos simulados de 15 minutos dentro de un examen de 170 minutos. Las fechas de Git son reales. La preparación previa de herramientas se distingue del tiempo de programación.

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

### Siguiente contexto: regulations, minutos 30-45

Prepararemos OrbitThreshold, su repositorio y servicios, y la carga inicial mediante ApplicationReadyEvent. Debe guardar LEO, MEO y GEO sin duplicarlos al reiniciar. Missions necesitará consultar estos límites; por eso regulations será el primer contexto de negocio implementado.
