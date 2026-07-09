# SIGLA — Sistema Integral de Gestión de Laboratorios Académicos

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![React](https://img.shields.io/badge/React-18-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Docker](https://img.shields.io/badge/Docker-Containerization-2496ED)

## Descripción

**SIGLA** es una plataforma para administrar de forma centralizada la planificación académica, la programación de sesiones, la gestión de laboratorios, el control de equipos e inventario, el seguimiento de incidencias y el monitoreo operativo de los laboratorios académicos de la Universidad Central del Ecuador.

Este repositorio es un **monorepo** que contiene el backend, el frontend y la infraestructura de la solución:

- **`./backend/`** — API REST en Java + Spring Boot (arquitectura hexagonal, monolito modular)
- **`./frontend/`** — SPA en React 18 + Vite + Tailwind CSS

## Objetivos

- Centralizar la administración de laboratorios académicos.
- Optimizar la asignación de espacios y recursos.
- Facilitar la planificación de sesiones académicas.
- Mejorar el control de equipos e inventario.
- Gestionar incidencias sobre laboratorios, equipos y puestos de trabajo.
- Proporcionar monitoreo operativo mediante un dashboard e indicadores.
- Reducir conflictos de horarios y disponibilidad.
- Incrementar la trazabilidad de la infraestructura académica.

---

## Arquitectura

El backend de SIGLA está diseñado siguiendo los principios de:

- Arquitectura Hexagonal (Ports & Adapters), por módulo.
- Monolito Modular.
- Domain-Driven Design (DDD) Lite.
- API REST.

La arquitectura busca garantizar bajo acoplamiento entre módulos, alta cohesión dentro de cada dominio, facilidad de mantenimiento y facilidad para pruebas. Detalle completo en [`docs/backend/architecture.md`](docs/backend/architecture.md) y [`docs/backend/bounded-contexts.md`](docs/backend/bounded-contexts.md).

## Tecnologías

### Backend (`./backend/`)

- Java 21
- Spring Boot 3
- Spring Security + JWT
- Spring Data JPA / Hibernate
- Flyway (migraciones)
- PostgreSQL
- springdoc-openapi (Swagger UI)
- Maven

### Frontend (`./frontend/`)

- React 18
- Vite
- Tailwind CSS v4
- React Router DOM v6
- Lucide React + Tabler Icons
- pnpm

### Infraestructura

- Docker
- Docker Compose (5 servicios: postgres, backend, seed, frontend, nginx)
- Nginx (reverse proxy)
- Supabase Storage (imágenes de usuarios, laboratorios e incidencias)

---

## Módulos Principales

### Autenticación

- Inicio de sesión y cierre de sesión mediante JWT.
- Registro público de usuarios con rol `TEACHER`.
- Gestión de usuarios, roles (`ADMIN`, `TEACHER`) y estado habilitado/deshabilitado.
- Imagen de perfil por usuario.

### Gestión Académica

- Periodos académicos, con un único periodo activo a la vez.
- Facultades y carreras.
- Materias por carrera.
- Docentes (usuarios con rol `TEACHER`) y asignación docente ↔ materia.

### Gestión de Laboratorios

- Registro de laboratorios: facultad responsable, categoría, código, capacidad máxima.
- Estado operativo (`ACTIVE`, `UNDER_MAINTENANCE`, `CLOSED`).
- Filtros por categoría, estado, facultad, nombre o código.
- Hasta 3 imágenes por laboratorio.

### Gestión de Horarios y Sesiones

- Horarios base por periodo académico, con validación de conflictos de laboratorio y de docente.
- Generación automática de sesiones a partir de los horarios base (todos o una selección).
- Registro de sesiones manuales.
- Cambio de estado de sesión (`SCHEDULED`, `IN_PROGRESS`, `FINISHED`, `CANCELLED`) y cancelación.
- Registro de asistencia docente por sesión.

### Gestión de Inventario

- Puestos de trabajo por laboratorio (fila, columna, estado).
- Categorías de equipo, clasificadas por tipo (`COMPUTER`, `NETWORK_DEVICE`, `PERIPHERAL`, `INDUSTRIAL_MACHINERY`, `MEDICAL_DEVICE`, `OTHER`).
- Equipos asociados a un laboratorio y, opcionalmente, a un puesto de trabajo.
- Software instalado, restringido a equipos de categoría `COMPUTER`.

### Gestión de Incidencias

- Catálogo abierto y administrable de tipos de incidencia (no limitado a un área tecnológica).
- Incidencias asociadas obligatoriamente a un laboratorio y, opcionalmente, a un equipo o puesto de trabajo del mismo laboratorio.
- Severidad (`MINOR`, `MAJOR`, `CRITICAL`) y prioridad (`LOW`, `MEDIUM`, `HIGH`, `CRITICAL`).
- Máquina de estados `OPEN → IN_PROGRESS → RESOLVED → CLOSED`, con solución obligatoria para resolver.
- Hasta 3 imágenes de evidencia por incidencia.

### Dashboard y Pantalla Pública

Indicadores operativos, para usuarios autenticados:

- Resumen general: laboratorios por estado, sesiones de hoy, laboratorios libres/ocupados.
- Ocupación actual por laboratorio (sesión en curso, porcentaje de ocupación).
- Sesiones del día.
- Métricas históricas de ocupación (generales, por laboratorio, por carrera), con filtro por rango de fechas.
- Vista 2D de distribución de un laboratorio (puestos de trabajo y equipos).

Pantalla pública / kiosko (`/api/v1/public/**`, sin autenticación, solo lectura):

- Estado de todos los laboratorios, con sesión actual/próxima y resumen de inventario e incidencias.
- Sesiones de hoy con nombres de materia y docente resueltos.
- Inventario completo (puestos y equipos) por laboratorio.
- Incidencias activas (`OPEN`, `IN_PROGRESS`) por laboratorio.

---

## Seguridad

Autenticación mediante Spring Security + JWT. Roles implementados:

- **`ADMIN`** — acceso completo a la gestión del sistema.
- **`TEACHER`** — rol de registro público, para docentes.

El único endpoint de lectura sin autenticación es `/api/v1/public/**` (pantalla pública/kiosko de laboratorios); todo lo demás requiere JWT válido.

---

## Estructura del repositorio

```text
SIGLA-Backend/
├── backend/            # API REST en Java + Spring Boot (arquitectura hexagonal, monolito modular)
│   ├── src/
│   ├── pom.xml
│   ├── Dockerfile
│   └── README.md       # Documentación técnica del backend
│
├── frontend/            # SPA en React + Vite + Tailwind CSS
│   ├── src/
│   ├── package.json
│   ├── Dockerfile
│   └── README.md       # Documentación técnica del frontend
│
├── docs/                # Documentación de dominio, arquitectura y contratos
│   ├── backend/         # Arquitectura, dominio, reglas de negocio, contratos de API, requisitos
│   └── frontend/        # Documentación específica de frontend (reservado)
│
├── database/             # Migraciones y datos semilla
│   ├── backups/
│   └── seed/
│
├── infra/                # Infraestructura por ambiente
│   ├── docker/           # docker-compose.dev.yml, docker-compose.qa.yml, .env.example
│   └── scripts/
│
└── nginx/                # Reverse proxy
    └── nginx.conf
```

## Documentación

- [`backend/README.md`](backend/README.md) — cómo correr, compilar y probar el backend.
- [`frontend/README.md`](frontend/README.md) — cómo correr el frontend (con mock API o contra el backend real).
- [`docs/backend/`](docs/backend/) — arquitectura, modelo de dominio, reglas de negocio, modelo de base de datos, contratos de API (`api-contracts.md`), requisitos funcionales y no funcionales, lenguaje ubicuo.
- [`docs/frontend/`](docs/frontend/) — reservado para documentación propia del frontend.

## Levantar el proyecto completo con Docker

La orquestación vive en `infra/docker/`, con configuración externalizada vía variables de entorno para diferenciar ambientes (`dev`, `qa`, ...):

```bash
docker compose -p sigla -f infra/docker/docker-compose.dev.yml --env-file infra/docker/.env.example up -d --build
```

Levanta `postgres`, `backend` (puerto 8080), `seed` (carga datos semilla), `frontend` y `nginx` (puerto 80).

## Desarrollo local sin Docker

Ver las instrucciones específicas en [`backend/README.md`](backend/README.md) (Java 21, Maven, PostgreSQL) y [`frontend/README.md`](frontend/README.md) (Node/pnpm, incluye un mock API en memoria para trabajar sin backend real).

---

## Estado del Proyecto

Los siete módulos del backend (`auth`, `academic`, `laboratory`, `scheduling`, `inventory`, `incident`, `dashboard`) están implementados, junto con la pantalla pública sin autenticación. Pendiente:

- Verificación en runtime de las migraciones de base de datos contra PostgreSQL en el entorno objetivo.
- Cobertura de pruebas automatizadas (actualmente mínima).
- Módulos futuros fuera del alcance del MVP: Inteligencia Artificial y Model Context Protocol (MCP) — ver [`docs/backend/functional-requirements.md`](docs/backend/functional-requirements.md), sección "Evolución Futura".
