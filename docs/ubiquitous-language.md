# Lenguaje Ubicuo SIGLA

## 1. Descripcion del Documento

El presente documento define el Lenguaje Ubicuo (Ubiquitous Language) del Sistema Integral de Gestion de Laboratorios Academicos (SIGLA).

Su proposito es establecer un vocabulario comun que sera utilizado por todos los participantes del proyecto, incluyendo usuarios del negocio, analistas, arquitectos de software y desarrolladores, garantizando que todos los conceptos del dominio sean interpretados de manera uniforme durante las etapas de analisis, diseno, implementacion y mantenimiento del sistema.

Siguiendo los principios de Domain-Driven Design (DDD), el lenguaje ubicuo constituye un elemento fundamental para mantener alineados el dominio del negocio con la implementacion tecnica, reduciendo ambiguedades y favoreciendo una comunicacion efectiva entre las diferentes areas involucradas en el desarrollo.

Este documento actua como la referencia oficial de la terminologia utilizada en SIGLA y debera mantenerse actualizado conforme evolucione el dominio del sistema.

## 2. Objetivos

El Lenguaje Ubicuo de SIGLA tiene los siguientes objetivos:

- Definir un vocabulario unico para representar los conceptos del dominio.
- Reducir ambiguedades durante el analisis y desarrollo del sistema.
- Mantener consistencia entre la documentacion funcional, tecnica y el codigo fuente.
- Facilitar la comunicacion entre usuarios del negocio y el equipo de desarrollo.
- Servir como referencia para el diseno de entidades, casos de uso, APIs, base de datos y arquitectura.
- Favorecer la evolucion del dominio manteniendo una terminologia consistente a lo largo del tiempo.

## 3. Alcance

El presente documento aplica a todos los modulos que conforman SIGLA.

Incluye la terminologia utilizada en el Producto Minimo Viable (MVP) y los conceptos correspondientes a las fases futuras del proyecto.

El lenguaje aqui definido debera utilizarse en:

- Casos de uso.
- Requerimientos funcionales.
- Modelo de dominio.
- Modelo de base de datos.
- Arquitectura de software.
- Contratos de API.
- Codigo fuente.
- Interfaces de usuario.
- Documentacion tecnica y funcional.

## 4. Principios del Lenguaje Ubicuo

### 4.1 Un unico significado

Cada termino debera representar un unico concepto dentro del sistema.

Ejemplo: Horario Base siempre representa la planificacion semanal recurrente y nunca una sesion ejecutada.

### 4.2 Consistencia

Los nombres utilizados en la documentacion deberan coincidir conceptualmente con los utilizados en el codigo fuente.

Ejemplo:

- Entidad del dominio: Horario Base.
- Clase Java: `BaseSchedule`.
- Endpoint: `/api/v1/base-schedules`.
- Caso de uso: Gestionar Horarios Base.

Todos representan el mismo concepto.

### 4.3 Lenguaje del negocio

La terminologia utilizada debera representar conceptos propios de la gestion academica y no detalles tecnicos de implementacion.

Correcto:

- Laboratorio.
- Periodo Academico.
- Sesion.
- Docente.

Incorrecto:

- Tabla.
- Registro SQL.
- Repository.
- EntityManager.

### 4.4 Evolucion controlada

Cuando aparezcan nuevos conceptos durante el desarrollo del proyecto, estos deberan incorporarse previamente al Lenguaje Ubicuo antes de utilizarse en el codigo o en la documentacion.

### 4.5 Independencia tecnologica

Los conceptos definidos en este documento no dependen del lenguaje de programacion, framework o base de datos utilizados.

El significado de Sesion, Laboratorio o Periodo Academico permanece constante independientemente de la tecnologia implementada.

## 5. Convenciones de Escritura

| Elemento | Convencion |
| --- | --- |
| Entidades en documentacion | Singular en espanol: Usuario, Laboratorio, Materia |
| Casos de uso | Verbo + Sustantivo: Gestionar Laboratorios |
| APIs | Sustantivos en plural y en ingles: `/laboratories` |
| Base de datos | `snake_case` y nombres en ingles |
| Codigo Java | `PascalCase` para clases en ingles |
| Variables Java | `camelCase` en ingles |
| Enumeraciones | MAYUSCULAS |
| Roles | ADMIN, DOCENTE |
| Estados | ACTIVO, CERRADO, PROGRAMADA, etc. |

## 6. Convencion Espanol-Ingles

La documentacion funcional y de negocio se mantendra en espanol. La implementacion tecnica del backend se realizara en ingles para clases, paquetes, metodos, DTOs, endpoints, tablas y columnas.

| Termino del dominio | Nombre tecnico en ingles | Endpoint / tabla sugerida |
| --- | --- | --- |
| Usuario | User | users |
| Administrador | Administrator | users |
| Docente | Teacher | teachers / users |
| Rol | Role | roles |
| Facultad | Faculty | faculties |
| Carrera | AcademicProgram | academic-programs / academic_programs |
| Materia | Subject | subjects |
| Asignacion Docente-Materia | TeacherSubject | teacher-subjects / teacher_subjects |
| Periodo Academico | AcademicPeriod | academic-periods / academic_periods |
| Laboratorio | Laboratory | laboratories |
| Horario Base | BaseSchedule | base-schedules / base_schedules |
| Sesion | Session | sessions |
| Asistencia Docente | TeacherAttendance | teacher-attendance / teacher_attendance |
| Dashboard | Dashboard | dashboard |
| Indicador | Indicator | indicators |
| Puesto | Workstation | workstations |
| Equipo | Equipment | equipment |
| Software Instalado | InstalledSoftware | installed-software / installed_software |
| Tipo de Incidencia | IncidentType | incident-types / incident_types |
| Incidencia | Incident | incidents |
| Recomendacion | Recommendation | recommendations |
| Recomendacion Laboratorio | LaboratoryRecommendation | laboratory-recommendations / laboratory_recommendations |
| Analisis de Ocupacion | OccupancyAnalysis | occupancy-analyses / occupancy_analyses |
| Consulta Inteligente | IntelligentQuery | intelligent-queries / intelligent_queries |
| Consulta IA | AiQuery | ai-queries / ai_queries |
| Asistente Inteligente | IntelligentAssistant | intelligent-assistant |

## 7. Lenguaje Ubicuo General

| Termino | Definicion |
| --- | --- |
| SIGLA | Sistema Integral de Gestion de Laboratorios Academicos. |
| Usuario | Persona autenticada que interactua con el sistema. |
| Administrador | Usuario encargado de la administracion integral del sistema. |
| Docente | Usuario responsable de impartir materias y participar en sesiones academicas. |
| Rol | Conjunto de permisos asignados a un usuario. |
| Modulo | Agrupacion de funcionalidades relacionadas por un mismo dominio. |
| Sistema | Plataforma informatica que integra todos los modulos de SIGLA. |
| Entidad | Objeto del dominio con identidad propia. |
| Estado | Condicion actual de una entidad dentro del sistema. |
| Dashboard | Vista consolidada de indicadores operativos. |
| Indicador | Metrica calculada a partir de informacion del sistema. |
| Gestion | Conjunto de operaciones que permiten administrar una entidad. |
| Recurso Academico | Elemento utilizado durante la planificacion academica, como laboratorios, docentes o materias. |
| Disponibilidad | Condicion que indica si un recurso puede utilizarse. |
| Asignacion | Relacion entre dos entidades del dominio. |
| Configuracion | Parametros generales utilizados por el sistema. |

## 8. Lenguaje Ubicuo del Modulo Auth

El modulo Auth concentra los conceptos relacionados con autenticacion y autorizacion de usuarios.

| Termino | Definicion |
| --- | --- |
| Usuario | Persona registrada que puede acceder al sistema. |
| Credenciales | Correo institucional y contrasena utilizados para autenticarse. |
| Autenticacion | Proceso mediante el cual el sistema verifica la identidad de un usuario. |
| Autorizacion | Proceso mediante el cual el sistema determina que acciones puede realizar un usuario. |
| Inicio de Sesion | Operacion mediante la cual un usuario accede al sistema. |
| Cierre de Sesion | Finalizacion voluntaria de la sesion del usuario. |
| Token JWT | Credencial generada despues de una autenticacion exitosa para acceder a la API. |
| Usuario Activo | Usuario habilitado para acceder al sistema. |
| Usuario Inactivo | Usuario que no puede autenticarse. |
| Rol | Permiso asignado al usuario: ADMIN o DOCENTE. |
| Sesion de Usuario | Estado autenticado mantenido mediante un token JWT. |

Relaciones conceptuales:

| Concepto | Significado |
| --- | --- |
| Un usuario posee un rol | Todo usuario debe tener un rol asignado. |
| Un usuario inicia sesion | La autenticacion genera un token JWT valido. |
| Un usuario autenticado puede acceder a funcionalidades protegidas | El acceso depende del rol asignado. |

## 9. Lenguaje Ubicuo del Modulo Academic

El modulo Academic representa la estructura academica de la institucion y constituye la base para la planificacion de horarios y sesiones.

| Termino | Definicion |
| --- | --- |
| Facultad | Unidad academica superior que agrupa varias carreras. |
| Carrera | Programa academico perteneciente a una facultad. |
| Materia | Asignatura impartida dentro de una carrera. |
| Semestre | Nivel academico al que pertenece una materia dentro de una carrera. |
| Docente | Usuario responsable de impartir una o varias materias. |
| Asignacion Docente-Materia | Relacion que determina que materias puede impartir un docente. |
| Periodo Academico | Ciclo academico utilizado para planificar las actividades del sistema. |
| Periodo Activo | Unico periodo academico habilitado para registrar horarios y generar sesiones. |
| Periodo Cerrado | Periodo academico finalizado que ya no admite modificaciones. |
| Oferta Academica | Conjunto de materias disponibles durante un periodo academico. |

Relaciones conceptuales:

| Concepto | Significado |
| --- | --- |
| Una facultad contiene carreras | Organizacion institucional. |
| Una carrera contiene materias | Organizacion curricular. |
| Un docente puede impartir varias materias | Relacion administrada mediante Docente_Materia. |
| Una materia puede ser impartida por varios docentes | Relacion muchos a muchos. |
| Un periodo academico contiene la planificacion del sistema | Los horarios base pertenecen a un unico periodo academico. |
| Solo puede existir un periodo academico activo | Garantiza la consistencia de la planificacion institucional. |

Terminos prohibidos:

| Incorrecto | Correcto |
| --- | --- |
| Profesor | Docente |
| Curso | Materia |
| Semestre, cuando se habla del ciclo institucional | Periodo Academico |
| Carrera Universitaria | Carrera |
| Profesor-Materia | Asignacion Docente-Materia |

Estos terminos podran utilizarse unicamente cuando provengan de sistemas externos o documentacion institucional.

## 10. Lenguaje Ubicuo del Modulo Laboratory

El modulo Laboratory gestiona los espacios fisicos utilizados para el desarrollo de las actividades academicas.

| Termino | Definicion |
| --- | --- |
| Laboratorio | Espacio fisico donde se desarrollan sesiones academicas. |
| Facultad Responsable | Facultad que administra o tiene responsabilidad institucional sobre un laboratorio. |
| Codigo de Laboratorio | Identificador unico asignado a cada laboratorio. |
| Categoria de Laboratorio | Clasificacion extensible del laboratorio segun su finalidad academica o especialidad. |
| Laboratorio de Computo | Laboratorio equipado con equipos informaticos. |
| Laboratorio de Redes | Laboratorio destinado a practicas de redes y telecomunicaciones. |
| Laboratorio Industrial | Espacio destinado a practicas tecnicas o industriales. |
| Laboratorio Teorico | Aula destinada a actividades sin equipamiento especializado. |
| Capacidad Maxima | Numero maximo de estudiantes que puede albergar un laboratorio. |
| Estado del Laboratorio | Condicion operativa del laboratorio. |
| Laboratorio Activo | Laboratorio disponible para asignaciones academicas. |
| Laboratorio en Mantenimiento | Laboratorio temporalmente fuera de servicio por mantenimiento. |
| Laboratorio Cerrado | Laboratorio que no puede utilizarse para actividades academicas. |
| Disponibilidad | Condicion que determina si un laboratorio puede asignarse a un horario o sesion. |

Relaciones conceptuales:

| Concepto | Significado |
| --- | --- |
| Un laboratorio pertenece a una facultad responsable | La propiedad administrativa del laboratorio se registra para organizacion institucional. |
| Un laboratorio puede tener multiples horarios base | La planificacion academica reutiliza el mismo laboratorio en distintos horarios. |
| Un laboratorio puede albergar multiples sesiones | Las sesiones representan ejecuciones reales de una planificacion. |
| Solo un laboratorio activo puede utilizarse | Los laboratorios en mantenimiento o cerrados no pueden asignarse. |
| La capacidad del laboratorio limita la ocupacion | El numero de estudiantes no deberia superar la capacidad maxima registrada. |

## 11. Lenguaje Ubicuo del Modulo Scheduling

El modulo Scheduling administra la planificacion semanal y la ejecucion real de las actividades academicas.

### Conceptos relacionados con Horarios

| Termino | Definicion |
| --- | --- |
| Horario Base | Planificacion semanal recurrente utilizada para generar sesiones academicas. |
| Dia de Semana | Dia en el que se ejecuta un horario dentro del periodo academico. |
| Franja Horaria | Intervalo comprendido entre la hora de inicio y la hora de fin. |
| Planificacion Academica | Organizacion de horarios durante un periodo academico. |
| Conflicto de Horario | Superposicion de horarios para un mismo recurso. |
| Conflicto de Laboratorio | Dos horarios asignados al mismo laboratorio en el mismo intervalo de tiempo. |
| Conflicto de Docente | Un docente asignado simultaneamente a dos horarios. |
| Horario Disponible | Horario libre de conflictos y valido para ser registrado. |

### Conceptos relacionados con Sesiones

| Termino | Definicion |
| --- | --- |
| Sesion | Ejecucion real de una clase en una fecha especifica. |
| Sesion Programada | Sesion creada que aun no inicia. |
| Sesion en Curso | Sesion que se encuentra desarrollandose. |
| Sesion Finalizada | Sesion concluida correctamente. |
| Sesion Cancelada | Sesion anulada antes o durante su ejecucion. |
| Sesion Manual | Sesion creada sin provenir de un horario base. |
| Generacion de Sesiones | Proceso automatico que crea sesiones a partir de los horarios base de un periodo academico, sin duplicar sesiones del mismo horario base y fecha. |
| Estudiantes Registrados | Cantidad planificada de estudiantes asociada a un horario base o conservada historicamente en una sesion. |
| Estudiantes Asistentes | Cantidad real de estudiantes presentes o asistentes en una sesion especifica. |

### Conceptos relacionados con Asistencia

| Termino | Definicion |
| --- | --- |
| Asistencia Docente | Registro de presencia del docente responsable de una sesion. |
| Llego | El docente asistio puntualmente. |
| Retraso | El docente asistio con demora. |
| No Llego | El docente no asistio a la sesion. |
| No Registrada | La asistencia aun no ha sido registrada. |

Relaciones conceptuales:

| Concepto | Significado |
| --- | --- |
| Un horario base genera multiples sesiones | Cada ocurrencia semanal produce una sesion especifica. |
| Una sesion pertenece a un unico laboratorio | Toda sesion se desarrolla en un unico espacio fisico. |
| Una sesion es impartida por un unico docente | El responsable academico es unico para cada sesion. |
| Una sesion corresponde a una unica materia | Toda sesion representa una clase de una materia especifica. |
| Un horario requiere un laboratorio disponible | No pueden existir conflictos de recursos. |

## 12. Lenguaje Ubicuo del Modulo Dashboard

El modulo Dashboard proporciona informacion consolidada sobre el estado operativo del sistema.

| Termino | Definicion |
| --- | --- |
| Dashboard | Panel de visualizacion de indicadores operativos. |
| Indicador | Metrica calculada a partir de los datos del sistema. |
| Resumen General | Vista consolidada del estado de laboratorios y sesiones. |
| Ocupacion del Laboratorio | Porcentaje de utilizacion del laboratorio respecto a su capacidad maxima. |
| Laboratorio Libre | Laboratorio sin una sesion activa. |
| Laboratorio Ocupado | Laboratorio con una sesion en estado EN_CURSO. |
| Sesiones del Dia | Conjunto de sesiones programadas para la fecha actual. |
| Estado Operativo | Situacion actual de laboratorios y sesiones. |
| Vista Operativa | Informacion necesaria para apoyar la toma de decisiones administrativas. |

Relaciones conceptuales:

| Concepto | Significado |
| --- | --- |
| El dashboard consume informacion de todos los modulos del MVP | Presenta una vision consolidada del sistema. |
| Los indicadores se calculan bajo demanda | No requieren almacenamiento permanente. |
| La ocupacion depende de la capacidad del laboratorio y de los estudiantes asistentes | Se expresa como porcentaje de utilizacion. |

## 13. Lenguaje Ubicuo del Modulo Shared

El modulo Shared contiene componentes reutilizables utilizados por los demas modulos del sistema.

| Termino | Definicion |
| --- | --- |
| Excepcion de Negocio | Error generado por el incumplimiento de una regla del dominio. |
| Excepcion Tecnica | Error producido por problemas de infraestructura o integracion. |
| DTO | Objeto utilizado para transportar informacion entre capas del sistema. |
| Mapper | Componente encargado de transformar objetos entre distintas representaciones. |
| Configuracion | Parametros generales del sistema. |
| Seguridad | Componentes responsables de autenticacion y autorizacion. |
| Puerto (Port) | Interfaz que define la comunicacion entre el dominio y el exterior. |
| Adaptador (Adapter) | Implementacion que conecta el dominio con tecnologias externas. |
| Caso de Uso | Accion que representa una operacion del negocio. |
| Repositorio | Abstraccion utilizada para acceder a la persistencia del dominio. |

Relaciones conceptuales:

| Concepto | Significado |
| --- | --- |
| Todos los modulos reutilizan Shared | Evita duplicacion de componentes comunes. |
| El dominio no depende de la infraestructura | Principio fundamental de la Arquitectura Hexagonal. |
| Los adaptadores implementan los puertos definidos por el dominio | Mantiene el desacoplamiento entre capas. |

## 14. Lenguaje Ubicuo para Inventory

La administracion de puestos de trabajo y equipos inicia el modulo Inventory. Los conceptos restantes permanecen definidos para mantener la coherencia del dominio durante futuras etapas del proyecto.

### 14.1 Inventory

| Termino | Definicion |
| --- | --- |
| Puesto | Posicion fisica dentro de un laboratorio. Puede representar una mesa con computador, un sillon, una estacion de ensayo u otro espacio segun el laboratorio. En codigo se implementa como `Workstation`. |
| Codigo de Puesto | Identificador unico asignado a cada puesto de trabajo. |
| Posicion del Puesto | Ubicacion del puesto dentro de un laboratorio mediante fila y columna. |
| Estado del Puesto | Condicion actual del puesto: activo, inactivo o en mantenimiento. |
| Categoria de Equipo | Clasificacion flexible de equipos utilizada para soportar laboratorios de distintas facultades. En codigo se implementa como `EquipmentCategory`. |
| Equipo | Recurso fisico o tecnologico asociado a un laboratorio, una categoria y opcionalmente a un puesto. En codigo se implementa como `Equipment`. |
| Codigo de Equipo | Identificador unico asignado a cada equipo. |
| Estado de Equipo | Condicion operativa del equipo: activo, inactivo, danado o en mantenimiento. |
| Inventario | Conjunto de recursos fisicos registrados en el sistema. |
| Software Instalado | Aplicacion instalada en un equipo de computo. |
| Activo | Recurso disponible para uso academico. |
| Mantenimiento | Estado temporal que impide el uso del recurso. |

### 14.2 Incident

| Termino | Definicion |
| --- | --- |
| Incidencia | Evento que afecta el funcionamiento normal de un recurso. |
| Categoria | Nivel de impacto de una incidencia. |
| Prioridad | Nivel de atencion requerido. |
| Estado de Incidencia | Situacion actual de una incidencia. |
| Resolucion | Accion aplicada para solucionar una incidencia. |

### 14.3 AI

| Termino | Definicion |
| --- | --- |
| Recomendacion | Sugerencia generada automaticamente para optimizar recursos. |
| Prediccion | Resultado obtenido mediante modelos de analisis. |
| Analisis de Ocupacion | Evaluacion del uso de los laboratorios durante un periodo determinado. |
| Optimizacion | Proceso de mejora en la asignacion de recursos academicos. |

### 14.4 MCP

| Termino | Definicion |
| --- | --- |
| Consulta Inteligente | Pregunta realizada mediante lenguaje natural. |
| Asistente Inteligente | Componente que interpreta consultas y genera respuestas. |
| Contexto | Informacion utilizada para responder una consulta. |
| Conversacion | Interaccion entre el usuario y el asistente inteligente. |

## 15. Relaciones Conceptuales del Dominio

| Concepto | Relacion |
| --- | --- |
| Una Facultad contiene multiples Carreras | Organizacion academica. |
| Una Facultad administra multiples Laboratorios | Propiedad administrativa de los espacios fisicos. |
| Una Carrera contiene multiples Materias | Organizacion curricular. |
| Un Docente puede impartir multiples Materias | Mediante la entidad Docente_Materia. |
| Una Materia puede ser impartida por multiples Docentes | Relacion muchos a muchos. |
| Un Periodo Academico contiene multiples Horarios Base | Planificacion academica. |
| Un Horario Base pertenece a un unico Docente, Materia y Laboratorio | Define una planificacion especifica. |
| Un Horario Base genera multiples Sesiones | Ejecucion recurrente durante el periodo academico. |
| Una Sesion se desarrolla en un unico Laboratorio | Recurso fisico asignado. |
| Una Sesion corresponde a una unica Materia | Actividad academica especifica. |
| Una Sesion es impartida por un unico Docente | Responsable academico. |
| Un Dashboard consolida informacion de todos los modulos | Visualizacion operativa del sistema. |
| Los modulos futuros reutilizan los conceptos existentes | Garantiza continuidad del modelo de dominio. |

## 16. Reglas para Mantener el Lenguaje Ubicuo

Para preservar la consistencia del dominio durante la evolucion del proyecto, deberan cumplirse las siguientes reglas:

- Todo nuevo concepto del negocio debera incorporarse previamente al Lenguaje Ubicuo antes de utilizarse en el codigo o la documentacion.
- Un mismo concepto no podra recibir diferentes nombres en distintos modulos.
- Las entidades del dominio deberan utilizar la misma terminologia definida en este documento.
- Los nombres de las APIs, casos de uso, modelos de datos y componentes deberan mantener coherencia con el vocabulario oficial del sistema.
- Los terminos tecnicos propios de frameworks o herramientas no reemplazaran la terminologia del dominio.
- Cualquier modificacion al significado de un concepto debera reflejarse en toda la documentacion del proyecto.
- Los modulos futuros deberan reutilizar la terminologia existente siempre que sea posible para evitar duplicidad de conceptos.
- El Lenguaje Ubicuo debera revisarse al inicio de cada nueva fase del proyecto para asegurar que continua representando correctamente el dominio del negocio.
