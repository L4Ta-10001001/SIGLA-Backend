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

Los modulos de Inventario, Incidencias, Inteligencia Artificial y MCP permanecen definidos para futuras fases.

## 4. Diagrama General del Modelo Relacional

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
        string codigo UK
        string nombre
        string tipo "COMPUTO | REDES | INDUSTRIAL | TEORICO | OTRO"
        int capacidad_maxima
        string estado "ACTIVO | EN_MANTENIMIENTO | CERRADO"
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
        int total_estudiantes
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

    INCIDENCIA {
        UUID id PK
        UUID laboratorio_id FK
        UUID equipo_id FK "nullable"
        UUID puesto_id FK "nullable"
        string codigo UK
        timestamp fecha
        text descripcion
        string tipo "HARDWARE | SOFTWARE | INFRAESTRUCTURA"
        string categoria "MENOR | MAYOR | CRITICA"
        string estado "ABIERTA | EN_PROCESO | RESUELTA | CERRADA"
        string prioridad "BAJA | MEDIA | ALTA | CRITICA"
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
    LABORATORIO ||--o{ RECOMENDACION_LABORATORIO : origen
    LABORATORIO ||--o{ RECOMENDACION_LABORATORIO : sugerido
    LABORATORIO ||--o{ ANALISIS_OCUPACION : analiza
    USUARIO ||--o{ CONSULTA_IA : realiza
```

## 5. Modelo de Autenticacion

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

## 6. Modelo Academico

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

## 7. Modelo de Laboratorios

### Entidad Laboratorio

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| codigo | VARCHAR | UNIQUE, NOT NULL |
| nombre | VARCHAR | NOT NULL |
| tipo | ENUM / VARCHAR | COMPUTO, REDES, INDUSTRIAL, TEORICO, OTRO |
| capacidad_maxima | INTEGER | NOT NULL, mayor que 0 |
| estado | ENUM / VARCHAR | ACTIVO, EN_MANTENIMIENTO, CERRADO |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## 8. Modelo de Horarios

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
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

Restricciones principales:

| Restriccion | Descripcion |
| --- | --- |
| Sin solapamiento por docente | No deben existir horarios superpuestos para el mismo docente en el mismo periodo y dia. |
| Sin solapamiento por laboratorio | No deben existir horarios superpuestos para el mismo laboratorio en el mismo periodo y dia. |
| Validacion docente-materia | Para crear un horario base debe existir previamente la relacion entre el docente y la materia. |

## 9. Modelo de Sesiones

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
| total_estudiantes | INTEGER | Mayor o igual a 0 |
| estado | ENUM / VARCHAR | PROGRAMADA, EN_CURSO, FINALIZADA, CANCELADA |
| asistencia_docente | ENUM / VARCHAR | LLEGO, RETRASO, NO_LLEGO, NO_REGISTRADA |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## 10. Modelo de Inventario Futuro

Estas entidades pertenecen a futuras fases del proyecto y no forman parte del MVP.

### Entidad Puesto

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| laboratorio_id | UUID | FK a Laboratorio |
| codigo | VARCHAR | UNIQUE, NOT NULL |
| fila | INTEGER | NOT NULL |
| columna | INTEGER | NOT NULL |
| estado | ENUM / VARCHAR | ACTIVO, INACTIVO, MANTENIMIENTO |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### Entidad Equipo

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| laboratorio_id | UUID | FK a Laboratorio |
| puesto_id | UUID | FK a Puesto, NULLABLE |
| codigo | VARCHAR | UNIQUE, NOT NULL |
| nombre | VARCHAR | NOT NULL |
| tipo | ENUM / VARCHAR | COMPUTO, REDES, IMPRESORA, OTRO |
| estado | ENUM / VARCHAR | ACTIVO, INACTIVO, DANADO, EN_MANTENIMIENTO |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

### Entidad Software_Instalado

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| equipo_id | UUID | FK a Equipo |
| nombre | VARCHAR | NOT NULL |
| version | VARCHAR | NOT NULL |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## 11. Modelo de Incidencias Futuro

### Entidad Incidencia

| Campo | Tipo | Restriccion |
| --- | --- | --- |
| id | UUID | PK |
| laboratorio_id | UUID | FK a Laboratorio |
| equipo_id | UUID | FK a Equipo, NULLABLE |
| puesto_id | UUID | FK a Puesto, NULLABLE |
| codigo | VARCHAR | UNIQUE, NOT NULL |
| fecha | TIMESTAMP | NOT NULL |
| descripcion | TEXT | NOT NULL |
| tipo | ENUM / VARCHAR | HARDWARE, SOFTWARE, INFRAESTRUCTURA |
| categoria | ENUM / VARCHAR | MENOR, MAYOR, CRITICA |
| estado | ENUM / VARCHAR | ABIERTA, EN_PROCESO, RESUELTA, CERRADA |
| prioridad | ENUM / VARCHAR | BAJA, MEDIA, ALTA, CRITICA |
| solucion | TEXT | NULLABLE |
| created_at | TIMESTAMP | NOT NULL |
| updated_at | TIMESTAMP | NOT NULL |

## 12. Modelo de Inteligencia Artificial Futuro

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

## 13. Modelo MCP Futuro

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

## 14. Restricciones de Integridad

La base de datos implementa las siguientes restricciones:

- UUID como clave primaria en todas las entidades.
- Integridad referencial mediante claves foraneas.
- Eliminacion restringida cuando existan dependencias.
- Correo institucional unico.
- Codigo de laboratorio unico.
- Relacion unica entre docente y materia.
- Un unico periodo academico activo.
- Validacion de horarios sin solapamientos.
- Persistencia de auditoria mediante campos `created_at` y `updated_at`.
- Uso de valores controlados para estados, roles y tipos.
- Separacion entre entidades del MVP y entidades futuras.

## 15. Modelo de Datos Futuro

Las siguientes entidades permanecen definidas para futuras fases del proyecto:

- Puesto.
- Equipo.
- Software_Instalado.
- Incidencia.
- Recomendacion_Laboratorio.
- Analisis_Ocupacion.
- Consulta_IA.

Estas entidades no forman parte del Producto Minimo Viable, pero el modelo ha sido disenado para incorporarlas sin afectar la estructura principal de la base de datos.
