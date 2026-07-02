# Arquitectura de Software SIGLA

## 1. Descripcion del Documento

El presente documento describe la arquitectura de software del Sistema Integral de Gestion de Laboratorios Academicos (SIGLA).

Su proposito es definir la organizacion estructural del sistema, los estilos arquitectonicos adoptados, la distribucion de responsabilidades entre los diferentes modulos y las decisiones tecnicas que permiten construir una solucion mantenible, escalable y preparada para futuras ampliaciones.

Este documento constituye la guia principal para el desarrollo del backend y sirve como referencia para la implementacion, integracion y evolucion del sistema.

## 2. Objetivos Arquitectonicos

La arquitectura del proyecto busca cumplir los siguientes objetivos:

- Separar claramente las responsabilidades del sistema.
- Favorecer el bajo acoplamiento entre modulos.
- Mantener una alta cohesion dentro de cada dominio.
- Facilitar la mantenibilidad y evolucion del software.
- Permitir la incorporacion de nuevos modulos sin afectar los existentes.
- Favorecer la reutilizacion de componentes.
- Simplificar el despliegue mediante contenedores Docker.

## 3. Arquitectura General

SIGLA adopta una arquitectura basada en un Monolito Modular, donde cada dominio del negocio se implementa como un modulo independiente dentro de una unica aplicacion desplegable.

Cada modulo implementa internamente los principios de la Arquitectura Hexagonal, tambien conocida como Ports and Adapters, permitiendo desacoplar la logica de negocio de las tecnologias utilizadas para persistencia, comunicacion y presentacion.

Esta combinacion ofrece un equilibrio entre simplicidad operativa y una adecuada separacion de responsabilidades.

## 4. Justificacion Arquitectonica

La eleccion de un Monolito Modular con Arquitectura Hexagonal responde a las necesidades del proyecto academico y del Producto Minimo Viable (MVP).

Entre sus principales ventajas se encuentran:

- Una unica aplicacion para desplegar y administrar.
- Separacion clara de los dominios del negocio.
- Reduccion del acoplamiento entre componentes.
- Mayor facilidad para realizar pruebas.
- Independencia entre la logica de negocio y las tecnologias utilizadas.
- Preparacion para una futura evolucion hacia arquitecturas distribuidas si fuera necesario.

Asimismo, esta arquitectura facilita la incorporacion futura de modulos como:

- Inventario.
- Gestion de Incidencias.
- Dashboard Avanzado.
- Inteligencia Artificial.
- MCP (Model Context Protocol).

Estos modulos podran incorporarse sin requerir modificaciones significativas en los modulos existentes.

## 5. Estilo Arquitectonico

### 5.1 Monolito Modular

SIGLA se implementa como una unica aplicacion backend:

```text
SIGLA-BACKEND
```

Internamente el sistema se divide en modulos organizados por dominio del negocio.

### 5.2 Arquitectura Hexagonal

Cada modulo implementa la Arquitectura Hexagonal.

Su estructura general es:

```text
academic/
+-- application/
+-- domain/
`-- infrastructure/
```

Cada capa posee responsabilidades claramente definidas.

## 6. Organizacion de Dominios

```text
sigla-backend/
`-- src/main/java/com/sigla/
    +-- auth/
    +-- academic/
    +-- laboratory/
    +-- scheduling/
    +-- dashboard/
    +-- inventory/      (Futuro)
    +-- incident/       (Futuro)
    +-- ai/             (Futuro)
    +-- mcp/            (Futuro)
    `-- shared/
```

## 7. Descripcion de los Modulos

| Modulo | Responsabilidad |
| --- | --- |
| auth | Autenticacion y autorizacion. |
| academic | Gestion academica. |
| laboratory | Administracion de laboratorios y su facultad responsable. |
| scheduling | Gestion de horarios y sesiones. |
| dashboard | Indicadores operativos. |
| inventory | Gestion de inventario (Fase 2). |
| incident | Gestion de incidencias (Fase 3). |
| ai | Inteligencia Artificial (Fase 5). |
| mcp | Asistente Inteligente (Fase 6). |
| shared | Componentes transversales. |

## 8. Arquitectura Hexagonal

### 8.1 Domain Layer

Representa el nucleo del negocio.

Contiene exclusivamente logica de dominio, sin dependencias de frameworks.

Incluye:

- Entidades.
- Value Objects.
- Enumeraciones.
- Servicios de dominio.
- Eventos de dominio.
- Interfaces de repositorio (Ports).

### 8.2 Application Layer

Orquesta los casos de uso del sistema.

Coordina la ejecucion del dominio y define las operaciones disponibles para cada modulo.

Incluye:

- Casos de uso.
- DTO internos.
- Commands/Queries.
- Puertos de entrada.

Ejemplo:

```text
application/
+-- command/
+-- dto/
`-- usecase/
```

### 8.3 Infrastructure Layer

Implementa los adaptadores de entrada y salida.

Adaptadores de entrada:

- Controladores REST.
- Validaciones.
- DTO Request.
- DTO Response.

Ejemplo:

```text
infrastructure/
`-- in/
    `-- web/
```

Adaptadores de salida:

- Implementaciones de repositorios.
- Persistencia con JPA.
- PostgreSQL.
- Integraciones externas.
- Mappers.

Ejemplo:

```text
infrastructure/
`-- out/
    +-- persistence/
    `-- external/
```

## 9. Comunicacion entre Modulos

Los modulos se comunican mediante llamadas a los casos de uso expuestos por cada contexto.

No se permite el acceso directo a las capas de infraestructura de otros modulos.

Toda comunicacion debera realizarse respetando los limites definidos por cada dominio.

## 10. Componentes Compartidos

El modulo `shared` contiene funcionalidades reutilizables por todo el sistema.

Incluye:

- Configuracion.
- Seguridad.
- Excepciones.
- Utilidades.
- Enumeraciones compartidas.

## 11. Persistencia de Datos

La base de datos principal del sistema es PostgreSQL 17.

Principales entidades:

- usuarios.
- facultades.
- carreras.
- materias.
- docente_materia.
- periodos_academicos.
- laboratorios.
- horarios_base.
- sesiones.

## 12. Migraciones

El esquema de base de datos sera administrado mediante Flyway.

```text
resources/
`-- db/
    +-- migration/
    |   +-- V1__init_schema.sql
    |   +-- V2__auth.sql
    |   +-- V3__academic.sql
    |   +-- V4__laboratory.sql
    |   +-- V5__scheduling.sql
    |   `-- V6__sessions.sql
    `-- seed/
```

## 13. Seguridad

La autenticacion se implementa mediante Spring Security y JWT.

Roles definidos:

- `ADMINISTRADOR`.
- `DOCENTE` (Futuro).

La arquitectura permite incorporar nuevos roles sin modificar la logica del dominio.

## 14. Comunicacion Externa

La comunicacion entre el frontend y el backend se realiza mediante una API REST utilizando JSON.

Prefijo comun:

```text
/api/v1
```

## 15. Contenerizacion

El sistema se ejecutara mediante Docker.

Durante el MVP se utilizaran 3 contenedores:

- Frontend (React).
- Backend (Spring Boot).
- PostgreSQL.

La orquestacion se realizara mediante Docker Compose para los ambientes de desarrollo y produccion.

## 16. Estructura General del Repositorio

```text
sigla/
+-- .github/
+-- database/
+-- docs/
+-- infra/
|   +-- docker/
|   `-- scripts/
+-- sigla-backend/
+-- sigla-frontend/
+-- .gitignore
`-- README.md
```

## 17. Evolucion Arquitectonica

La arquitectura ha sido disenada para facilitar la incorporacion futura de nuevos modulos como Inventario, Incidencias, Dashboard Avanzado, Inteligencia Artificial y MCP, manteniendo la independencia entre dominios y respetando los principios de la Arquitectura Hexagonal y el Monolito Modular.
