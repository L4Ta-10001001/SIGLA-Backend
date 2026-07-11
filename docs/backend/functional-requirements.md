# Requerimientos Funcionales SIGLA

Este documento define los requerimientos funcionales del Sistema Integral de Gestion de Laboratorios Academicos (SIGLA). Los requerimientos RF-001 a RF-083 corresponden a funcionalidades implementadas o priorizadas. Los requerimientos RF-F005 a RF-F007 quedan definidos para fases futuras.

## Login y Logout

- RF-001. Autenticacion de Usuarios: el sistema debe permitir que un usuario administrador inicie sesion mediante usuario y contrasena.
- RF-002. Cierre de Sesion: el sistema debe permitir al usuario administrador cerrar su sesion de manera segura.
- RF-002A. Gestionar Imagen de Usuario: el sistema debe permitir cargar, consultar y eliminar una imagen opcional por usuario.
- RF-002B. Registro de Usuario: el sistema debe permitir registrar usuarios publicos con rol `TEACHER`.
- RF-002C. Token JWT: el sistema debe generar un token JWT al iniciar sesion o registrar un usuario.
- RF-002D. Usuario Autenticado: el sistema debe permitir consultar el usuario autenticado a partir del token JWT.

## Gestion Academica

- RF-003. Registrar Periodo Academico: el sistema debe permitir registrar periodos academicos indicando nombre, fecha de inicio, fecha de fin y estado.
- RF-004. Consultar Periodos Academicos: el sistema debe permitir consultar la lista de periodos academicos registrados.
- RF-005. Actualizar Periodo Academico: el sistema debe permitir modificar la informacion de un periodo academico.
- RF-006. Gestionar Estado de Periodo Academico: el sistema debe permitir activar o cerrar periodos academicos, manteniendo unicamente un periodo academico activo a la vez.
- RF-007. Registrar Facultad: el sistema debe permitir registrar facultades academicas.
- RF-008. Consultar Facultades: el sistema debe permitir consultar facultades registradas.
- RF-009. Actualizar Facultad: el sistema debe permitir modificar facultades registradas.
- RF-010. Eliminar Facultad: el sistema debe permitir eliminar facultades que no tengan carreras ni laboratorios asociados.
- RF-011. Registrar Carrera: el sistema debe permitir registrar carreras academicas asociadas a una facultad.
- RF-012. Consultar Carreras: el sistema debe permitir consultar carreras registradas.
- RF-013. Actualizar Carrera: el sistema debe permitir modificar carreras registradas.
- RF-014. Eliminar Carrera: el sistema debe permitir eliminar carreras que no tengan materias asociadas.
- RF-015. Registrar Materia: el sistema debe permitir registrar materias asociadas a una carrera.
- RF-016. Consultar Materias: el sistema debe permitir consultar materias registradas.
- RF-017. Actualizar Materia: el sistema debe permitir modificar materias registradas.
- RF-018. Eliminar Materia: el sistema debe impedir eliminar materias que posean horarios o sesiones asociadas.
- RF-019. Registrar Docente: el sistema debe permitir registrar docentes.
- RF-020. Consultar Docentes: el sistema debe permitir consultar docentes registrados.
- RF-021. Actualizar Docente: el sistema debe permitir modificar la informacion de docentes.
- RF-022. Eliminar Docente: el sistema debe impedir eliminar docentes que posean horarios o sesiones asociadas.
- RF-023. Asignar Materias a Docentes: el sistema debe permitir asociar una o varias materias a un docente.

## Gestion de Laboratorios

- RF-024. Registrar Laboratorio: el sistema debe permitir registrar laboratorios indicando facultad responsable, categoria, codigo, nombre, capacidad maxima y estado.
- RF-025. Consultar Laboratorios: el sistema debe permitir consultar laboratorios registrados.
- RF-026. Actualizar Laboratorio: el sistema debe permitir modificar la informacion de laboratorios.
- RF-027. Eliminar Laboratorio: el sistema debe impedir eliminar laboratorios que posean horarios o sesiones asociadas.
- RF-028. Filtrar Laboratorios: el sistema debe permitir filtrar laboratorios por categoria, estado, facultad, nombre o codigo.
- RF-029. Validar Disponibilidad de Laboratorio: el sistema debe impedir asignar laboratorios que no se encuentren en estado `ACTIVO`.
- RF-029A. Gestionar Imagenes de Laboratorio: el sistema debe permitir cargar, consultar y eliminar hasta tres imagenes opcionales por laboratorio.
- RF-029B. Gestionar Edificios: el sistema debe permitir registrar, consultar, actualizar y eliminar edificios, indicando nombre, descripcion opcional y cantidad de pisos opcional.
- RF-029C. Asociar Ubicacion a Laboratorio: el sistema debe permitir asociar opcionalmente un laboratorio a un edificio, un piso y una referencia de ubicacion en texto libre.

## Gestion de Horarios

- RF-030. Registrar Horario Base: el sistema debe permitir registrar horarios base para un periodo academico.
- RF-031. Consultar Horarios Base: el sistema debe permitir consultar horarios base registrados.
- RF-032. Actualizar Horario Base: el sistema debe permitir modificar horarios base existentes.
- RF-033. Eliminar Horario Base: el sistema debe permitir eliminar horarios base.
- RF-034. Validar Conflictos de Laboratorio: el sistema debe impedir registrar horarios que generen solapamiento de laboratorio dentro del mismo periodo academico.
- RF-035. Validar Conflictos de Docente: el sistema debe impedir registrar horarios que generen solapamiento de docente dentro del mismo periodo academico.

## Gestion de Sesiones

- RF-036. Generar Sesiones Automaticamente: el sistema debe generar automaticamente sesiones academicas a partir de los horarios base definidos para un periodo academico, evitando duplicar sesiones ya generadas para el mismo horario base y fecha.
- RF-036A. Generar Sesiones desde Horarios Base Seleccionados: el sistema debe permitir generar sesiones automaticamente a partir de una lista de horarios base pertenecientes a un periodo academico.
- RF-037. Registrar Sesion Manual: el sistema debe permitir registrar sesiones de forma manual.
- RF-038. Consultar Sesiones: el sistema debe permitir consultar sesiones programadas.
- RF-039. Actualizar Sesion: el sistema debe permitir modificar informacion de sesiones.
- RF-040. Cancelar Sesion: el sistema debe permitir cancelar sesiones programadas.
- RF-041. Cambiar Estado de Sesion: el sistema debe permitir actualizar el estado de una sesion.
- RF-042. Registrar Asistencia Docente: el sistema debe permitir registrar la asistencia del docente para una sesion.
- RF-043. Validar Conflictos en Sesiones Manuales: el sistema debe impedir registrar sesiones manuales que generen conflictos de laboratorio o docente.

### Estados de Sesion

- `PROGRAMADA`
- `EN_CURSO`
- `FINALIZADA`
- `CANCELADA`

### Valores de Asistencia Docente

- `LLEGO`
- `RETRASO`
- `NO_LLEGO`
- `NO_REGISTRADA`

## Dashboard

- RF-044. Consultar Dashboard General: el sistema debe mostrar indicadores generales de operacion.
- RF-045. Visualizar Estado de Laboratorios: el sistema debe mostrar la cantidad de laboratorios activos, en mantenimiento y cerrados.
- RF-046. Consultar Sesiones del Dia: el sistema debe mostrar las sesiones programadas para la fecha actual.
- RF-047. Visualizar Ocupacion de Laboratorios: el sistema debe calcular y mostrar el porcentaje de ocupacion de cada laboratorio utilizando la capacidad maxima registrada y la cantidad de estudiantes asistentes de la sesion en curso.
- RF-048. Gestionar Cantidad de Estudiantes en Horarios Base: el sistema debe permitir registrar la cantidad de estudiantes registrados en un horario base para replicarla en las sesiones generadas automaticamente.
- RF-049. Gestionar Asistencia de Estudiantes por Sesion: el sistema debe permitir modificar la cantidad de estudiantes asistentes en cada sesion sin modificar la cantidad planificada de estudiantes registrados.
- RF-049A. Consultar Estado Publico de Laboratorios: el sistema debe exponer, sin autenticacion, el estado de todos los laboratorios con su sesion actual y proxima, y un resumen de inventario e incidencias, para su uso en una pantalla publica.
- RF-049B. Consultar Sesiones Publicas del Dia: el sistema debe exponer, sin autenticacion, las sesiones programadas para el dia actual con los nombres de materia y docente resueltos.
- RF-049C. Consultar Inventario Publico por Laboratorio: el sistema debe exponer, sin autenticacion, el inventario completo (puestos de trabajo y equipos) de un laboratorio.
- RF-049D. Consultar Incidencias Publicas por Laboratorio: el sistema debe exponer, sin autenticacion, unicamente las incidencias activas (`ABIERTA`, `EN_PROCESO`) de un laboratorio.

## Gestion de Inventario

- RF-050. Registrar Puesto de Trabajo: el sistema debe permitir registrar puestos de trabajo asociados a un laboratorio.
- RF-051. Consultar Puestos de Trabajo: el sistema debe permitir consultar puestos de trabajo registrados.
- RF-052. Actualizar Puesto de Trabajo: el sistema debe permitir modificar la informacion de puestos de trabajo.
- RF-053. Cambiar Estado de Puesto de Trabajo: el sistema debe permitir actualizar el estado de un puesto de trabajo.
- RF-054. Eliminar Puesto de Trabajo: el sistema debe permitir eliminar puestos de trabajo registrados.
- RF-055. Consultar Puestos por Laboratorio: el sistema debe permitir consultar los puestos de trabajo pertenecientes a un laboratorio.
- RF-056. Registrar Categoria de Equipo: el sistema debe permitir registrar categorias de equipo indicando nombre, descripcion, tipo (`COMPUTER`, `NETWORK_DEVICE`, `PERIPHERAL`, `INDUSTRIAL_MACHINERY`, `MEDICAL_DEVICE` u `OTHER`) y si soporta software instalado.
- RF-057. Consultar Categorias de Equipo: el sistema debe permitir consultar categorias de equipo registradas.
- RF-058. Actualizar Categoria de Equipo: el sistema debe permitir modificar categorias de equipo.
- RF-059. Eliminar Categoria de Equipo: el sistema debe permitir eliminar categorias que no tengan equipos asociados.
- RF-060. Registrar Equipo: el sistema debe permitir registrar equipos asociados a un laboratorio, una categoria y opcionalmente a un puesto de trabajo.
- RF-061. Consultar Equipos: el sistema debe permitir consultar equipos registrados.
- RF-062. Actualizar Equipo: el sistema debe permitir modificar la informacion de equipos.
- RF-063. Cambiar Estado de Equipo: el sistema debe permitir actualizar el estado operativo de un equipo.
- RF-064. Eliminar Equipo: el sistema debe permitir eliminar equipos registrados.
- RF-065. Consultar Equipos por Laboratorio o Puesto: el sistema debe permitir consultar equipos por laboratorio o por puesto de trabajo.
- RF-066. Registrar Software Instalado: el sistema debe permitir registrar software instalado en un equipo, indicando nombre y version.
- RF-067. Consultar Software Instalado: el sistema debe permitir consultar el software instalado registrado.
- RF-068. Consultar Software Instalado por Equipo: el sistema debe permitir consultar el software instalado de un equipo especifico.
- RF-069. Actualizar Software Instalado: el sistema debe permitir modificar la informacion de software instalado.
- RF-070. Eliminar Software Instalado: el sistema debe permitir eliminar registros de software instalado.
- RF-071. Validar Soporte de Software: el sistema debe impedir registrar software instalado en equipos cuya categoria no tenga soporte de software habilitado.

## Gestion de Incidencias

- RF-072. Registrar Tipo de Incidencia: el sistema debe permitir registrar tipos de incidencia indicando nombre y descripcion, sin limitarse a un catalogo cerrado.
- RF-073. Consultar Tipos de Incidencia: el sistema debe permitir consultar los tipos de incidencia registrados.
- RF-074. Actualizar Tipo de Incidencia: el sistema debe permitir modificar tipos de incidencia registrados.
- RF-075. Eliminar Tipo de Incidencia: el sistema debe permitir eliminar tipos de incidencia que no tengan incidencias asociadas.
- RF-076. Registrar Incidencia: el sistema debe permitir registrar incidencias asociadas a un laboratorio y, opcionalmente, a un equipo o puesto de trabajo del mismo laboratorio.
- RF-077. Consultar Incidencias: el sistema debe permitir consultar incidencias registradas.
- RF-078. Consultar Incidencias por Laboratorio: el sistema debe permitir consultar las incidencias pertenecientes a un laboratorio.
- RF-079. Actualizar Incidencia: el sistema debe permitir modificar la informacion de una incidencia.
- RF-080. Cambiar Estado de Incidencia: el sistema debe permitir actualizar el estado de una incidencia siguiendo la secuencia `ABIERTA -> EN_PROCESO -> RESUELTA -> CERRADA`, exigiendo una solucion registrada para marcarla como resuelta.
- RF-081. Validar Asociacion de Incidencia: el sistema debe impedir asociar a una incidencia un equipo o puesto de trabajo que no pertenezca al laboratorio indicado.
- RF-082. Gestionar Imagenes de Incidencia: el sistema debe permitir cargar, consultar y eliminar hasta tres imagenes opcionales por incidencia.
- RF-083. Validar Imagenes: el sistema debe permitir cargar imagenes en formato `jpg`, `jpeg`, `png` o `webp`, con un tamano maximo de 5 MB por imagen.
- RF-083A. Registrar Reporte Publico: el sistema debe permitir registrar, sin autenticacion, un reporte asociado a un laboratorio (incidencia o solicitud) desde la pantalla publica, exigiendo correo institucional y clasificacion (`INCIDENT`/`REQUEST`).
- RF-083B. Consultar Tipos de Incidencia Publicos: el sistema debe exponer, sin autenticacion, los tipos de incidencia registrados, para clasificar reportes publicos.
- RF-083C. Diferenciar Incidencia de Solicitud: el sistema debe permitir distinguir si un reporte registrado corresponde a una incidencia (falla o dano) o a una solicitud (pedido de apoyo o mantenimiento), compartiendo ambos el mismo flujo de seguimiento.

## Evolucion Futura

- RF-F005. Dashboard Avanzado: visualizacion avanzada con indicadores historicos y monitoreo ampliado.
- RF-F006. Inteligencia Artificial: optimizacion de ocupacion y recomendaciones automaticas.
- RF-F007. MCP y Asistente Inteligente: consultas y acciones mediante lenguaje natural.
