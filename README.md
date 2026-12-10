# Spire Constellation Management Platform

Final exam practice for Open Source Applications Development.

- Student code: `u20221e121`; NRC: `7747`.
- Project and ZIP: `eb7747u20221e121` and `eb7747u20221e121.zip`.
- Root package: `com.spire.platform.u20221e121`.
- Repository: `RepasoFinal`.
- Full JavaDoc author name: pending confirmation; the student code is provisional.

## Current milestone

This restarted history contains block 01 only: simulated minutes 0-15 of a 170-minute exam. Bootstrap, build tools, dependencies, and MySQL connection are ready. Business endpoints and the shared audit base come in later commits. Commit timestamps are real.

## Bounded contexts

There are three business bounded contexts, plus reusable shared components:

| Context | Responsibility | Main model |
| --- | --- | --- |
| `regulations` | Orbit thresholds and startup seeding | `OrbitThreshold` |
| `missions` | Mission registration, validation, and underutilization events | `MissionAssignment` |
| `monitoring` | Alert registration and retrieval | `Alert` |
| `shared` | Auditing, naming strategy, API configuration | Common building blocks |

Each context will use domain, application, infrastructure, and interfaces as needed, following Learning Center Platform. Business packages are planned, not implemented in this commit.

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
