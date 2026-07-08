# Diseno del Dominio SIGLA

## 1. Descripcion del Documento

El presente documento define una propuesta inicial de Agregados, Entidades, Value Objects, Enumeraciones, Servicios de Dominio y Repositorios para el Sistema Integral de Gestion de Laboratorios Academicos (SIGLA).

Su proposito es servir como base de diseno para la implementacion del dominio bajo los principios de Domain-Driven Design (DDD) y Arquitectura Hexagonal.

Este documento no representa una implementacion obligatoria ni definitiva. La estructura aqui propuesta podra ser ajustada por el desarrollador durante la implementacion, siempre que se mantengan los principios de separacion de responsabilidades, bajo acoplamiento, consistencia del dominio y alineacion con los requerimientos funcionales del proyecto.

Cuando sea necesario, el desarrollador podra crear archivos, clases, interfaces, servicios, mappers, excepciones o value objects adicionales para mantener una implementacion clara, mantenible y coherente con la arquitectura definida.

## 2. Objetivo

Definir una guia inicial para organizar el modelo de dominio de SIGLA, identificando:

- Agregados principales.
- Aggregate Roots.
- Entidades internas.
- Value Objects.
- Enumeraciones.
- Servicios de dominio.
- Repositorios del dominio.
- Reglas generales de implementacion.

## 3. Convencion Espanol-Ingles

La documentacion del dominio se mantiene en espanol. La implementacion tecnica se realizara en ingles para clases, interfaces, paquetes, metodos y archivos Java.

| Concepto en espanol | Nombre tecnico en ingles | Uso sugerido |
| --- | --- | --- |
| Usuario | User | Aggregate Root en `auth`. |
| CorreoInstitucional | InstitutionalEmail | Value Object. |
| PasswordHash | PasswordHash | Value Object. |
| RolUsuario | UserRole | Enum. |
| Facultad | Faculty | Aggregate Root o entidad del contexto `academic`. |
| Carrera | AcademicProgram | Entidad o agregado academico. |
| Materia | Subject | Entidad o agregado academico. |
| PeriodoAcademico | AcademicPeriod | Aggregate Root. |
| DocenteMateria | TeacherSubject | Aggregate Root de asignacion. |
| NombreFacultad | FacultyName | Value Object. |
| NombreCarrera | AcademicProgramName | Value Object. |
| NombreMateria | SubjectName | Value Object. |
| Semestre | Semester | Value Object o enum. |
| RangoFechasAcademico | AcademicDateRange | Value Object. |
| Laboratorio | Laboratory | Aggregate Root en `laboratory`. |
| CodigoLaboratorio | LaboratoryCode | Value Object. |
| NombreLaboratorio | LaboratoryName | Value Object. |
| CapacidadMaxima | MaxCapacity | Value Object. |
| CategoriaLaboratorio | LaboratoryCategory | Aggregate Root en `laboratory`. |
| NombreCategoriaLaboratorio | LaboratoryCategoryName | Value Object. |
| DescripcionCategoriaLaboratorio | LaboratoryCategoryDescription | Value Object. |
| EstadoLaboratorio | LaboratoryStatus | Enum. |
| HorarioBase | BaseSchedule | Aggregate Root en `scheduling`. |
| Sesion | Session | Aggregate Root en `scheduling`. |
| FranjaHoraria | TimeSlot | Value Object. |
| DiaSemana | DayOfWeek | Enum o Value Object. |
| FechaSesion | SessionDate | Value Object. |
| EstudiantesRegistrados | StudentCount | Value Object. |
| EstudiantesAsistentes | StudentCount | Value Object. |
| EstadoSesion | SessionStatus | Enum. |
| AsistenciaDocente | TeacherAttendance | Enum. |
| DashboardOperativo | OperationalDashboard | Modelo de lectura. |
| OcupacionLaboratorio | LaboratoryOccupancy | Value Object. |
| IndicadorDashboard | DashboardIndicator | Value Object. |
| Puesto | Workstation | Aggregate Root en `inventory`. |
| CodigoPuesto | WorkstationCode | Value Object. |
| PosicionPuesto | WorkstationPosition | Value Object. |
| EstadoPuesto | WorkstationStatus | Enum. |
| CategoriaEquipo | EquipmentCategory | Aggregate Root en `inventory`. |
| NombreCategoriaEquipo | EquipmentCategoryName | Value Object. |
| DescripcionCategoriaEquipo | EquipmentCategoryDescription | Value Object. |
| Equipo | Equipment | Aggregate Root en `inventory`. |
| CodigoEquipo | EquipmentCode | Value Object. |
| NombreEquipo | EquipmentName | Value Object. |
| EstadoEquipo | EquipmentStatus | Enum. |

Los nombres de repositorios deberan seguir el formato `NombreAggregateRepository`, por ejemplo `UserRepository`, `AcademicPeriodRepository` o `BaseScheduleRepository`.

## 4. Consideraciones Generales

La implementacion debera considerar los siguientes principios:

- El dominio no debe depender de Spring, JPA, Hibernate ni frameworks externos.
- Las entidades del dominio deben contener comportamiento, no solo atributos.
- Los Value Objects deben representar conceptos sin identidad propia.
- Los agregados deben proteger sus invariantes internas.
- Los repositorios deben definirse como interfaces dentro del dominio o application.
- La infraestructura implementara los repositorios mediante adaptadores.
- Las entidades JPA podran existir separadas de las entidades de dominio.
- El uso de DTOs debera limitarse a la capa de aplicacion o infraestructura.
- La estructura final podra variar segun criterio del desarrollador.

## 5. Agregados Propuestos por Bounded Context

### 5.1 Bounded Context: auth

### Agregado: Usuario (`User`)

| Elemento | Descripcion |
| --- | --- |
| Aggregate Root | Usuario (`User`) |
| Entidades internas | No aplica inicialmente |
| Value Objects | CorreoInstitucional (`InstitutionalEmail`), PasswordHash (`PasswordHash`) |
| Enumeraciones | RolUsuario (`UserRole`) |
| Repositorio | UsuarioRepository (`UserRepository`) |

Responsabilidad del agregado:

El agregado Usuario representa la identidad de una persona registrada en el sistema y controla su acceso mediante rol y estado.

Invariantes:

- El correo institucional no debe estar vacio.
- El correo debe tener formato valido.
- El password debe almacenarse hasheado.
- El usuario debe tener un rol valido.
- Un usuario inactivo no debe autenticarse.

Posible estructura:

```text
auth/
`-- domain/
    +-- model/
    |   `-- User.java
    +-- valueobject/
    |   +-- InstitutionalEmail.java
    |   `-- PasswordHash.java
    +-- enums/
    |   `-- UserRole.java
    `-- repository/
        `-- UserRepository.java
```

### 5.2 Bounded Context: academic

### Agregado: Facultad (`Faculty`)

| Elemento | Descripcion |
| --- | --- |
| Aggregate Root | Facultad (`Faculty`) |
| Entidades internas | Carrera (`AcademicProgram`), Materia (`Subject`) |
| Value Objects | NombreFacultad (`FacultyName`), NombreCarrera (`AcademicProgramName`), NombreMateria (`SubjectName`), Semestre (`Semester`) |
| Enumeraciones | EstadoAsignacionDocenteMateria (`TeacherSubjectStatus`), EstadoPeriodoAcademico (`AcademicPeriodStatus`) |
| Repositorios | FacultyRepository, SubjectRepository, AcademicPeriodRepository, TeacherSubjectRepository |

Responsabilidad del agregado:

Representa la estructura academica institucional. Una facultad agrupa carreras y las carreras agrupan materias.

Invariantes:

- Una facultad debe tener nombre.
- Una carrera debe pertenecer a una facultad.
- Una materia debe pertenecer a una carrera.
- Una materia debe tener un semestre valido.
- No se debe eliminar una entidad academica si existen dependencias asociadas.

Observacion de implementacion:

Aunque conceptualmente Facultad puede agrupar Carrera y Materia, el desarrollador puede implementar Carrera y Materia como agregados independientes si esto simplifica consultas, mantenimiento y persistencia.

### Agregado: PeriodoAcademico (`AcademicPeriod`)

| Elemento | Descripcion |
| --- | --- |
| Aggregate Root | PeriodoAcademico (`AcademicPeriod`) |
| Entidades internas | No aplica inicialmente |
| Value Objects | RangoFechasAcademico (`AcademicDateRange`) |
| Enumeraciones | EstadoPeriodoAcademico (`AcademicPeriodStatus`) |
| Repositorio | PeriodoAcademicoRepository (`AcademicPeriodRepository`) |

Responsabilidad del agregado:

Representa el ciclo academico en el que se realiza la planificacion de horarios y sesiones.

Invariantes:

- La fecha de inicio debe ser anterior a la fecha de fin.
- Solo puede existir un periodo academico activo.
- Un periodo cerrado no debe modificarse para planificacion activa.

### Agregado: DocenteMateria (`TeacherSubject`)

| Elemento | Descripcion |
| --- | --- |
| Aggregate Root | DocenteMateria (`TeacherSubject`) |
| Entidades internas | No aplica inicialmente |
| Value Objects | UsuarioId (`UserId`), MateriaId (`SubjectId`) |
| Enumeraciones | EstadoAsignacionDocenteMateria (`TeacherSubjectStatus`) |
| Repositorio | DocenteMateriaRepository (`TeacherSubjectRepository`) |

Responsabilidad del agregado:

Representa la asignacion entre un docente y una materia, permitiendo validar que materias puede impartir un docente.

Invariantes:

- La relacion docente-materia no debe duplicarse.
- El usuario asociado debe corresponder a un docente.
- Una asignacion inactiva no debe utilizarse para crear horarios base.

### 5.3 Bounded Context: laboratory

### Agregado: Laboratorio (`Laboratory`)

| Elemento | Descripcion |
| --- | --- |
| Aggregate Root | Laboratorio (`Laboratory`) |
| Entidades internas | No aplica en MVP |
| Value Objects | CodigoLaboratorio (`LaboratoryCode`), NombreLaboratorio (`LaboratoryName`), CapacidadMaxima (`MaxCapacity`) |
| Enumeraciones | EstadoLaboratorio (`LaboratoryStatus`) |
| Repositorio | LaboratorioRepository (`LaboratoryRepository`) |

Responsabilidad del agregado:

Representa un espacio fisico utilizado para la ejecucion de sesiones academicas.

Invariantes:

- El codigo del laboratorio debe ser unico.
- La capacidad maxima debe ser mayor que cero.
- Solo un laboratorio activo puede ser utilizado para horarios o sesiones.
- Un laboratorio cerrado o en mantenimiento no debe asignarse a planificacion academica.

Posible estructura:

```text
laboratory/
`-- domain/
    +-- model/
    |   `-- Laboratory.java
    +-- valueobject/
    |   +-- LaboratoryCode.java
    |   `-- MaxCapacity.java
    +-- enums/
    |   +-- LaboratoryCategory.java
    |   `-- LaboratoryStatus.java
    `-- repository/
        `-- LaboratoryRepository.java
```

### 5.4 Bounded Context: scheduling

### Agregado: HorarioBase (`BaseSchedule`)

| Elemento | Descripcion |
| --- | --- |
| Aggregate Root | HorarioBase (`BaseSchedule`) |
| Entidades internas | No aplica inicialmente |
| Value Objects | FranjaHoraria (`TimeSlot`), DiaSemana (`DayOfWeek`), PeriodoAcademicoId (`AcademicPeriodId`), DocenteId (`TeacherId`), MateriaId (`SubjectId`), LaboratorioId (`LaboratoryId`) |
| Enumeraciones | DiaSemana (`DayOfWeek`) |
| Repositorio | HorarioBaseRepository (`BaseScheduleRepository`) |

Responsabilidad del agregado:

Representa la planificacion semanal recurrente de una clase durante un periodo academico.

Invariantes:

- Debe existir un periodo academico valido.
- Debe existir una relacion activa entre docente y materia.
- El laboratorio debe encontrarse activo.
- No debe existir conflicto de docente en la misma franja horaria.
- No debe existir conflicto de laboratorio en la misma franja horaria.
- La hora de inicio debe ser anterior a la hora de fin.

### Agregado: Sesion (`Session`)

| Elemento | Descripcion |
| --- | --- |
| Aggregate Root | Sesion (`Session`) |
| Entidades internas | No aplica inicialmente |
| Value Objects | FranjaHoraria (`TimeSlot`), FechaSesion (`SessionDate`), EstudiantesRegistrados (`StudentCount`), EstudiantesAsistentes (`StudentCount`), DocenteId (`TeacherId`), MateriaId (`SubjectId`), LaboratorioId (`LaboratoryId`) |
| Enumeraciones | EstadoSesion (`SessionStatus`), AsistenciaDocente (`TeacherAttendance`) |
| Repositorio | SesionRepository (`SessionRepository`) |

Responsabilidad del agregado:

Representa la ejecucion real de una clase en una fecha especifica.

Invariantes:

- Una sesion debe tener fecha valida.
- Una sesion debe tener docente, materia y laboratorio.
- La cantidad de estudiantes registrados y asistentes no puede ser negativa.
- Una sesion manual debe validar conflictos de docente y laboratorio.
- Una sesion puede originarse desde un horario base o ser creada manualmente.
- Una sesion conserva referencias propias a docente, materia y laboratorio para mantener trazabilidad historica.

Transiciones de estado recomendadas:

| Estado actual | Estado permitido |
| --- | --- |
| PROGRAMADA | EN_CURSO |
| PROGRAMADA | CANCELADA |
| EN_CURSO | FINALIZADA |

### 5.5 Bounded Context: dashboard

### Modelo de Lectura: DashboardOperativo (`OperationalDashboard`)

| Elemento | Descripcion |
| --- | --- |
| Aggregate Root | No aplica |
| Entidades internas | No aplica |
| Value Objects | OcupacionLaboratorio (`LaboratoryOccupancy`), IndicadorDashboard (`DashboardIndicator`), LayoutLaboratorio (`LaboratoryLayout`) |
| Enumeraciones | No aplica inicialmente |
| Repositorio | DashboardQueryRepository |

Responsabilidad:

Dashboard no representa un agregado transaccional, sino un modelo de lectura orientado a consultas.

Consideraciones:

- No debe modificar entidades de otros contextos.
- Debe consumir DTOs, proyecciones o modelos de lectura de `academic`, `laboratory`, `scheduling` e `inventory`.
- Puede utilizar consultas especializadas para construir indicadores.
- No debe contener reglas transaccionales del dominio.

## 6. Value Objects Propuestos

| Value Object | Nombre tecnico en ingles | Contexto | Descripcion |
| --- | --- | --- | --- |
| CorreoInstitucional | InstitutionalEmail | auth | Representa un correo valido del sistema. |
| PasswordHash | PasswordHash | auth | Representa una contrasena almacenada de forma segura. |
| NombreFacultad | FacultyName | academic | Representa el nombre de una facultad. |
| NombreCarrera | AcademicProgramName | academic | Representa el nombre de una carrera. |
| NombreMateria | SubjectName | academic | Representa el nombre de una materia. |
| Semestre | Semester | academic | Representa el semestre al que pertenece una materia. |
| RangoFechasAcademico | AcademicDateRange | academic | Representa el rango de fechas de un periodo academico. |
| CodigoLaboratorio | LaboratoryCode | laboratory | Representa el codigo unico de un laboratorio. |
| CapacidadMaxima | MaxCapacity | laboratory | Representa la capacidad maxima permitida. |
| FranjaHoraria | TimeSlot | scheduling | Representa una hora de inicio y una hora de fin. |
| FechaSesion | SessionDate | scheduling | Representa la fecha especifica de una sesion. |
| EstudiantesRegistrados | StudentCount | scheduling | Representa el numero planificado de estudiantes de un horario base o sesion. |
| EstudiantesAsistentes | StudentCount | scheduling | Representa el numero real de estudiantes presentes en una sesion. |
| OcupacionLaboratorio | LaboratoryOccupancy | dashboard | Representa el porcentaje de ocupacion de un laboratorio. |

## 7. Enumeraciones Propuestas

| Enumeracion | Nombre tecnico en ingles | Valores |
| --- | --- | --- |
| RolUsuario | UserRole | ADMIN, DOCENTE |
| EstadoPeriodoAcademico | AcademicPeriodStatus | ACTIVO, CERRADO |
| EstadoAsignacionDocenteMateria | TeacherSubjectStatus | ACTIVO, INACTIVO |
| Semestre | Semester | PRIMERO, SEGUNDO, TERCERO, CUARTO, QUINTO, SEXTO, SEPTIMO, OCTAVO, NOVENO, DECIMO |
| CategoriaLaboratorio | LaboratoryCategory | Clasificacion extensible del laboratorio |
| EstadoLaboratorio | LaboratoryStatus | ACTIVO, EN_MANTENIMIENTO, CERRADO |
| DiaSemana | DayOfWeek | LUNES, MARTES, MIERCOLES, JUEVES, VIERNES, SABADO |
| EstadoSesion | SessionStatus | PROGRAMADA, EN_CURSO, FINALIZADA, CANCELADA |
| AsistenciaDocente | TeacherAttendance | LLEGO, RETRASO, NO_LLEGO, NO_REGISTRADA |

## 8. Servicios de Dominio Propuestos

| Servicio de Dominio | Nombre tecnico en ingles | Contexto | Responsabilidad |
| --- | --- | --- | --- |
| ValidadorPeriodoActivo | ActiveAcademicPeriodValidator | academic | Verificar que solo exista un periodo academico activo. |
| ValidadorAsignacionDocenteMateria | TeacherSubjectAssignmentValidator | academic / scheduling | Verificar que el docente pueda impartir una materia. |
| ValidadorDisponibilidadLaboratorio | LaboratoryAvailabilityValidator | laboratory / scheduling | Verificar que un laboratorio pueda utilizarse. |
| ValidadorConflictoHorario | ScheduleConflictValidator | scheduling | Detectar solapamientos de docente o laboratorio. |
| GeneradorSesiones | SessionGenerator | scheduling | Crear sesiones a partir de horarios base. |
| CalculadorOcupacionLaboratorio | LaboratoryOccupancyCalculator | dashboard | Calcular la ocupacion actual de un laboratorio. |

## 9. Repositorios de Dominio Propuestos

| Repositorio | Nombre tecnico en ingles | Contexto | Responsabilidad |
| --- | --- | --- | --- |
| UsuarioRepository | UserRepository | auth | Persistencia y consulta de usuarios. |
| FacultadRepository | FacultyRepository | academic | Persistencia y consulta de facultades. |
| CarreraRepository | AcademicProgramRepository | academic | Persistencia y consulta de carreras. |
| MateriaRepository | SubjectRepository | academic | Persistencia y consulta de materias. |
| PeriodoAcademicoRepository | AcademicPeriodRepository | academic | Persistencia y consulta de periodos academicos. |
| DocenteMateriaRepository | TeacherSubjectRepository | academic | Persistencia y consulta de asignaciones docente-materia. |
| LaboratorioRepository | LaboratoryRepository | laboratory | Persistencia y consulta de laboratorios. |
| HorarioBaseRepository | BaseScheduleRepository | scheduling | Persistencia y consulta de horarios base. |
| SesionRepository | SessionRepository | scheduling | Persistencia y consulta de sesiones. |
| DashboardQueryRepository | DashboardQueryRepository | dashboard | Consultas de indicadores y modelos de lectura. |

## 10. Organizacion Recomendada por Modulo

La siguiente estructura es una guia inicial. El desarrollador podra ajustarla segun la complejidad de cada modulo.

```text
module/
+-- domain/
|   +-- model/
|   +-- valueobject/
|   +-- enums/
|   +-- service/
|   `-- repository/
|
+-- application/
|   +-- command/
|   +-- query/
|   +-- dto/
|   `-- usecase/
|
`-- infrastructure/
    +-- in/
    |   `-- web/
    `-- out/
        `-- persistence/
```

## 11. Criterios de Implementacion

La implementacion final podra variar, pero debera respetar los siguientes criterios:

- Mantener el dominio libre de dependencias tecnologicas.
- Evitar anotaciones de Spring o JPA en entidades de dominio puro.
- Utilizar Value Objects cuando representen conceptos importantes del negocio.
- No exponer entidades del dominio directamente en la API.
- Separar entidades JPA de entidades de dominio si se requiere mayor desacoplamiento.
- Centralizar reglas de negocio complejas dentro del dominio o servicios de dominio.
- Mantener los casos de uso en la capa application.
- Implementar adaptadores de persistencia dentro de infrastructure.
- Crear excepciones especificas cuando una regla de negocio sea incumplida.
- Ajustar la estructura cuando el costo de crear archivos adicionales supere el beneficio arquitectonico.

## 12. Notas

Este documento debe entenderse como una guia arquitectonica inicial para el desarrollo de SIGLA. No pretende imponer una estructura rigida ni limitar el criterio tecnico del desarrollador.

El equipo de desarrollo podra adaptar la implementacion, crear archivos adicionales, combinar estructuras simples o separar componentes cuando la complejidad del modulo lo justifique.

La prioridad sera mantener la coherencia del dominio, el bajo acoplamiento, la claridad del codigo y la alineacion con la Arquitectura Hexagonal definida para el proyecto.
