# Reglas de Negocio SIGLA

Este documento define las reglas de negocio principales del Sistema Integral de Gestion de Laboratorios Academicos (SIGLA). Las reglas del MVP son obligatorias salvo que se indique expresamente que corresponden a una fase futura.

## Autenticacion

- RN-001. Solo los usuarios autenticados podran acceder a las funcionalidades protegidas del sistema.
- RN-002. La autenticacion se realizara mediante JWT enviado en el encabezado `Authorization: Bearer <token>`.
- RN-003. Las contrasenas deberan almacenarse usando hash seguro con BCrypt.
- RN-003A. El registro publico creara usuarios con rol `TEACHER`; los usuarios `ADMIN` seran creados mediante datos semilla o gestion administrativa protegida.
- RN-003B. Los usuarios deshabilitados no podran iniciar sesion.

## Academicas

- RN-004. Solo podra existir un unico periodo academico con estado `ACTIVO`.
- RN-005. No sera posible activar un nuevo periodo academico mientras exista otro periodo con estado `ACTIVO`.
- RN-006. Una facultad no podra eliminarse si posee carreras o laboratorios asociados.
- RN-007. Una carrera no podra eliminarse si posee materias asociadas.
- RN-008. Una materia no podra eliminarse si tiene horarios base o sesiones academicas asociadas.
- RN-009. Un docente no podra eliminarse si tiene horarios base o sesiones asociadas.
- RN-010. Un docente solo podra impartir materias registradas en la relacion Docente-Materia.
- RN-053. Toda materia debe tener un semestre valido.

## Laboratorios

- RN-011. El codigo de cada laboratorio debera ser unico dentro del sistema.
- RN-011A. Todo laboratorio debera estar asociado a una categoria de laboratorio registrada.
- RN-012. Solo los laboratorios con estado `ACTIVO` podran utilizarse para programar horarios o sesiones.
- RN-013. La capacidad maxima del laboratorio debera ser mayor que cero.
- RN-054. Todo laboratorio debera pertenecer administrativamente a una facultad existente.
- RN-065. Un laboratorio podra asociarse opcionalmente a un edificio registrado; si se indica un piso, este debera ser coherente con la cantidad de pisos definida para ese edificio (cuando dicha cantidad este definida).
- RN-066. Un edificio no podra eliminarse si posee laboratorios asociados.

## Horarios Base

- RN-014. No podran existir dos horarios base con el mismo laboratorio, mismo dia de la semana, horarios superpuestos y mismo periodo academico.
- RN-015. No podran existir dos horarios base con el mismo docente, mismo dia de la semana, horarios superpuestos y mismo periodo academico.
- RN-016. Antes de registrar un horario base debera existir la relacion entre el docente y la materia correspondiente.

## Sesiones

- RN-017. Las sesiones academicas se generaran automaticamente a partir de los horarios base registrados para un periodo academico, copiando docente, materia, laboratorio, franja horaria y cantidad de estudiantes registrados.
- RN-057. La generacion automatica de sesiones no debera crear sesiones duplicadas para el mismo horario base y fecha.
- RN-058. Cuando la generacion automatica reciba una lista de horarios base, todos deberan existir y pertenecer al periodo academico solicitado.
- RN-018. Las sesiones creadas manualmente deberan cumplir las mismas validaciones de conflicto aplicadas a los horarios base.
- RN-019. Una sesion solo podra tener uno de estos estados: `PROGRAMADA`, `EN_CURSO`, `FINALIZADA`, `CANCELADA`.
- RN-020. Las transiciones validas son `PROGRAMADA -> EN_CURSO`, `PROGRAMADA -> CANCELADA` y `EN_CURSO -> FINALIZADA`.
- RN-021. La asistencia docente solo podra registrarse como `LLEGO`, `RETRASO`, `NO_LLEGO` o `NO_REGISTRADA`.
- RN-022. La cantidad de estudiantes registrados y la cantidad de estudiantes asistentes de una sesion deberan ser mayores o iguales a cero.
- RN-055. La cantidad de estudiantes registrados de un horario base se replicara en las sesiones generadas automaticamente desde dicho horario.
- RN-056. La cantidad de estudiantes asistentes se registrara y modificara por sesion sin alterar la cantidad planificada de estudiantes registrados.

## Dashboard

- RN-023. La ocupacion de un laboratorio se calculara como `(cantidad de estudiantes asistentes de la sesion en curso / capacidad maxima del laboratorio) * 100`.
- RN-024. Cuando un laboratorio no tenga una sesion `EN_CURSO`, el dashboard debera mostrarlo como libre.
- RN-025. Los indicadores del dashboard se calcularan bajo demanda durante el MVP.

## Inventario

- RN-031. Todo puesto de trabajo debera pertenecer a un unico laboratorio.
- RN-031A. El codigo de cada puesto de trabajo debera ser unico dentro del sistema.
- RN-031B. No podran existir dos puestos de trabajo con la misma fila y columna dentro de un mismo laboratorio.
- RN-031C. No podra registrarse un nuevo puesto de trabajo si el laboratorio ya alcanzo la cantidad de puestos igual a su `capacity` declarada (la capacidad es un tope maximo, no un valor obligatorio a alcanzar; un laboratorio puede tener menos puestos que su capacidad mientras se completa su registro).
- RN-032. Un equipo podra estar asociado como maximo a un unico puesto de trabajo.
- RN-032A. Un puesto de trabajo podra tener como maximo un equipo asociado.
- RN-032B. Si un equipo se asocia a un puesto de trabajo, el puesto debera pertenecer al mismo laboratorio del equipo.
- RN-032C. Todo equipo debera pertenecer a una categoria de equipo registrada.
- RN-032D. Toda categoria de equipo debera clasificarse con un tipo valido: `COMPUTER`, `NETWORK_DEVICE`, `PERIPHERAL`, `INDUSTRIAL_MACHINERY`, `MEDICAL_DEVICE` u `OTHER`.
- RN-032E. Toda categoria de equipo debera indicar si soporta administracion de software instalado mediante `supportsSoftware`.
- RN-033. El software instalado solo podra registrarse para equipos cuya categoria tenga soporte de software habilitado.
- RN-034. Los equipos deberan mantener un estado operativo valido: `ACTIVE`, `INACTIVE`, `DAMAGED` o `UNDER_MAINTENANCE`.
- RN-035. No podra eliminarse un laboratorio que posea puestos o equipos registrados.

## Incidencias

- RN-036. Toda incidencia debera estar asociada a un laboratorio (obligatorio); opcionalmente puede asociarse tambien a un equipo o a un puesto de trabajo, los cuales deberan pertenecer a ese mismo laboratorio.
- RN-036A. Toda incidencia debera clasificarse mediante un tipo de incidencia registrado. El tipo de incidencia es un catalogo abierto y administrable, aplicable a cualquier tipo de laboratorio, no limitado a un conjunto cerrado de valores.
- RN-037. Toda incidencia debera registrar prioridad: `LOW`, `MEDIUM`, `HIGH` o `CRITICAL`.
- RN-038. Toda incidencia debera mantener estado: `OPEN`, `IN_PROGRESS`, `RESOLVED` o `CLOSED`.
- RN-038A. Las transiciones de estado validas son `OPEN -> IN_PROGRESS`, `IN_PROGRESS -> RESOLVED` y `RESOLVED -> CLOSED`, sin saltos ni retrocesos. La transicion a `RESOLVED` requiere registrar una solucion.
- RN-067. Todo reporte creado desde la pantalla publica (`POST /api/v1/public/incidents`) debera incluir un correo institucional con formato de correo valido. En el flujo autenticado el campo es opcional.
- RN-068. Todo reporte debera clasificarse mediante `reportKind` como incidencia (`INCIDENT`, falla o dano) o solicitud (`REQUEST`, pedido de apoyo o mantenimiento). Ambas clasificaciones comparten el mismo modelo y flujo de seguimiento.

## Imagenes

- RN-059. Las imagenes deberan almacenarse en Supabase Storage; PostgreSQL almacenara unicamente metadata, ruta de almacenamiento y URL de consulta.
- RN-060. Un usuario podra tener como maximo una imagen de perfil.
- RN-061. Un laboratorio podra tener como maximo tres imagenes asociadas.
- RN-062. Una incidencia podra tener como maximo tres imagenes de evidencia.
- RN-063. Cada imagen debera pesar como maximo 5 MB.
- RN-064. Los formatos permitidos para imagenes seran `jpg`, `jpeg`, `png` y `webp`.
- RN-069. Como maximo una de las imagenes de un laboratorio podra marcarse como portada (`isCover`); esta es la que se muestra como fondo de la tarjeta del laboratorio en la pantalla publica. La primera imagen cargada se marca como portada automaticamente; un administrador podra cambiarla posteriormente.
- RN-070. Un reporte publico de incidencia o solicitud (`POST /api/v1/public/incidents`) podra incluir hasta tres imagenes de evidencia, cargadas despues de crear el reporte mediante `POST /api/v1/public/incidents/{incidentId}/images`, sujeto al mismo limite y validaciones que el endpoint autenticado.

## Integridad

- RN-026. Las relaciones entre entidades deberan mantenerse mediante claves foraneas para evitar registros huerfanos.
- RN-027. Toda modificacion realizada por los usuarios debera almacenarse de forma persistente en PostgreSQL.
- RN-028. Las operaciones que involucren multiples cambios relacionados deberan ejecutarse de manera transaccional.

## Evolucion

- RN-029. La incorporacion de Inventario, Incidencias, Dashboard Avanzado, Inteligencia Artificial y MCP no debera requerir modificaciones significativas en la arquitectura existente.
- RN-030. Toda nueva funcionalidad debera respetar la organizacion modular y la Arquitectura Hexagonal definida para el proyecto.

## Reglas Futuras

- RN-039. Toda modificacion sobre una incidencia debera conservar historial de cambios (diferida; el modulo de incidencias se implemento sin auditoria de cambios en esta iteracion).
- RN-040. El dashboard avanzado debera permitir consultar indicadores historicos de ocupacion y utilizacion.
- RN-041. Los indicadores deberan calcularse usando solo informacion persistida.
- RN-042. El sistema podra incorporar WebSockets sin afectar modulos existentes.
- RN-043. La representacion grafica de laboratorios debera corresponder con la distribucion fisica registrada.
- RN-044. Las recomendaciones de IA deberan basarse solo en informacion academica y operativa registrada en SIGLA.
- RN-045. Toda recomendacion debera registrar fecha, motivo, estado y laboratorio analizado.
- RN-046. Las recomendaciones de IA no modificaran automaticamente la planificacion academica.
- RN-047. Las predicciones de ocupacion deberan considerar informacion historica persistida.
- RN-048. Las consultas mediante lenguaje natural deberan respetar los permisos del usuario autenticado.
- RN-049. El asistente inteligente solo podra ejecutar operaciones autorizadas por el usuario y permitidas por el sistema.
- RN-050. Toda accion ejecutada mediante el asistente inteligente debera registrarse para auditoria.
- RN-051. El asistente no debera exponer informacion sensible o restringida a usuarios sin permisos.
- RN-052. Las respuestas del asistente deberan construirse usando exclusivamente contexto disponible en SIGLA o servicios externos autorizados.
