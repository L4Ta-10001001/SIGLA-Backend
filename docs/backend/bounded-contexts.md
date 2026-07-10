# Bounded Contexts SIGLA

## 1. Descripcion del Documento

El presente documento define los Bounded Contexts del Sistema Integral de Gestion de Laboratorios Academicos (SIGLA) y describe los patrones de mapeo de contexto utilizados para la interaccion entre los diferentes dominios funcionales del sistema.

SIGLA adopta un enfoque basado en Domain-Driven Design (DDD), implementando un Monolito Modular, donde cada modulo del backend representa un Bounded Context claramente delimitado.

Cada Bounded Context encapsula su propio modelo de dominio, reglas de negocio, casos de uso y mecanismos de persistencia, evitando dependencias innecesarias con otros modulos. Ademas, todos los modulos de dominio implementan internamente los principios de la Arquitectura Hexagonal (Ports and Adapters), separando las capas de Domain, Application e Infrastructure.

Este documento complementa el Modelo de Dominio y el Lenguaje Ubicuo, definiendo los limites funcionales de cada contexto y la forma en que se comunican entre si.

## 2. Convencion Espanol-Ingles

La documentacion de negocio se mantiene en espanol. La implementacion tecnica de los Bounded Contexts se realizara en ingles para paquetes, clases, interfaces, casos de uso, endpoints y componentes internos.

| Concepto en espanol            | Nombre tecnico en ingles | Paquete sugerido    |
| ------------------------------ | ------------------------ | ------------------- |
| Autenticacion                  | Auth                     | `auth`              |
| Gestion Academica              | Academic                 | `academic`          |
| Gestion de Laboratorios        | Laboratory               | `laboratory`        |
| Gestion de Horarios y Sesiones | Scheduling               | `scheduling`        |
| Dashboard                      | Dashboard                | `dashboard`         |
| Componentes Compartidos        | Shared                   | `shared`            |
| Inventario                     | Inventory                | `inventory`         |
| Incidencias                    | Incident                 | `incident`          |
| Inteligencia Artificial        | AI                       | `ai`                |
| Model Context Protocol         | MCP                      | `mcp`               |
| Horario Base                   | BaseSchedule             | `scheduling.domain` |
| Sesion                         | Session                  | `scheduling.domain` |
| Periodo Academico              | AcademicPeriod           | `academic.domain`   |
| Docente-Materia                | TeacherSubject           | `academic.domain`   |
| Laboratorio                    | Laboratory               | `laboratory.domain` |

Para paquetes se usara minuscula en ingles. Para clases Java se usara `PascalCase`. Para metodos, atributos y variables se usara `camelCase`.

## 3. Bounded Contexts del Sistema

| Bounded Context | Responsabilidad                                                                                                                                                                                                                                   |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `auth`          | Gestiona la autenticacion, autorizacion, usuarios, roles e imagen de perfil del sistema.                                                                                                                                                          |
| `academic`      | Gestiona la estructura academica institucional, incluyendo facultades, carreras, materias, periodos academicos y asignacion docente-materia.                                                                                                      |
| `laboratory`    | Gestiona los laboratorios, su facultad responsable, capacidad, clasificacion, imagenes, disponibilidad y estado operativo.                                                                                                                        |
| `scheduling`    | Gestiona la planificacion academica mediante horarios base y sesiones, incluyendo generacion automatica, validaciones y asistencia docente.                                                                                                       |
| `dashboard`     | Proporciona indicadores operativos, ocupacion actual, sesiones del dia, metricas historicas, vistas de layout y una pantalla publica sin autenticacion con el estado de los laboratorios, en modo solo lectura para apoyar la toma de decisiones. |
| `shared`        | Contiene componentes transversales reutilizables por los demas modulos, sin incorporar logica de negocio.                                                                                                                                         |
| `inventory`     | Gestiona puestos de trabajo, categorias de equipo, equipos, software instalado e inventario tecnologico.                                                                                                                                          |
| `incident`      | Gestiona tipos de incidencia, incidencias, imagenes de evidencia y su seguimiento sobre laboratorios, equipos y puestos de trabajo.                                                                                                               |
| `ai` (Futuro)   | Gestiona recomendaciones inteligentes, analisis y optimizacion de recursos.                                                                                                                                                                       |
| `mcp` (Futuro)  | Gestiona la interaccion mediante lenguaje natural utilizando Model Context Protocol.                                                                                                                                                              |

## 4. Definicion de los Bounded Contexts

### 4.1 auth

Objetivo:

Gestionar la identidad de los usuarios y controlar el acceso al sistema.

Modelo del dominio:

- Usuario.
- ImagenUsuario.

Responsabilidades:

- Autenticacion.
- Autorizacion.
- Gestion de usuarios.
- Gestion de roles.
- Generacion y validacion de JWT.
- Registro publico de usuarios con rol docente.
- Inicio de sesion contra usuarios persistidos.
- Gestion de imagen de perfil.

Dependencias:

- No depende de ningun otro contexto.

### 4.2 academic

Objetivo:

Representar la estructura academica institucional.

Modelo del dominio:

- Facultad.
- Carrera.
- Materia.
- PeriodoAcademico.
- DocenteMateria.

Responsabilidades:

- Gestion de facultades.
- Gestion de carreras.
- Gestion de materias.
- Gestion de periodos academicos.
- Asignacion de materias a docentes.

Dependencias:

- Consume unicamente la identidad del usuario proporcionada por `auth`.

### 4.3 laboratory

Objetivo:

Administrar los recursos fisicos utilizados para el desarrollo de las actividades academicas.

Modelo del dominio:

- Laboratorio.
- Edificio.
- ImagenLaboratorio.

Responsabilidades:

- Registro de laboratorios.
- Asociacion administrativa de laboratorios con facultades.
- Gestion de capacidad.
- Gestion de estados.
- Validacion de disponibilidad.
- Gestion de edificios y ubicacion fisica (edificio, piso, referencia) de los laboratorios.
- Gestion de imagenes del laboratorio.

Dependencias:

- Consume informacion de `academic` para validar la existencia de la facultad responsable del laboratorio.

### 4.4 scheduling

Objetivo:

Administrar la planificacion academica y la ejecucion de las sesiones.

Modelo del dominio:

- HorarioBase.
- Sesion.

Responsabilidades:

- Gestion de horarios base.
- Validacion de conflictos.
- Generacion automatica de sesiones.
- Gestion de sesiones manuales.
- Cambio de estado de sesiones.
- Registro de asistencia docente.

Dependencias:

- Consume informacion proveniente de `academic`.
- Consume informacion proveniente de `laboratory`.

### 4.5 dashboard

Objetivo:

Consolidar informacion operativa mediante consultas de solo lectura.

Modelo del dominio:

- DashboardSummary.
- DashboardOccupancyItem.
- DashboardMetrics.
- DashboardLayout.

Responsabilidades:

- Indicadores generales.
- Sesiones del dia.
- Ocupacion de laboratorios.
- Estado operativo de laboratorios.
- Metricas por laboratorio y por carrera.
- Vista 2D de laboratorios mediante puestos de trabajo.
- Filtros avanzados de consulta.
- Pantalla publica sin autenticacion (kiosko) con el estado de los laboratorios, sesion actual/proxima, resumen de inventario e incidencias.

Dependencias:

- Consume informacion de `academic`.
- Consume informacion de `laboratory`.
- Consume informacion de `scheduling`.
- Consume informacion de `inventory`.
- Consume informacion de `incident` (incidencias activas por laboratorio, mediante el use case existente del modulo).
- Consume informacion de `auth` (nombre e imagen del docente para la pantalla publica).
- No modifica informacion perteneciente a otros contextos.
- Es el unico contexto con endpoints sin autenticacion (`/api/v1/public/**`), como excepcion documentada a RNF-012, por tratarse de datos de solo lectura para una pantalla publica fisica.

### 4.6 shared

Objetivo:

Proporcionar componentes reutilizables para todos los modulos.

Contenido:

- Excepciones comunes.
- Enumeraciones compartidas.
- Configuracion.
- Seguridad.
- Utilidades.
- Objetos reutilizables.
- Validacion comun de imagenes.
- Adaptadores tecnicos de almacenamiento externo, como Supabase Storage.

El modulo `shared` no implementa reglas de negocio.

## 5. Context Map

```mermaid
flowchart LR
    AUTH[auth]
    ACADEMIC[academic]
    LAB[laboratory]
    SCHED[scheduling]
    INVENTORY[inventory]
    INCIDENT[incident]
    DASH[dashboard]
    SHARED[shared]

    AUTH --> ACADEMIC
    ACADEMIC --> LAB
    ACADEMIC --> SCHED
    LAB --> SCHED
    INVENTORY --> DASH
    INCIDENT --> DASH
    AUTH --> DASH
    ACADEMIC --> DASH
    LAB --> DASH
    SCHED --> DASH

    SHARED -.-> AUTH
    SHARED -.-> ACADEMIC
    SHARED -.-> LAB
    SHARED -.-> SCHED
    SHARED -.-> DASH
```

## 6. Patrones de Mapeo de Contexto

### 6.1 Shared Kernel

El patron Shared Kernel se implementa mediante el modulo `shared`, el cual contiene unicamente componentes reutilizables entre los distintos contextos.

Elementos compartidos:

- Enumeraciones.
- Excepciones.
- Configuracion.
- Seguridad.
- Utilidades.

El Shared Kernel debe mantenerse reducido para evitar acoplamientos innecesarios.

### 6.2 Customer / Supplier

Academic -> Scheduling:

| Rol      | Contexto     |
| -------- | ------------ |
| Supplier | `academic`   |
| Customer | `scheduling` |

`scheduling` utiliza la informacion academica para validar:

- Docentes.
- Materias.
- Periodos academicos.
- Relacion docente-materia.

Laboratory -> Scheduling:

| Rol      | Contexto     |
| -------- | ------------ |
| Supplier | `laboratory` |
| Customer | `scheduling` |

`scheduling` consulta:

- Disponibilidad.
- Estado.
- Capacidad de laboratorios.

Academic -> Laboratory:

| Rol      | Contexto     |
| -------- | ------------ |
| Supplier | `academic`   |
| Customer | `laboratory` |

`laboratory` consulta:

- Existencia de facultades.
- Facultad responsable asociada a un laboratorio.

### 6.3 Conformist

| Supplier | Customers                                            |
| -------- | ---------------------------------------------------- |
| `auth`   | `academic`, `laboratory`, `scheduling` y `dashboard` |

Todos los modulos utilizan el modelo de usuario definido por `auth`, evitando duplicar la logica de autenticacion.

### 6.4 Anti-Corruption Layer

El patron Anti-Corruption Layer (ACL) se aplica entre el contexto `dashboard` y los contextos de negocio.

`dashboard` consume exclusivamente:

- DTOs.
- Proyecciones.
- Modelos de lectura.
- Respuestas agregadas de `academic`, `laboratory`, `scheduling` e `inventory`.

De esta manera se evita depender directamente de las entidades del dominio.

## 7. Arquitectura Hexagonal por Bounded Context

Cada Bounded Context implementa internamente la Arquitectura Hexagonal.

Estructura general:

```text
module/
+-- domain/
+-- application/
`-- infrastructure/
```

Esta organizacion se aplica a los siguientes modulos:

- `auth`.
- `academic`.
- `laboratory`.
- `scheduling`.
- `dashboard`.
- `inventory`.
- `incident`.
- `ai` (Futuro).
- `mcp` (Futuro).

El modulo `shared` constituye una excepcion, ya que unicamente contiene componentes transversales reutilizables.

## 8. Decisiones Arquitectonicas

| Decision                                                | Justificacion                                                                                                                     |
| ------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| Cada modulo representa un Bounded Context.              | Facilita la separacion del dominio y mantiene una correspondencia directa entre el diseno estrategico y la implementacion fisica. |
| Cada Bounded Context implementa Arquitectura Hexagonal. | Garantiza un bajo acoplamiento entre la logica del dominio y los mecanismos externos.                                             |
| Scheduling integra HorarioBase y Sesion.                | Ambos conceptos pertenecen al mismo dominio de planificacion academica y comparten reglas de negocio.                             |
| Dashboard implementa un modelo de solo lectura.         | Evita que la logica de presentacion afecte el dominio transaccional.                                                              |
| Shared Kernel se mantiene reducido.                     | Disminuye el riesgo de dependencias innecesarias entre modulos y favorece la evolucion independiente de cada contexto.            |

## 9. Resumen

SIGLA implementa una arquitectura basada en Monolito Modular, donde cada modulo constituye un Bounded Context claramente definido. La comunicacion entre contextos se realiza mediante patrones de mapeo de contexto propios de Domain-Driven Design, mientras que cada modulo implementa internamente una Arquitectura Hexagonal para mantener desacopladas las reglas de negocio, los casos de uso y la infraestructura.

Esta organizacion proporciona una base solida para la evolucion futura del sistema, permitiendo incorporar nuevos modulos funcionales sin afectar significativamente la arquitectura existente.
