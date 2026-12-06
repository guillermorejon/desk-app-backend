# Desk App – Backend

API REST para la reserva de puestos de trabajo en oficina (*hot desking*). Permite gestionar oficinas y puestos, consultar disponibilidad sobre un mapa de planta, y crear, confirmar y cancelar reservas.

El frontend está en el repositorio [desk-app-frontend](https://github.com/guillermorejon/desk-app-frontend).

## Funcionalidades

- **Oficinas y puestos**: alta, edición y borrado de oficinas y puestos (panel de administración).
- **Disponibilidad**: consulta de puestos libres por oficina y fecha, y vista de mapa.
- **Reservas**: creación, confirmación (con caducidad de las reservas pendientes) y cancelación, con validación de solapamientos.
- **Usuarios**: inicio de sesión con OAuth2/OIDC (Microsoft Entra ID), sincronización de usuarios y fotos de perfil mediante Microsoft Graph, y búsqueda de usuarios.
- **Indexado de fotos** con Apache Lucene y auditoría de los eventos de indexado.

## Stack

- Java 21 y Spring Boot 3.5 (Web, Data JPA, Security, OAuth2 Client/Resource Server, Validation, WebFlux `WebClient`)
- PostgreSQL (H2 en memoria para los tests)
- Apache Lucene
- springdoc-openapi (Swagger UI)
- JUnit 5 y Mockito

## Arquitectura

Arquitectura hexagonal (puertos y adaptadores), organizada por módulos de dominio (`desk`, `office`, `reservation`, `user`, `shared`):

```
<módulo>/
├── domain/          # Modelo y puertos
├── application/     # Casos de uso
└── infrastructure/  # Controladores REST, persistencia JPA, adaptadores externos
```

## Puesta en marcha

Requisitos: JDK 21 y una base de datos PostgreSQL.

1. Crea `desk-app-backend/src/main/resources/application.properties` (no se incluye en el repositorio) con:
   - la conexión a PostgreSQL (`spring.datasource.*`);
   - el registro OAuth2 del cliente `azure` (`spring.security.oauth2.client.registration.azure.*` y `spring.security.oauth2.client.provider.azure.*`) con los datos de tu propia aplicación registrada en Microsoft Entra ID.
2. Arranca la aplicación:

```powershell
cd desk-app-backend
.\mvnw.cmd spring-boot:run
```

La API se sirve en `http://localhost:8080` y espera el frontend en `http://localhost:5173`.

## Tests

```powershell
cd desk-app-backend
.\mvnw.cmd test
```
