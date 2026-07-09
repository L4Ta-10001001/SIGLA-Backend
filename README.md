# SIGLA — Sistema de Gestión de Laboratorios Académicos (Monorepo)

![Java](https://img.shields.io/badge/Java-21-orange)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.x-green)
![React](https://img.shields.io/badge/React-18-blue)
![PostgreSQL](https://img.shields.io/badge/PostgreSQL-Database-blue)
![Docker](https://img.shields.io/badge/Docker-Containerization-2496ED)

## Descripción

**SIGLA (Sistema de Gestión de Laboratorios Académicos)** es una plataforma diseñada para administrar de forma centralizada la planificación académica, programación de sesiones, gestión de laboratorios, control de equipos e inventario, seguimiento de incidencias y monitoreo operativo en tiempo real.

El sistema busca optimizar la utilización de recursos académicos mediante una administración eficiente de laboratorios, horarios, infraestructura tecnológica y procesos operativos.

Este repositorio es un **monorepo** que contiene tanto el backend como el frontend de la solución:

- **`./sigla-backend/`** — Backend en Java + Spring Boot (arquitectura hexagonal, monolito modular)
- **`./frontend/`** — Frontend en React 18 + Vite 6 + Tailwind CSS v4

## Objetivos

- Centralizar la administración de laboratorios académicos.
- Optimizar la asignación de espacios y recursos.
- Facilitar la planificación de sesiones académicas.
- Mejorar el control de equipos e inventario.
- Gestionar incidencias y solicitudes de soporte.
- Proporcionar monitoreo operativo en tiempo real.
- Reducir conflictos de horarios y disponibilidad.
- Incrementar la trazabilidad de la infraestructura académica.

---

# Arquitectura

SIGLA sigue una arquitectura basada en:

El backend de SIGLA está diseñado siguiendo los principios de:

- Arquitectura Hexagonal (Ports & Adapters)
- Monolito Modular
- Domain Driven Design (DDD) Lite
- API REST

La arquitectura busca garantizar:

- Bajo acoplamiento
- Alta cohesión
- Escalabilidad
- Facilidad de mantenimiento
- Facilidad para pruebas unitarias e integración

---

# Tecnologías

## Backend (`./sigla-backend/`)

- Java 21
- Spring Boot 3
- Spring Security
- Spring Data JPA
- Hibernate
- Lombok
- MapStruct
- Maven
- Flyway (migraciones)
- PostgreSQL

## Frontend (`./frontend/`)

- React 18
- Vite 6
- Tailwind CSS v4
- React Router DOM v6
- Lucide React + Tabler Icons
- pnpm

## Infraestructura

- Docker
- Docker Compose (4 servicios: postgres, backend, seed, frontend)
- Nginx (reverse proxy)

---

# Módulos Principales

## Gestión Académica

Permite administrar la estructura académica institucional.

### Funcionalidades

- Gestión de periodos académicos.
- Administración de facultades.
- Administración de carreras.
- Gestión de materias.
- Gestión de docentes.
- Asignación docente ↔ materia.

---

## Gestión de Horarios y Sesiones

Permite planificar la utilización de laboratorios durante todo el periodo académico.

### Funcionalidades

- Creación de horarios base.
- Generación automática de sesiones.
- Asignación de laboratorios.
- Asignación de docentes.
- Gestión de cambios temporales.
- Gestión de cambios permanentes.
- Validación de conflictos.

---

## Gestión de Laboratorios

Administración de los espacios físicos.

### Funcionalidades

- Registro de laboratorios.
- Capacidad máxima.
- Disponibilidad.
- Estado operativo.
- Control de ocupación.
- Control de asistencia docente.

---

## Gestión de Equipos e Inventario

Control integral de infraestructura.

### Funcionalidades

- Registro de equipos.
- Registro de puestos.
- Asignación de equipos.
- Información técnica.
- Estados operativos.
- Control de mantenimiento.

---

## Gestión de Incidencias

Administración de problemas y solicitudes.

### Funcionalidades

- Registro de incidencias.
- Registro de solicitudes.
- Priorización.
- Seguimiento.
- Historial de acciones.
- Resolución de casos.

---

## Dashboard y Monitoreo

Visualización en tiempo real del estado operativo.

### Funcionalidades

- Ocupación de laboratorios.
- Disponibilidad.
- Estado de equipos.
- Estado de puestos.
- Incidencias activas.
- Indicadores operativos.

---

# Dashboards

## Control Center

Vista ejecutiva para monitoreo global del sistema.

Indicadores:

- Laboratorios activos.
- Ocupación global.
- Estudiantes en sesión.
- Incidencias abiertas.
- Equipos operativos.
- Puestos disponibles.

---

## Gestión de Laboratorios

Indicadores:

- Ocupación por laboratorio.
- Disponibilidad.
- Capacidad utilizada.
- Estado operativo.
- Mapa visual de laboratorios.

---

## Gestión de Horarios

Indicadores:

- Calendario académico.
- Carga docente.
- Uso de laboratorios.
- Conflictos detectados.

---

## Inventario y Equipos

Indicadores:

- Equipos operativos.
- Equipos en mantenimiento.
- Equipos fuera de servicio.
- Estado de puestos.
- Distribución de infraestructura.

---

## Incidencias y Soporte

Indicadores:

- Casos abiertos.
- Casos en proceso.
- Casos resueltos.
- Tiempo promedio de resolución.
- Incidencias por laboratorio.

---

## Vista Pública Operativa

Información destinada a estudiantes y docentes.

Indicadores:

- Estado de laboratorios.
- Horarios actuales.
- Disponibilidad.
- Ocupación.
- Estado docente.

---

# Seguridad

Roles previstos:

### Administrador

Acceso completo al sistema.

### Coordinador Académico

Gestión de horarios y planificación.

### Docente

Consulta y administración de sesiones asignadas.

### Soporte Técnico

Gestión de incidencias y equipos.

### Consulta Pública

Visualización operativa de laboratorios.

---

# Estructura del Monorepo

```text
SIGLA-Backend/
│
├── sigla-backend/              # Backend Spring Boot
│   ├── Dockerfile
│   ├── pom.xml
│   └── src/
│
├── frontend/                   # Frontend React + Vite
│   ├── Dockerfile
│   ├── package.json
│   ├── vite.config.js
│   ├── index.html
│   ├── src/
│   └── public/
│
├── database/                   # Migraciones y seeds
│   ├── backups/
│   └── seed/
│
├── docs/                       # Documentación del dominio
├── infra/                      # Infraestructura adicional
│   ├── docker/
│   └── scripts/
│
├── nginx/                      # Reverse proxy
│   └── nginx.conf
│
├── docker-compose.yml          # Orquestación de servicios
├── .gitignore
└── README.md
```

## Estructura de Módulos Backend

```text
src/main/java/com/sigla
│
├── auth
│
├── academic
│   ├── application
│   ├── domain
│   ├── infrastructure
│
├── scheduling
│   ├── application
│   ├── domain
│   ├── infrastructure
│
├── laboratory
│   ├── application
│   ├── domain
│   ├── infrastructure
│
├── inventory
│   ├── application
│   ├── domain
│   ├── infrastructure
│
├── incident
│   ├── application
│   ├── domain
│   ├── infrastructure
│
├── shared
│
└── configuration
```

---

# Instalación

## Requisitos

- Java 21+
- Maven 3.9+
- PostgreSQL 16+
- Docker
- Docker Compose

## Clonar repositorio

```bash
git clone <repository-url>
cd SIGLA-Backend
```

### Variables de entorno

```env

```

### Ejecutar aplicación

```bash
mvn clean install
mvn spring-boot:run
```

### Levantar servicios

```bash
docker compose up -d
```

---

# 📈 Roadmap

## Fase 1 — MVP

### Gestión Académica

- [ ] Periodos académicos
- [ ] Facultades
- [ ] Carreras
- [ ] Materias
- [ ] Docentes

### Gestión de Laboratorios

- [ ] Registro de laboratorios
- [ ] Estado de laboratorios
- [ ] Capacidad máxima
- [ ] Disponibilidad

### Gestión de Horarios

- [ ] Horario base
- [ ] Asignación de docentes
- [ ] Asignación de laboratorios

### Gestión de Sesiones

- [ ] Programación de sesiones
- [ ] Estados de sesión
- [ ] Total de estudiantes

---

## Fase 2 — Inventario e Infraestructura

### Puestos

- [ ] Registro de puestos
- [ ] Ubicación por filas y columnas
- [ ] Estados operativos

### Equipos

- [ ] Registro de equipos
- [ ] Asignación a laboratorios
- [ ] Asignación a puestos
- [ ] Información técnica

---

## Fase 3 — Operación y Monitoreo

### Incidencias

- [ ] Registro de incidencias
- [ ] Priorización
- [ ] Seguimiento
- [ ] Resolución

### Dashboard

- [ ] Indicadores operativos
- [ ] Estado de laboratorios
- [ ] Estado de equipos
- [ ] Ocupación

---

## Fase 4 — Visualización Avanzada

### Mapa Visual de Laboratorios

- [ ] Vista 2D de laboratorios
- [ ] Visualización de puestos
- [ ] Visualización de equipos
- [ ] Estados visuales en tiempo real

---

# Estado del Proyecto

Actualmente en fase de planificación y diseño de arquitectura.

---

```text
https://github.com/<>/SIGLA-Backend
```
