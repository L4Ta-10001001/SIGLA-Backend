# Modelo de Base de Datos SIGLA

## 1. Descripcion del Documento

El presente documento describe el modelo de datos del Sistema Integral de Gestion de Laboratorios Academicos (SIGLA).

Su proposito es definir las entidades que conforman el sistema, sus atributos, relaciones, restricciones de integridad y reglas generales de persistencia. Este modelo constituye la base para la implementacion de la base de datos PostgreSQL utilizada durante el desarrollo del Producto Minimo Viable (MVP).

Ademas, el documento incorpora las entidades previstas para futuras fases del proyecto, permitiendo que la arquitectura de datos pueda evolucionar sin requerir cambios estructurales significativos.

## 2. Objetivos

El modelo de base de datos tiene como objetivos:

- Representar el dominio del negocio mediante entidades relacionales.
- Garantizar la integridad de la informacion mediante claves primarias y foraneas.
- Reducir la redundancia de datos.
- Facilitar la evolucion del sistema.
- Servir como referencia para la implementacion mediante JPA y PostgreSQL.

## 3. Modelo Conceptual

El dominio del sistema se encuentra organizado en los siguientes contextos:

- Autenticacion.
- Gestion Academica.
- Gestion de Laboratorios.
- Gestion de Horarios.
- Gestion de Sesiones.
- Gestion de Inventario.
- Gestion de Incidencias.

Los modulos de Inteligencia Artificial y MCP permanecen definidos para futuras fases.

## 4. Convencion de Traduccion Tecnica

La documentacion del modelo de datos se mantiene en espanol para conservar claridad con el negocio. La implementacion tecnica se realizara en ingles para nombres de entidades JPA, tablas, columnas, repositorios, migraciones y componentes relacionados con persistencia.

Esta tabla sirve como referencia para mantener consistencia entre el modelo documentado y la implementacion futura:

| Termino en espanol | Nombre tecnico en ingles | Tabla sugerida |
| --- | --- | --- |
| Usuario | User | users |
| Administrador | Administrator | users |
| Docente | Teacher | users |
| Facultad | Faculty | faculties |
| Carrera | AcademicProgram | academic_programs |
| Materia | Subject | subjects |
| Docente_Materia | TeacherSubject | teacher_subjects |
| Periodo Academico | AcademicPeriod | academic_periods |
| Laboratorio | Laboratory | laboratories |
| Edificio | Building | buildings |
| Horario Base | BaseSchedule | base_schedules |
| Sesion | Session | sessions |
| Asistencia Docente | TeacherAttendance | teacher_attendance |
| Puesto | Workstation | workstations |
| Equipo | Equipment | equipment |
| Software Instalado | InstalledSoftware | installed_software |
| Tipo de Incidencia | IncidentType | incident_types |
| Incidencia | Incident | incidents |
| Recomendacion Laboratorio | LaboratoryRecommendation | laboratory_recommendations |
| Analisis Ocupacion | OccupancyAnalysis | occupancy_analyses |
| Consulta IA | AiQuery | ai_queries |

Para columnas se utilizara `snake_case` en base de datos y `camelCase` en Java. Ejemplo: `fecha_inicio` en PostgreSQL y `startDate` en Java cuando se use traduccion completa.

### Traduccion de Atributos y Columnas

| Atributo en espanol | Atributo Java en ingles | Columna PostgreSQL sugerida |
| --- | --- | --- |
| id | id | id |
| nombre | name | name |
| apellido | lastName | last_name |
| correo | email | email |
| password | password | password |
| contrasena | password | password |
| role | role | role |
| rol | role | role |
| enabled | enabled | enabled |
| activo | active | active |
| estado | status | status |
| createdAt | createdAt | created_at |
| updatedAt | updatedAt | updated_at |
| creadoEn | createdAt | created_at |
| actualizadoEn | updatedAt | updated_at |
| facultadId | facultyId | faculty_id |
| carreraId | academicProgramId | academic_program_id |
| materiaId | subjectId | subject_id |
| usuarioId | userId | user_id |
| docenteId | teacherId | teacher_id |
| periodoAcademicoId | academicPeriodId | academic_period_id |
| laboratorioId | laboratoryId | laboratory_id |
| horarioBaseId | baseScheduleId | base_schedule_id |
| puestoId | workstationId | workstation_id |
| equipoId | equipmentId | equipment_id |
| laboratorioOrigenId | sourceLaboratoryId | source_laboratory_id |
| laboratorioSugeridoId | suggestedLaboratoryId | suggested_laboratory_id |
| fechaInicio | startDate | start_date |
| fechaFin | endDate | end_date |
| fecha | date | date |
| fechaGeneracion | generatedAt | generated_at |
| fechaAnalisis | analyzedAt | analyzed_at |
| diaSemana | dayOfWeek | day_of_week |
| horaInicio | startTime | start_time |
| horaFin | endTime | end_time |
| codigo | code | code |
| categoria | category | category |
| capacidadMaxima | maxCapacity | max_capacity |
| semestre | semester | semester |
| fila | rowNumber | row_number |
| columna | columnNumber | column_number |
| version | version | version |
| descripcion | description | description |
| categoria | category | category |
| prioridad | priority | priority |
| solucion | solution | solution |
| motivo | reason | reason |
| pregunta | question | question |
| respuesta | answer | answer |
| estudiantesRegistrados | registeredStudentCount | registered_student_count |
| estudiantesAsistentes | attendedStudentCount | attended_student_count |
| asistenciaDocente | teacherAttendance | teacher_attendance |
| porcentajeOcupacion | occupancyPercentage | occupancy_percentage |
| tipoAnalisis | analysisType | analysis_type |

Los valores de enumeraciones podran mantenerse en ingles o espanol tecnico segun se defina antes de la implementacion, pero deberan ser consistentes en todo el backend y en las migraciones.

## 5. Diagrama General del Modelo Relacional

```mermaid
erDiagram
    USUARIO {
        UUID id PK
        string nombre
        string apellido
        string correo UK
        string password
        string role "ADMIN | DOCENTE"
        boolean enabled
        timestamp created_at
        timestamp updated_at
    }

    FACULTAD {
        UUID id PK
        string nombre UK
        timestamp created_at
        timestamp updated_at
    }

    CARRERA {
        UUID id PK
        UUID facultad_id FK
        string nombre
        timestamp created_at
        timestamp updated_at
    }

    MATERIA {
        UUID id PK
        UUID carrera_id FK
        string nombre
        string semestre "1 - 12"
        timestamp created_at
        timestamp updated_at
    }

    DOCENTE_MATERIA {
        UUID id PK
        UUID usuario_id FK
        UUID materia_id FK
        string estado "ACTIVO | INACTIVO"
        timestamp created_at
        timestamp updated_at
    }

    PERIODO_ACADEMICO {
        UUID id PK
        string nombre
        date fecha_inicio
        date fecha_fin
        string estado "ACTIVO | CERRADO"
        timestamp created_at
        timestamp updated_at
    }

    LABORATORIO {
        UUID id PK
        UUID facultad_id FK
        string codigo UK
        string nombre
        string tipo "COMPUTO | REDES | INDUSTRIAL | TEORICO | OTRO"
        int capacidad_maxima
        string estado "ACTIVO | EN_MANTENIMIENTO | CERRADO"
        UUID edificio_id FK "opcional"
        int piso "opcional"
        string referencia_ubicacion "opcional"
        timestamp created_at
        timestamp updated_at
    }

    EDIFICIO {
        UUID id PK
        string nombre UK
        string descripcion "opcional"
        int cantidad_pisos "opcional"
        timestamp created_at
        timestamp updated_at
    }

    HORARIO_BASE {
        UUID id PK
        UUID periodo_academico_id FK
        UUID docente_id FK
        UUID materia_id FK
        UUID laboratorio_id FK
        string dia_semana "LUNES | MARTES | MIERCOLES | JUEVES | VIERNES | SABADO"
        time hora_inicio
        time hora_fin
        int registered_student_count
        timestamp created_at
        timestamp updated_at
    }

    SESION {
        UUID id PK
        UUID horario_base_id FK "nullable"
        UUID docente_id FK
        UUID materia_id FK
        UUID laboratorio_id FK
        date fecha
        time hora_inicio
        time hora_fin
        int registered_student_count
        int attended_student_count
        string estado "PROGRAMADA | EN_CURSO | FINALIZADA | CANCELADA"
        string asistencia_docente "LLEGO | RETRASO | NO_LLEGO | NO_REGISTRADA"
        timestamp created_at
        timestamp updated_at
    }

    PUESTO {
        UUID id PK
        UUID laboratorio_id FK
        string codigo UK
        int fila
        int columna
        string estado "ACTIVO | INACTIVO | MANTENIMIENTO"
        timestamp created_at
        timestamp updated_at
    }

    EQUIPO {
        UUID id PK
        UUID laboratorio_id FK
        UUID puesto_id FK "nullable"
        string codigo UK
        string nombre
        string tipo "COMPUTO | REDES | IMPRESORA | OTRO"
        string estado "ACTIVO | INACTIVO | DANADO | EN_MANTENIMIENTO"
        timestamp created_at
        timestamp updated_at
    }

    SOFTWARE_INSTALADO {
        UUID id PK
        UUID equipo_id FK
        string nombre
        string version
        timestamp created_at
        timestamp updated_at
    }

    TIPO_INCIDENCIA {
        UUID id PK
        string nombre UK
        string descripcion
        timestamp created_at
        timestamp updated_at
    }

    INCIDENCIA {
        UUID id PK
        UUID laboratorio_id FK
        UUID equipo_id FK "nullable"
        UUID puesto_id FK "nullable"
        UUID tipo_id FK
        string codigo UK
        timestamp fecha
        text descripcion
        string categoria "MINOR | MAJOR | CRITICAL"
        string estado "OPEN | IN_PROGRESS | RESOLVED | CLOSED"
        string prioridad "LOW | MEDIUM | HIGH | CRITICAL"
        text solucion "nullable"
        timestamp created_at
        timestamp updated_at
    }

    RECOMENDACION_LABORATORIO {
        UUID id PK
        UUID laboratorio_origen_id FK
        UUID laboratorio_sugerido_id FK
        timestamp fecha_generacion
        text motivo
        string estado "PENDIENTE | ACEPTADA | RECHAZADA"
        timestamp created_at
        timestamp updated_at
    }

    ANALISIS_OCUPACION {
        UUID id PK
        UUID laboratorio_id FK
        timestamp fecha_analisis
        decimal porcentaje_ocupacion
        string tipo_analisis "DIARIO | SEMANAL | MENSUAL"
        timestamp created_at
        timestamp updated_at
    }

    CONSULTA_IA {
        UUID id PK
        UUID usuario_id FK
        timestamp fecha
        text pregunta
        text respuesta
        timestamp created_at
        timestamp updated_at
    }

    FACULTAD ||--o{ CARRERA : posee
    FACULTAD ||--o{ LABORATORIO : administra
    EDIFICIO ||--o{ LABORATORIO : ubica
    CARRERA ||--o{ MATERIA : contiene
    USUARIO ||--o{ DOCENTE_MATERIA : tiene
    MATERIA ||--o{ DOCENTE_MATERIA : asignada
    PERIODO_ACADEMICO ||--o{ HORARIO_BASE : planifica
    USUARIO ||--o{ HORARIO_BASE : imparte
    MATERIA ||--o{ HORARIO_BASE : corresponde
    LABORATORIO ||--o{ HORARIO_BASE : utiliza
    HORARIO_BASE ||--o{ SESION : genera
    USUARIO ||--o{ SESION : dicta
    MATERIA ||--o{ SESION : corresponde
    LABORATORIO ||--o{ SESION : utiliza
    LABORATORIO ||--o{ PUESTO : contiene
    LABORATORIO ||--o{ EQUIPO : posee
    PUESTO ||--o| EQUIPO : asigna
    EQUIPO ||--o{ SOFTWARE_INSTALADO : tiene
    LABORATORIO ||--o{ INCIDENCIA : registra
    EQUIPO ||--o{ INCIDENCIA : reporta
    PUESTO ||--o{ INCIDENCIA : reporta
    TIPO_INCIDENCIA ||--o{ INCIDENCIA : clasifica
    LABORATORIO ||--o{ RECOMENDACION_LABORATORIO : origen
    LABORATORIO ||--o{ RECOMENDACION_LABORATORIO : sugerido
    LABORATORIO ||--o{ ANALISIS_OCUPACION : analiza
    USUARIO ||--o{ CONSULTA_IA : realiza
```

## 6. Modelo de Autenticacion

### Entidad Usuario

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| nombre | VARCHAR | NOT NULL |
| apellido | VARCHAR | NOT NULL |
| correo | VARCHAR | UNIQUE, NOT NULL |
| password | VARCHAR | NOT NULL, HASH |
| role | ENUM / VARCHAR | ADMIN, DOCENTE |
| enabled | BOOLEAN | NOT NULL |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## 7. Modelo Academico

### Entidad Facultad

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| nombre | VARCHAR | UNIQUE opcional, NOT NULL |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### Entidad Carrera

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| facultad_id | UUID | FK a Facultad |
| nombre | VARCHAR | NOT NULL |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### Entidad Materia

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| carrera_id | UUID | FK a Carrera |
| nombre | VARCHAR | NOT NULL |
| semestre | ENUM / VARCHAR | NOT NULL, valores 1 a 12 |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### Entidad Docente_Materia

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| usuario_id | UUID | FK a Usuario con rol DOCENTE |
| materia_id | UUID | FK a Materia |
| estado | ENUM / VARCHAR | ACTIVO, INACTIVO |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

Restriccion adicional:

| Restriccion | Descripcion |
| --- | --- |
| UNIQUE(usuario_id, materia_id) | Evita duplicar la misma asignacion docente-materia. |

### Entidad Periodo_Academico

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| nombre | VARCHAR | NOT NULL |
| fecha_inicio | DATE | NOT NULL |
| fecha_fin | DATE | NOT NULL |
| estado | ENUM / VARCHAR | ACTIVO, CERRADO |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

Restriccion adicional:

| Restriccion | Descripcion |
| --- | --- |
| Indice unico parcial sobre estado = ACTIVO | Permite mantener un unico periodo academico activo. |

## 8. Modelo de Laboratorios

### Entidad Categoria_Laboratorio

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| nombre | VARCHAR | UNIQUE, NOT NULL |
| descripcion | VARCHAR | NOT NULL |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### Entidad Laboratorio

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| facultad_id | UUID | FK a Facultad, NOT NULL |
| categoria_id | UUID | FK a Categoria_Laboratorio, NOT NULL |
| codigo | VARCHAR | UNIQUE, NOT NULL |
| nombre | VARCHAR | NOT NULL |
| capacidad_maxima | INTEGER | NOT NULL, mayor que 0 |
| estado | ENUM / VARCHAR | ACTIVO, EN_MANTENIMIENTO, CERRADO |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## 9. Modelo de Horarios

### Entidad Horario_Base

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| periodo_academico_id | UUID | FK a Periodo_Academico |
| docente_id | UUID | FK a Usuario con rol DOCENTE |
| materia_id | UUID | FK a Materia |
| laboratorio_id | UUID | FK a Laboratorio |
| dia_semana | ENUM / VARCHAR | LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO |
| hora_inicio | TIME | NOT NULL |
| hora_fin | TIME | NOT NULL |
| registered_student_count | INTEGER | Mayor o igual a 0 |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

Restricciones principales:

| Restriccion | Descripcion |
| --- | --- |
| Sin solapamiento por docente | No deben existir horarios superpuestos para el mismo docente en el mismo periodo y dia. |
| Sin solapamiento por laboratorio | No deben existir horarios superpuestos para el mismo laboratorio en el mismo periodo y dia. |
| Validacion docente-materia | Para crear un horario base debe existir previamente la relacion entre el docente y la materia. |

## 10. Modelo de Sesiones

### Entidad Sesion

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| horario_base_id | UUID | FK a Horario_Base, NULLABLE |
| docente_id | UUID | FK a Usuario con rol DOCENTE |
| materia_id | UUID | FK a Materia |
| laboratorio_id | UUID | FK a Laboratorio |
| fecha | DATE | NOT NULL |
| hora_inicio | TIME | NOT NULL |
| hora_fin | TIME | NOT NULL |
| registered_student_count | INTEGER | Mayor o igual a 0 |
| attended_student_count | INTEGER | Mayor o igual a 0 |
| estado | ENUM / VARCHAR | PROGRAMADA, EN_CURSO, FINALIZADA, CANCELADA |
| asistencia_docente | ENUM / VARCHAR | LLEGO, RETRASO, NO_LLEGO, NO_REGISTRADA |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

Restriccion adicional:

| Restriccion | Descripcion |
| --- | --- |
| UNIQUE(base_schedule_id, fecha) cuando base_schedule_id no es NULL | Evita duplicar sesiones generadas desde el mismo horario base para una misma fecha. |

## 11. Modelo de Inventario

El inventario administra puestos de trabajo, categorias de equipo, equipos asociados a laboratorios y el software instalado en equipos cuya categoria soporte software.

### Entidad Puesto (`Workstation`)

Tabla fisica: `workstations`.

| Campo conceptual | Columna tecnica | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| laboratorio_id | laboratory_id | UUID | FK a `laboratories`, NOT NULL |
| codigo | code | VARCHAR(30) | UNIQUE, NOT NULL |
| fila | row_number | INTEGER | NOT NULL, mayor que 0 |
| columna | column_number | INTEGER | NOT NULL, mayor que 0 |
| estado | status | ENUM / VARCHAR | ACTIVE, INACTIVE, UNDER_MAINTENANCE |
| created_at | created_at | TIMESTAMP | NOT NULL |
| updated_at | updated_at | TIMESTAMP | NOT NULL |

Restricciones adicionales:

| Restriccion | Descripcion |
| --- | --- |
| UNIQUE(code) | Evita duplicar codigos de puestos de trabajo. |
| UNIQUE(laboratory_id, row_number, column_number) | Evita duplicar la misma posicion fisica dentro de un laboratorio. |

### Entidad Categoria_Equipo (`EquipmentCategory`)

Tabla fisica: `equipment_categories`.

| Campo conceptual | Columna tecnica | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| nombre | name | VARCHAR(100) | UNIQUE, NOT NULL |
| descripcion | description | VARCHAR(255) | NOT NULL |
| tipo | type | VARCHAR(30) | NOT NULL, CHECK IN ('COMPUTER', 'NETWORK_DEVICE', 'PERIPHERAL', 'INDUSTRIAL_MACHINERY', 'MEDICAL_DEVICE', 'OTHER') |
| soporta_software | supports_software | BOOLEAN | NOT NULL |
| created_at | created_at | TIMESTAMP | NOT NULL |
| updated_at | updated_at | TIMESTAMP | NOT NULL |

### Entidad Equipo (`Equipment`)

Tabla fisica: `equipment`.

| Campo conceptual | Columna tecnica | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| laboratorio_id | laboratory_id | UUID | FK a `laboratories`, NOT NULL |
| puesto_id | workstation_id | UUID | FK a `workstations`, NULLABLE |
| categoria_id | category_id | UUID | FK a `equipment_categories`, NOT NULL |
| codigo | code | VARCHAR(30) | UNIQUE, NOT NULL |
| nombre | name | VARCHAR(100) | NOT NULL |
| estado | status | ENUM / VARCHAR | ACTIVE, INACTIVE, DAMAGED, UNDER_MAINTENANCE |
| created_at | created_at | TIMESTAMP | NOT NULL |
| updated_at | updated_at | TIMESTAMP | NOT NULL |

Restricciones adicionales:

| Restriccion | Descripcion |
| --- | --- |
| UNIQUE(code) | Evita duplicar codigos de equipos. |
| UNIQUE(workstation_id) cuando workstation_id no es NULL | Garantiza que un puesto tenga como maximo un equipo asociado. |

### Entidad Software_Instalado (`InstalledSoftware`)

Tabla fisica: `installed_software`.

| Campo conceptual | Columna tecnica | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| equipo_id | equipment_id | UUID | FK a `equipment`, NOT NULL, ON DELETE CASCADE |
| nombre | name | VARCHAR(100) | NOT NULL |
| version | version | VARCHAR(50) | NOT NULL |
| created_at | created_at | TIMESTAMP | NOT NULL |
| updated_at | updated_at | TIMESTAMP | NOT NULL |

Restricciones adicionales:

| Restriccion | Descripcion |
| --- | --- |
| RN-033 | Solo puede registrarse software instalado para equipos cuya categoria tenga `supports_software = true`; se valida a nivel de aplicacion consultando `equipment_categories.supports_software`. |

## 12. Modelo de Incidencias

El modulo de incidencias administra un catalogo abierto de tipos de incidencia y las incidencias asociadas a laboratorios, equipos o puestos de trabajo.

### Entidad Tipo_Incidencia (`IncidentType`)

Tabla fisica: `incident_types`.

| Campo conceptual | Columna tecnica | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| nombre | name | VARCHAR(100) | UNIQUE, NOT NULL |
| descripcion | description | VARCHAR(255) | NOT NULL |
| created_at | created_at | TIMESTAMP | NOT NULL |
| updated_at | updated_at | TIMESTAMP | NOT NULL |

### Entidad Incidencia (`Incident`)

Tabla fisica: `incidents`.

| Campo conceptual | Columna tecnica | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| laboratorio_id | laboratory_id | UUID | FK a `laboratories`, NOT NULL, ON DELETE RESTRICT |
| equipo_id | equipment_id | UUID | FK a `equipment`, NULLABLE, ON DELETE SET NULL |
| puesto_id | workstation_id | UUID | FK a `workstations`, NULLABLE, ON DELETE SET NULL |
| tipo_id | type_id | UUID | FK a `incident_types`, NOT NULL, ON DELETE RESTRICT |
| codigo | code | VARCHAR(30) | UNIQUE, NOT NULL |
| fecha | incident_date | TIMESTAMP | NOT NULL |
| descripcion | description | VARCHAR(2000) | NOT NULL |
| categoria | severity | VARCHAR(20) | NOT NULL, CHECK IN (MINOR, MAJOR, CRITICAL) |
| prioridad | priority | VARCHAR(20) | NOT NULL, CHECK IN (LOW, MEDIUM, HIGH, CRITICAL) |
| estado | status | VARCHAR(20) | NOT NULL, CHECK IN (OPEN, IN_PROGRESS, RESOLVED, CLOSED) |
| solucion | solution | VARCHAR(2000) | NULLABLE |
| correo_institucional | institutional_email | VARCHAR(160) | NULLABLE. Obligatorio para reportes creados desde la pantalla publica; opcional en el flujo autenticado. |
| tipo_reporte | report_kind | VARCHAR(20) | NOT NULL, CHECK IN (INCIDENT, REQUEST), DEFAULT 'INCIDENT' |
| created_at | created_at | TIMESTAMP | NOT NULL |
| updated_at | updated_at | TIMESTAMP | NOT NULL |

Restricciones adicionales:

| Restriccion | Descripcion |
| --- | --- |
| RN-036 | El laboratorio es siempre obligatorio; equipo y puesto son opcionales y, si se indican, deben pertenecer al laboratorio de la incidencia. |
| RN-037 / RN-038 | Prioridad y estado deben tomar uno de los valores controlados definidos arriba. |
| Transicion de estado | `OPEN -> IN_PROGRESS -> RESOLVED -> CLOSED`, sin saltos ni retrocesos; `solution` es obligatorio para pasar a `RESOLVED`. Se valida a nivel de aplicacion. |
| RN-039 (diferida) | El historial de cambios de una incidencia queda pendiente para una iteracion posterior; no existe tabla de auditoria todavia. |
| RN-067 | Todo reporte creado desde la pantalla publica (`POST /api/v1/public/incidents`) debe incluir `institutional_email` con formato de correo valido. En el flujo autenticado el campo es opcional. |
| RN-068 | `report_kind` distingue si el reporte es una incidencia (`INCIDENT`, falla u dano) o una solicitud (`REQUEST`, pedido de apoyo/mantenimiento). Ambos comparten el mismo modelo y flujo de seguimiento (`incidents`), solo cambia la clasificacion. |

Migracion: `V19__add_report_kind_and_institutional_email_to_incidents.sql` agrega ambas columnas sobre la tabla `incidents` creada en `V15`.

## 13. Modelo de Imagenes

Las imagenes se almacenan en Supabase Storage. PostgreSQL conserva unicamente la metadata y la referencia publica o ruta de almacenamiento.

### Entidad User_Image

Tabla fisica: `user_images`.

| Campo fisico | Nombre tecnico en ingles | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| user_id | userId | UUID | FK a `users`, UNIQUE, NOT NULL |
| file_name | fileName | VARCHAR(255) | NOT NULL |
| content_type | contentType | VARCHAR(100) | `image/jpeg`, `image/png`, `image/webp` |
| size_bytes | sizeBytes | BIGINT | Mayor que 0 y menor o igual a 5 MB |
| storage_path | storagePath | VARCHAR(500) | Ruta en Supabase Storage |
| public_url | publicUrl | VARCHAR(1000) | URL publica o firmada |
| created_at | createdAt | TIMESTAMP | NOT NULL |

### Entidad Laboratory_Image

Tabla fisica: `laboratory_images`.

| Campo fisico | Nombre tecnico en ingles | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| laboratory_id | laboratoryId | UUID | FK a `laboratories`, NOT NULL |
| file_name | fileName | VARCHAR(255) | NOT NULL |
| content_type | contentType | VARCHAR(100) | `image/jpeg`, `image/png`, `image/webp` |
| size_bytes | sizeBytes | BIGINT | Mayor que 0 y menor o igual a 5 MB |
| storage_path | storagePath | VARCHAR(500) | Ruta en Supabase Storage |
| public_url | publicUrl | VARCHAR(1000) | URL publica o firmada |
| created_at | createdAt | TIMESTAMP | NOT NULL |
| is_cover | isCover | BOOLEAN | NOT NULL, DEFAULT FALSE. Como maximo una imagen por laboratorio puede ser portada (indice unico parcial `uk_laboratory_images_cover` sobre `laboratory_id` filtrado por `is_cover = TRUE`). |

Migracion: `V20__add_cover_flag_to_laboratory_images.sql` agrega `is_cover` sobre la tabla creada en `V16`.

### Entidad Incident_Image

Tabla fisica: `incident_images`.

| Campo fisico | Nombre tecnico en ingles | Tipo | Restriccion |
| --- | --- | --- | --- |
| id | id | UUID | PK |
| incident_id | incidentId | UUID | FK a `incidents`, NOT NULL |
| file_name | fileName | VARCHAR(255) | NOT NULL |
| content_type | contentType | VARCHAR(100) | `image/jpeg`, `image/png`, `image/webp` |
| size_bytes | sizeBytes | BIGINT | Mayor que 0 y menor o igual a 5 MB |
| storage_path | storagePath | VARCHAR(500) | Ruta en Supabase Storage |
| public_url | publicUrl | VARCHAR(1000) | URL publica o firmada |
| created_at | createdAt | TIMESTAMP | NOT NULL |

Restricciones adicionales:

| Restriccion | Descripcion |
| --- | --- |
| Maximo 1 imagen de usuario | Se garantiza con `UNIQUE(user_id)`. |
| Maximo 3 imagenes por laboratorio | Se valida en la capa de aplicacion. |
| Maximo 3 imagenes por incidencia | Se valida en la capa de aplicacion. |

## 14. Modelo de Inteligencia Artificial Futuro

### Entidad Recomendacion_Laboratorio

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| laboratorio_origen_id | UUID | FK a Laboratorio |
| laboratorio_sugerido_id | UUID | FK a Laboratorio |
| fecha_generacion | TIMESTAMP | NOT NULL |
| motivo | TEXT | NOT NULL |
| estado | ENUM / VARCHAR | PENDIENTE, ACEPTADA, RECHAZADA |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### Entidad Analisis_Ocupacion

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| laboratorio_id | UUID | FK a Laboratorio |
| fecha_analisis | TIMESTAMP | NOT NULL |
| porcentaje_ocupacion | DECIMAL | Valor entre 0 y 100 |
| tipo_analisis | ENUM / VARCHAR | DIARIO, SEMANAL, MENSUAL |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## 15. Modelo MCP Futuro

### Entidad Consulta_IA

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| usuario_id | UUID | FK a Usuario |
| fecha | TIMESTAMP | NOT NULL |
| pregunta | TEXT | NOT NULL |
| respuesta | TEXT | NOT NULL |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## 16. Restricciones de Integridad

La base de datos implementa las siguientes restricciones:

- UUID como clave primaria en todas las entidades.
- Integridad referencial mediante claves foraneas.
- Eliminacion restringida cuando existan dependencias.
- Correo institucional unico.
- Codigo de laboratorio unico.
- Todo laboratorio debe pertenecer administrativamente a una facultad existente.
- Relacion unica entre docente y materia.
- Un unico periodo academico activo.
- Validacion de horarios sin solapamientos.
- Persistencia de auditoria mediante campos `created_at` y `updated_at`.
- Uso de valores controlados para estados, roles y tipos.
- Metadata de imagenes persistida en PostgreSQL y binarios almacenados externamente en Supabase Storage.
- Separacion entre entidades implementadas y entidades futuras.

## 17. Modelo de Datos Futuro

Las siguientes entidades permanecen definidas para futuras fases del proyecto:

- Recomendacion_Laboratorio.
- Analisis_Ocupacion.
- Consulta_IA.

Estas entidades aun no forman parte de la implementacion actual, pero el modelo ha sido disenado para incorporarlas sin afectar la estructura principal de la base de datos.
