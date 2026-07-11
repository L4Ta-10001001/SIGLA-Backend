# Modelo de Dominio SIGLA

## 1. Descripcion del Documento

El presente documento describe el modelo de dominio del Sistema Integral de Gestion de Laboratorios Academicos (SIGLA).

Su proposito es representar los principales conceptos del negocio, sus entidades, relaciones y responsabilidades dentro del sistema. Este modelo sirve como base para el diseno de la logica de negocio, la definicion de casos de uso, la estructura modular del backend y la posterior implementacion bajo los principios de Arquitectura Hexagonal.

Este documento no describe detalles fisicos de base de datos, contratos de API ni lenguaje ubicuo, ya que dichos elementos se documentan por separado.

## 2. Objetivo del Modelo de Dominio

El modelo de dominio tiene como objetivo identificar y organizar los elementos principales que participan en la gestion de laboratorios academicos.

A traves de este modelo se busca:

- Representar las entidades principales del sistema.
- Definir las relaciones entre los elementos del dominio.
- Separar las responsabilidades por areas funcionales.
- Facilitar la implementacion de reglas de negocio.
- Servir como referencia para el diseno de casos de uso y servicios de aplicacion.

## 3. Alcance del Modelo de Dominio

El modelo de dominio contempla las entidades necesarias para el Producto Minimo Viable (MVP) de SIGLA.

El MVP incluye:

- Autenticacion de usuarios.
- Gestion academica.
- Gestion de laboratorios.
- Gestion de horarios base.
- Gestion de sesiones academicas.
- Registro de asistencia docente.
- Consulta de indicadores operativos.

Tambien se incluyen entidades futuras para reflejar la vision evolutiva del sistema, pero estas no forman parte de la implementacion inicial.

## 4. Convencion de Traduccion Tecnica

La documentacion del dominio se mantiene en espanol para conservar claridad con el negocio. La implementacion tecnica del backend se realizara en ingles, utilizando nombres consistentes para paquetes, clases, metodos, DTOs, endpoints y tablas cuando corresponda.

Esta tabla sirve como referencia para evitar ambiguedades durante la implementacion:

| Termino en espanol | Nombre tecnico en ingles | Uso sugerido |
| --- | --- | --- |
| Usuario | User | Entidad de autenticacion y seguridad. |
| Administrador | Administrator | Rol administrativo del MVP. |
| Docente | Teacher | Usuario con rol docente. |
| Facultad | Faculty | Entidad academica superior. |
| Carrera | AcademicProgram | Programa academico asociado a una facultad. |
| Materia | Subject | Asignatura asociada a una carrera. |
| Docente_Materia | TeacherSubject | Asignacion entre docente y materia. |
| Periodo Academico | AcademicPeriod | Ciclo academico usado para planificacion. |
| Laboratorio | Laboratory | Espacio fisico academico. |
| Edificio | Building | Catalogo de edificios usado para ubicar fisicamente los laboratorios. |
| Horario Base | BaseSchedule | Plantilla semanal de planificacion. |
| Sesion | Session | Clase real ejecutada en una fecha especifica. |
| Asistencia Docente | TeacherAttendance | Registro de asistencia del docente en una sesion. |
| Puesto | Workstation | Puesto fisico dentro de un laboratorio. |
| Equipo | Equipment | Recurso tecnologico asociado a laboratorio o puesto. |
| Software Instalado | InstalledSoftware | Software registrado en un equipo. |
| Incidencia | Incident | Problema o solicitud operativa. |
| Recomendacion Laboratorio | LaboratoryRecommendation | Recomendacion generada para optimizacion. |
| Analisis Ocupacion | OccupancyAnalysis | Analisis historico o calculado de ocupacion. |
| Consulta IA | AiQuery | Consulta realizada al asistente inteligente. |
| Imagen de Usuario | UserImage | Metadata de la imagen de perfil de un usuario. |
| Imagen de Laboratorio | LaboratoryImage | Metadata de una imagen asociada a un laboratorio. |
| Imagen de Incidencia | IncidentImage | Metadata de una imagen de evidencia asociada a una incidencia. |

Los valores de enumeraciones podran mantenerse en ingles o espanol tecnico segun se defina antes de la implementacion, pero deberan ser consistentes en todo el backend.

## 5. Modelo de Dominio del MVP

### 5.1 Autenticacion

### Usuario

Representa a una persona registrada dentro del sistema.

En el MVP, el usuario principal es el administrador. Tambien se contempla el rol docente como parte del dominio academico, aunque no dispone de un modulo independiente de interaccion.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico del usuario. |
| nombre | Nombre del usuario. |
| apellido | Apellido del usuario. |
| correo | Correo institucional. |
| password | Contrasena hasheada. |
| role | Rol del usuario: ADMIN o DOCENTE. |
| enabled | Indica si el usuario esta activo o inactivo. |
| createdAt | Fecha de creacion del registro. |
| updatedAt | Fecha de ultima actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Usuario DOCENTE N:M Materia | Un docente puede estar asignado a varias materias y una materia puede ser impartida por varios docentes. |
| Usuario DOCENTE 1:N HorarioBase | Un docente puede tener varios horarios base asignados. |
| Usuario DOCENTE 1:N Sesion | Un docente puede estar asociado a varias sesiones academicas. |
| Usuario 1:0..1 ImagenUsuario | Un usuario puede tener opcionalmente una unica imagen de perfil. |

### ImagenUsuario (`UserImage`)

Representa la metadata de la imagen de perfil almacenada externamente en Supabase Storage.

| Atributo | Nombre tecnico en ingles | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico de la metadata. |
| usuarioId | userId | Usuario al que pertenece la imagen. |
| nombreArchivo | fileName | Nombre del archivo en almacenamiento. |
| tipoContenido | contentType | Tipo MIME permitido. |
| tamanoBytes | sizeBytes | Tamano del archivo en bytes. |
| rutaAlmacenamiento | storagePath | Ruta interna en Supabase Storage. |
| urlPublica | publicUrl | URL publica o firmada de consulta. |
| createdAt | createdAt | Fecha de registro de la metadata. |

## 6. Gestion Academica

### 6.1 Facultad

Representa una unidad academica superior dentro de la institucion.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico de la facultad. |
| nombre | Nombre de la facultad. |
| createdAt | Fecha de creacion. |
| updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Facultad 1:N Carrera | Una facultad puede contener varias carreras. |
| Facultad 1:N Laboratorio | Una facultad puede ser responsable administrativamente de varios laboratorios. |

### 6.2 Carrera

Representa un programa academico perteneciente a una facultad.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico de la carrera. |
| nombre | Nombre de la carrera. |
| facultadId | Referencia a la facultad a la que pertenece. |
| createdAt | Fecha de creacion. |
| updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Carrera N:1 Facultad | Una carrera pertenece a una facultad. |
| Carrera 1:N Materia | Una carrera puede contener varias materias. |

### 6.3 Materia

Representa una asignatura perteneciente a una carrera.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico de la materia. |
| nombre | Nombre de la materia. |
| semestre | Semestre al que pertenece la materia. |
| carreraId | Referencia a la carrera a la que pertenece. |
| createdAt | Fecha de creacion. |
| updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Materia N:1 Carrera | Una materia pertenece a una carrera. |
| Materia N:M Usuario DOCENTE | Una materia puede ser impartida por varios docentes. |

### 6.4 Docente_Materia

Representa la asignacion entre un docente y una materia.

Esta entidad permite controlar que materias puede impartir un docente antes de ser utilizado en horarios base o sesiones academicas.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico de la asignacion. |
| usuarioId | Referencia al usuario con rol DOCENTE. |
| materiaId | Referencia a la materia asignada. |
| estado | Estado de la asignacion: ACTIVO o INACTIVO. |
| createdAt | Fecha de creacion. |
| updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Docente_Materia N:1 Usuario DOCENTE | Una asignacion pertenece a un docente. |
| Docente_Materia N:1 Materia | Una asignacion pertenece a una materia. |

### 6.5 PeriodoAcademico

Representa el ciclo academico sobre el cual se planifican horarios y sesiones.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico del periodo academico. |
| nombre | Nombre del periodo, por ejemplo 2024-2025. |
| fechaInicio | Fecha de inicio. |
| fechaFin | Fecha de finalizacion. |
| estado | Estado del periodo: ACTIVO o CERRADO. |
| createdAt | Fecha de creacion. |
| updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| PeriodoAcademico 1:N HorarioBase | Un periodo academico puede contener varios horarios base. |

## 7. Gestion de Laboratorios

### 7.1 Laboratorio

Representa un espacio fisico utilizado para actividades academicas.

La clasificacion del laboratorio se modela mediante una categoria extensible para soportar laboratorios de distintas facultades y especialidades sin modificar el codigo fuente.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico del laboratorio. |
| facultadId | Referencia a la facultad responsable del laboratorio. |
| categoriaId | Referencia a la categoria del laboratorio. |
| codigo | Codigo unico del laboratorio. |
| nombre | Nombre del laboratorio. |
| capacidadMaxima | Numero maximo de estudiantes permitido. |
| estado | Estado del laboratorio: ACTIVO, EN_MANTENIMIENTO o CERRADO. |
| edificioId | Referencia opcional al edificio donde se ubica el laboratorio. |
| piso | Piso opcional dentro del edificio; debe ser coherente con la cantidad de pisos del edificio, si esta definida. |
| referenciaUbicacion | Descripcion libre y opcional de la ubicacion (ej. "junto a la escalera principal, ala norte"). |
| createdAt | Fecha de creacion. |
| updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Laboratorio N:1 Facultad | Un laboratorio pertenece administrativamente a una facultad. |
| Laboratorio N:1 Categoria de Laboratorio | Un laboratorio pertenece a una categoria extensible. |
| Laboratorio N:0..1 Edificio | Un laboratorio puede ubicarse opcionalmente en un edificio registrado. |
| Laboratorio 1:N HorarioBase | Un laboratorio puede estar asociado a varios horarios base. |
| Laboratorio 1:N Sesion | Un laboratorio puede estar asociado a varias sesiones. |
| Laboratorio 1:N Puesto | Un laboratorio puede contener varios puestos de trabajo. |
| Laboratorio 1:N Equipo | Un laboratorio puede poseer varios equipos. |
| Laboratorio 1:N Incidencia | Un laboratorio puede tener varias incidencias registradas. |
| Laboratorio 1:0..3 ImagenLaboratorio | Un laboratorio puede tener hasta tres imagenes asociadas. |

### 7.2 Edificio (`Building`)

Catalogo administrable de edificios del campus, pensado para ubicar fisicamente los laboratorios. No limita la cantidad de edificios ni de pisos a un conjunto cerrado.

| Atributo | Nombre tecnico en ingles | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico del edificio. |
| nombre | name | Nombre del edificio, unico dentro del sistema. |
| descripcion | description | Descripcion opcional del edificio. |
| cantidadPisos | totalFloors | Cantidad opcional de pisos del edificio; sirve para validar el piso asignado a cada laboratorio. |
| createdAt | createdAt | Fecha de creacion. |
| updatedAt | updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Edificio 1:N Laboratorio | Un edificio puede tener varios laboratorios ubicados en el. |

### 7.3 ImagenLaboratorio (`LaboratoryImage`)

Representa la metadata de una imagen del laboratorio almacenada externamente en Supabase Storage.

| Atributo | Nombre tecnico en ingles | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico de la metadata. |
| laboratorioId | laboratoryId | Laboratorio al que pertenece la imagen. |
| nombreArchivo | fileName | Nombre del archivo en almacenamiento. |
| tipoContenido | contentType | Tipo MIME permitido. |
| tamanoBytes | sizeBytes | Tamano del archivo en bytes. |
| rutaAlmacenamiento | storagePath | Ruta interna en Supabase Storage. |
| urlPublica | publicUrl | URL publica o firmada de consulta. |
| createdAt | createdAt | Fecha de registro de la metadata. |

## 8. Gestion de Horarios

### 8.1 HorarioBase

Representa una plantilla semanal de planificacion academica.

Un horario base define que docente imparte una materia en un laboratorio, dentro de un periodo academico, en un dia y franja horaria especificos.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico del horario base. |
| periodoAcademicoId | Referencia al periodo academico. |
| diaSemana | Dia de la semana. |
| horaInicio | Hora de inicio. |
| horaFin | Hora de fin. |
| estudiantesRegistrados | Cantidad planificada de estudiantes registrados para el horario base. |
| docenteId | Referencia al usuario con rol DOCENTE. |
| materiaId | Referencia a la materia. |
| laboratorioId | Referencia al laboratorio. |
| createdAt | Fecha de creacion. |
| updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| HorarioBase N:1 PeriodoAcademico | Un horario base pertenece a un periodo academico. |
| HorarioBase N:1 Usuario DOCENTE | Un horario base es impartido por un docente. |
| HorarioBase N:1 Materia | Un horario base corresponde a una materia. |
| HorarioBase N:1 Laboratorio | Un horario base utiliza un laboratorio. |
| HorarioBase 1:N Sesion | Un horario base puede generar varias sesiones, una por cada fecha compatible dentro del periodo academico. |

## 9. Gestion de Sesiones

### 9.1 Sesion

Representa una clase real en una fecha especifica.

Una sesion puede originarse a partir de un horario base o ser creada manualmente. Aunque una sesion pueda estar asociada a un horario base, mantiene su propia referencia a docente, materia y laboratorio para conservar la informacion historica.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico de la sesion. |
| horarioBaseId | Referencia opcional al horario base. |
| materiaId | Referencia a la materia. |
| docenteId | Referencia al usuario con rol DOCENTE. |
| laboratorioId | Referencia al laboratorio. |
| fecha | Fecha de ejecucion de la sesion. |
| horaInicio | Hora de inicio. |
| horaFin | Hora de fin. |
| estudiantesRegistrados | Cantidad de estudiantes planificada para la sesion. En sesiones generadas automaticamente se copia desde el horario base. |
| estudiantesAsistentes | Cantidad real de estudiantes que asistieron o se encuentran presentes en la sesion. Este valor puede modificarse por sesion. |
| estado | PROGRAMADA, EN_CURSO, FINALIZADA o CANCELADA. |
| asistenciaDocente | LLEGO, RETRASO, NO_LLEGO o NO_REGISTRADA. |
| createdAt | Fecha de creacion. |
| updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Sesion N:1 HorarioBase | Una sesion puede originarse desde un horario base. |
| Sesion N:1 Materia | Una sesion corresponde a una materia. |
| Sesion N:1 Usuario DOCENTE | Una sesion es impartida por un docente. |
| Sesion N:1 Laboratorio | Una sesion se realiza en un laboratorio. |

## 10. Gestion de Inventario

### 10.1 Puesto (`Workstation`)

Representa una posicion fisica dentro de un laboratorio.

Un puesto puede tomar distintas formas segun el tipo de laboratorio: una mesa con computador, un sillon odontologico, una estacion de ensayo, una mesa de trabajo o cualquier ubicacion fisica donde pueda instalarse o asociarse un recurso.

En la implementacion tecnica se utiliza el nombre `Workstation` para mantener la convencion de codigo en ingles.

| Atributo | Traduccion tecnica | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico. |
| laboratorioId | laboratoryId | Referencia al laboratorio al que pertenece. |
| codigo | code | Codigo unico del puesto. |
| fila | rowNumber | Fila donde se ubica. |
| columna | columnNumber | Columna donde se ubica. |
| estado | status | ACTIVE, INACTIVE o UNDER_MAINTENANCE. |
| createdAt | createdAt | Fecha de creacion. |
| updatedAt | updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Puesto N:1 Laboratorio | Todo puesto de trabajo pertenece a un unico laboratorio. |
| Puesto 1:0..1 Equipo | Un puesto puede tener como maximo un equipo asociado. |

### 10.2 Categoria de Equipo (`EquipmentCategory`)

Representa una clasificacion flexible de equipos, definida como catalogo para soportar laboratorios de distintas facultades.

Ejemplos: computadora, dispositivo de red, maquinaria pesada, equipo odontologico, equipo medico o instrumento de laboratorio.

| Atributo | Traduccion tecnica | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico. |
| nombre | name | Nombre de la categoria. |
| descripcion | description | Descripcion de la categoria. |
| tipo | type | COMPUTER, NETWORK_DEVICE, PERIPHERAL, INDUSTRIAL_MACHINERY, MEDICAL_DEVICE u OTHER. |
| soportaSoftware | supportsSoftware | Indica si los equipos de esta categoria pueden administrar software instalado. |
| createdAt | createdAt | Fecha de creacion. |
| updatedAt | updatedAt | Fecha de actualizacion. |

### 10.3 Equipo (`Equipment`)

Representa un recurso tecnologico ubicado dentro de un laboratorio.

En la implementacion tecnica se utiliza el nombre `Equipment`.

| Atributo | Traduccion tecnica | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico. |
| laboratorioId | laboratoryId | Referencia al laboratorio al que pertenece. |
| puestoId | workstationId | Referencia opcional al puesto de trabajo asignado. |
| categoriaId | categoryId | Referencia a la categoria del equipo. |
| codigo | code | Codigo unico del equipo. |
| nombre | name | Nombre del equipo. |
| estado | status | ACTIVE, INACTIVE, DAMAGED o UNDER_MAINTENANCE. |
| createdAt | createdAt | Fecha de creacion. |
| updatedAt | updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Equipo N:1 Laboratorio | Todo equipo pertenece a un unico laboratorio. |
| Equipo N:1 Categoria de Equipo | Todo equipo pertenece a una categoria. |
| Equipo 0..1:1 Puesto | Un equipo puede estar asociado opcionalmente a un unico puesto de trabajo. |

### 10.4 Software Instalado (`InstalledSoftware`)

Representa el software disponible en un equipo cuya categoria tenga soporte de software habilitado.

| Atributo | Traduccion tecnica | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico. |
| equipoId | equipmentId | Referencia al equipo. |
| nombre | name | Nombre del software. |
| version | version | Version instalada. |
| createdAt | createdAt | Fecha de creacion. |
| updatedAt | updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Software Instalado N:1 Equipo | Todo software instalado pertenece a un unico equipo, y solo puede registrarse si la categoria del equipo soporta software. |

## 11. Gestion de Incidencias

### 11.1 Tipo de Incidencia (`IncidentType`)

Catalogo abierto y administrable de tipos de incidencia, aplicable a cualquier tipo de laboratorio (no limitado al area de computo). El administrador puede registrar nuevos tipos segun la necesidad; el sistema no restringe a una lista cerrada.

| Atributo | Traduccion tecnica | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico. |
| nombre | name | Nombre del tipo de incidencia. |
| descripcion | description | Descripcion del tipo de incidencia. |
| createdAt | createdAt | Fecha de creacion. |
| updatedAt | updatedAt | Fecha de actualizacion. |

### 11.2 Incidencia (`Incident`)

Representa un problema o solicitud relacionada con un laboratorio y, opcionalmente, con un equipo o puesto de trabajo de ese mismo laboratorio. Un mismo agregado modela tanto incidencias (fallas) como solicitudes (pedidos de apoyo/mantenimiento); `reportKind` distingue cual de las dos es, pero ambas comparten el mismo ciclo de vida y flujo de seguimiento.

| Atributo | Traduccion tecnica | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico. |
| laboratorioId | laboratoryId | Referencia al laboratorio (obligatoria). |
| equipoId | equipmentId | Referencia opcional al equipo, debe pertenecer al mismo laboratorio. |
| puestoId | workstationId | Referencia opcional al puesto, debe pertenecer al mismo laboratorio. |
| tipoId | typeId | Referencia al tipo de incidencia. |
| codigo | code | Codigo unico de la incidencia. |
| fecha | date | Fecha de registro. |
| descripcion | description | Descripcion de la incidencia. |
| categoria | severity | MINOR, MAJOR o CRITICAL. |
| prioridad | priority | LOW, MEDIUM, HIGH o CRITICAL. |
| estado | status | OPEN, IN_PROGRESS, RESOLVED o CLOSED. |
| solucion | solution | Solucion registrada; obligatoria para pasar a RESOLVED. |
| correoInstitucional | institutionalEmail | Correo de quien reporta. Obligatorio cuando el reporte se crea desde la pantalla publica; opcional en el flujo autenticado. |
| tipoReporte | reportKind | INCIDENT (falla/dano) o REQUEST (solicitud de apoyo/mantenimiento). Por defecto INCIDENT. |
| createdAt | createdAt | Fecha de creacion. |
| updatedAt | updatedAt | Fecha de actualizacion. |

Relaciones:

| Relacion | Descripcion |
| --- | --- |
| Incidencia N:1 Laboratorio | Toda incidencia pertenece a un unico laboratorio (obligatorio). |
| Incidencia N:1 Tipo de Incidencia | Toda incidencia pertenece a un tipo de incidencia registrado. |
| Incidencia N:0..1 Equipo | El equipo, si se indica, debe pertenecer al laboratorio de la incidencia. |
| Incidencia N:0..1 Puesto | El puesto, si se indica, debe pertenecer al laboratorio de la incidencia. |
| Incidencia 1:0..3 ImagenIncidencia | Una incidencia puede tener hasta tres imagenes de evidencia. |

### 11.3 ImagenIncidencia (`IncidentImage`)

Representa la metadata de una imagen de evidencia asociada a una incidencia.

| Atributo | Nombre tecnico en ingles | Descripcion |
| --- | --- | --- |
| id | id | Identificador unico de la metadata. |
| incidenciaId | incidentId | Incidencia a la que pertenece la imagen. |
| nombreArchivo | fileName | Nombre del archivo en almacenamiento. |
| tipoContenido | contentType | Tipo MIME permitido. |
| tamanoBytes | sizeBytes | Tamano del archivo en bytes. |
| rutaAlmacenamiento | storagePath | Ruta interna en Supabase Storage. |
| urlPublica | publicUrl | URL publica o firmada de consulta. |
| createdAt | createdAt | Fecha de registro de la metadata. |

Transiciones de estado validas: `OPEN -> IN_PROGRESS -> RESOLVED -> CLOSED`, sin saltos ni retrocesos.

## 12. Entidades Futuras

Las siguientes entidades forman parte de la vision futura del sistema.

### 12.1 RecomendacionLaboratorio

Representa una recomendacion generada para optimizar el uso de laboratorios.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico. |
| fechaGeneracion | Fecha de generacion. |
| laboratorioOrigen | Laboratorio analizado. |
| laboratorioSugerido | Laboratorio recomendado. |
| motivo | Justificacion de la recomendacion. |
| estado | PENDIENTE, ACEPTADA o RECHAZADA. |

### 12.2 AnalisisOcupacion

Representa un analisis calculado sobre el uso de los laboratorios.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico. |
| fechaAnalisis | Fecha del analisis. |
| porcentajeOcupacion | Porcentaje de ocupacion. |
| tipoAnalisis | DIARIO, SEMANAL o MENSUAL. |

### 12.3 ConsultaIA

Representa una consulta realizada al asistente inteligente.

| Atributo | Descripcion |
| --- | --- |
| id | Identificador unico. |
| fecha | Fecha de la consulta. |
| pregunta | Pregunta realizada. |
| respuesta | Respuesta generada. |
| usuarioId | Usuario que realizo la consulta. |

## 13. Resumen de Entidades del MVP

| Area | Entidades |
| --- | --- |
| Autenticacion | Usuario, ImagenUsuario |
| Gestion Academica | Facultad, Carrera, Materia, Docente_Materia, PeriodoAcademico |
| Gestion de Laboratorios | Laboratorio, Edificio, ImagenLaboratorio |
| Gestion de Horarios | HorarioBase |
| Gestion de Sesiones | Sesion |
| Gestion de Inventario | Puesto, Categoria de Equipo, Equipo, SoftwareInstalado |
| Gestion de Incidencias | TipoIncidencia, Incidencia, ImagenIncidencia |

## 14. Resumen de Entidades Futuras

| Area | Entidades |
| --- | --- |
| Inteligencia Artificial | RecomendacionLaboratorio, AnalisisOcupacion |
| MCP | ConsultaIA |

## 15. Consideraciones del Modelo

- El modelo de dominio del MVP se mantiene enfocado en la administracion academica y operativa de laboratorios.
- El docente se representa como un usuario con rol DOCENTE.
- La relacion Docente_Materia permite controlar que materias puede impartir un docente.
- Los laboratorios pertenecen administrativamente a una facultad, pero su uso academico se determina mediante horarios y sesiones.
- Los puestos de trabajo pertenecen a un unico laboratorio y representan posiciones fisicas flexibles segun el contexto de cada facultad.
- Las categorias de equipo permiten clasificar equipos heterogeneos sin limitar el dominio a un enum tecnico.
- Los equipos pertenecen a un laboratorio, pertenecen a una categoria y pueden asociarse opcionalmente a un unico puesto de trabajo del mismo laboratorio.
- Las sesiones conservan referencias propias a docente, materia y laboratorio para mantener informacion historica.
- Las sesiones conservan la cantidad de estudiantes registrados para mantener el valor planificado original y registran por separado la cantidad real de estudiantes asistentes.
- Las entidades futuras quedan definidas conceptualmente y se incorporaran de forma progresiva.
- El modelo esta preparado para ser implementado dentro de una arquitectura modular y hexagonal.
