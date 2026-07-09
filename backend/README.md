# SIGLA Backend

API REST del **Sistema Integral de Gestión de Laboratorios Académicos (SIGLA)**, desarrollada en Java 21 + Spring Boot 3.

Para la visión general del proyecto (monorepo, objetivos, módulos funcionales y frontend) ver el [README de la raíz](../README.md).

## Stack

| Capa | Tecnología |
| --- | --- |
| Lenguaje | Java 21 |
| Framework | Spring Boot 3 |
| Seguridad | Spring Security + JWT |
| Persistencia | Spring Data JPA / Hibernate |
| Migraciones | Flyway |
| Base de datos | PostgreSQL |
| Documentación de API | springdoc-openapi (Swagger UI) |
| Almacenamiento de imágenes | Supabase Storage |
| Build | Maven |

## Arquitectura

El backend está organizado como un **Monolito Modular**, donde cada módulo implementa internamente **Arquitectura Hexagonal** (Ports & Adapters), separando `domain/`, `application/` e `infrastructure/` (`in/web`, `out/persistence`). La comunicación entre módulos se realiza mediante puertos de dominio (`Checker`) implementados por adaptadores — nunca accediendo directamente a la infraestructura de otro módulo.

```text
src/main/java/com/sigla/sigla_backend/
├── auth/
├── academic/
├── laboratory/
├── scheduling/
├── inventory/
├── incident/
├── dashboard/
└── shared/
```

| Módulo | Responsabilidad |
| --- | --- |
| `auth` | Autenticación JWT, usuarios, roles (`ADMIN`, `TEACHER`), imagen de perfil. |
| `academic` | Facultades, carreras, materias, periodos académicos, asignación docente-materia. |
| `laboratory` | Laboratorios, categorías, capacidad, estado operativo, imágenes. |
| `scheduling` | Horarios base, generación y gestión de sesiones, asistencia docente. |
| `inventory` | Puestos de trabajo, categorías de equipo, equipos, software instalado. |
| `incident` | Tipos de incidencia (catálogo abierto), incidencias con estado y evidencia fotográfica. |
| `dashboard` | Indicadores operativos, ocupación, métricas históricas, layout 2D, y pantalla pública sin autenticación (kiosko). |
| `shared` | Configuración, seguridad, excepciones y utilidades transversales (sin lógica de negocio). |

Detalle funcional completo por módulo: [README de la raíz](../README.md#módulos-principales). Documentación de dominio, arquitectura, reglas de negocio y contratos de API: [`../docs/backend/`](../docs/backend/).

## Variables de entorno

| Variable | Descripción | Default |
| --- | --- | --- |
| `DB_URL` | URL JDBC de PostgreSQL | — (requerida) |
| `DB_USERNAME` | Usuario de la base de datos | — (requerida) |
| `DB_PASSWORD` | Contraseña de la base de datos | — (requerida) |
| `JWT_SECRET` | Clave para firmar los JWT | — (requerida) |
| `JWT_EXPIRATION_SECONDS` | Expiración del JWT en segundos | `86400` |
| `SIGLA_ADMIN_USERNAME` | Usuario administrador inicial | `admin` |
| `SIGLA_ADMIN_PASSWORD` | Contraseña del administrador inicial | — (requerida) |
| `CORS_ALLOWED_ORIGINS` | Orígenes permitidos, separados por coma | `http://localhost:5173,http://localhost:3000` |
| `SUPABASE_URL` | URL del proyecto Supabase (almacenamiento de imágenes) | vacío |
| `SUPABASE_SERVICE_ROLE_KEY` | Service role key de Supabase | vacío |
| `SUPABASE_STORAGE_BUCKET` | Bucket de Supabase Storage | `sigla-images` |

## Ejecutar localmente

Requisitos: Java 21+, Maven 3.9+, PostgreSQL 16+ corriendo con las variables de entorno anteriores exportadas.

```bash
./mvnw clean install
./mvnw spring-boot:run
```

Al arrancar, Flyway aplica automáticamente las migraciones (`src/main/resources/db/migration`) y valida el esquema (`ddl-auto=validate`).

## Ejecutar con Docker

Este servicio se levanta como parte del stack completo definido en [`../infra/docker/docker-compose.dev.yml`](../infra/docker/docker-compose.dev.yml) (ver instrucciones en el [README de la raíz](../README.md)). También puede construirse de forma aislada:

```bash
docker build -t sigla-backend .
```

## Pruebas

```bash
./mvnw test
```

## Documentación de la API

Con la aplicación corriendo, Swagger UI está disponible en `http://localhost:8080/swagger-ui.html` (endpoint público, sin autenticación). El contrato de API completo, con ejemplos de request/response por módulo, está documentado en [`../docs/backend/api-contracts.md`](../docs/backend/api-contracts.md).

## Seguridad

Autenticación mediante Spring Security + JWT. Roles implementados: `ADMIN` (acceso completo) y `TEACHER` (rol de registro público para docentes). El único endpoint de lectura sin autenticación es `/api/v1/public/**` (pantalla pública/kiosko de laboratorios); todo lo demás requiere JWT válido.
