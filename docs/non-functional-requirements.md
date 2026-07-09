# Requerimientos No Funcionales SIGLA

Este documento define los requerimientos no funcionales del Sistema Integral de Gestion de Laboratorios Academicos (SIGLA). Estos requerimientos establecen criterios de arquitectura, tecnologia, seguridad, rendimiento, confiabilidad, usabilidad, mantenibilidad, calidad, despliegue y evolucion futura.

## Arquitectura y Diseno

- RNF-001. Arquitectura Modular: el sistema debera desarrollarse utilizando una arquitectura modular que permita la separacion de responsabilidades.
- RNF-002. Escalabilidad Arquitectonica: la estructura del proyecto debera permitir la incorporacion de modulos adicionales sin requerir una reestructuracion significativa del sistema. Los modulos Inventario e Incidencias ya se incorporaron bajo esta premisa; Inteligencia Artificial y MCP quedan pendientes.
- RNF-003. Separacion de Modulos mediante Arquitectura Hexagonal: el backend debera implementar los modulos correspondientes con estructura interna basada en arquitectura hexagonal.
- RNF-004. Independencia del Frontend: el backend debera exponer una API REST independiente del frontend para permitir futuras integraciones con aplicaciones web, moviles o servicios externos.

### Estructura Hexagonal por Modulo

```text
modulo/
+-- application/
+-- domain/
`-- infrastructure/
```

## Tecnologia

- RNF-006. Backend: el backend debera desarrollarse utilizando Java 21 y Spring Boot 3.5.x.
- RNF-007. Frontend: el frontend debera desarrollarse utilizando React y TypeScript.
- RNF-008. Base de Datos: el sistema debera utilizar PostgreSQL como base de datos principal.
- RNF-009. Persistencia: toda la informacion academica y operativa debera almacenarse de manera persistente en la base de datos.

## Seguridad

- RNF-010. Autenticacion: el sistema debera requerir autenticacion para acceder a funcionalidades protegidas, mediante Spring Security o Clerk.
- RNF-011. Proteccion de Contrasenas: las contrasenas deberan almacenarse utilizando algoritmos de hash seguros, por ejemplo BCrypt.
- RNF-012. Control de Acceso: el sistema debera restringir el acceso a funcionalidades administrativas a usuarios autenticados. Como unica excepcion, los endpoints de solo lectura bajo `/api/v1/public/**` (pantalla publica del modulo `dashboard`) quedan exentos de autenticacion, dado que exponen unicamente datos operativos de solo lectura destinados a una pantalla fisica instalada en el laboratorio.
- RNF-013. Validacion de Entradas: todos los datos recibidos desde el cliente deberan ser validados antes de ser procesados.
- RNF-014. Manejo Seguro de Errores: el sistema no debera exponer consultas SQL, stack traces ni configuracion interna en las respuestas enviadas al cliente.

## Rendimiento

- RNF-015. Tiempo de Respuesta: las operaciones CRUD deberan responder en un tiempo promedio inferior a 3 segundos bajo condiciones normales de uso.
- RNF-016. Consultas de Dashboard: la carga inicial del dashboard debera completarse en menos de 5 segundos bajo condiciones normales.
- RNF-017. Consumo de Recursos: el sistema debera optimizar el uso de memoria y procesamiento para operar adecuadamente en entornos academicos de recursos limitados.

## Disponibilidad y Confiabilidad

- RNF-018. Integridad de Datos: el sistema debera garantizar la integridad referencial entre las entidades relacionadas.
- RNF-019. Consistencia de Informacion: las operaciones criticas deberan ejecutarse de forma transaccional para evitar inconsistencias en los datos.
- RNF-020. Recuperacion ante Errores: el sistema debera registrar errores de aplicacion para facilitar tareas de diagnostico y mantenimiento.

## Usabilidad

- RNF-021. Interfaz Responsiva: la interfaz debera adaptarse correctamente a computadoras de escritorio, tablets y dispositivos moviles.
- RNF-022. Consistencia Visual: todas las interfaces deberan mantener una identidad visual uniforme.
- RNF-023. Navegacion Intuitiva: las funcionalidades principales deberan ser accesibles en un maximo de tres niveles de navegacion.
- RNF-024. Retroalimentacion al Usuario: el sistema debera mostrar mensajes claros ante operaciones exitosas, advertencias, errores y validaciones.

## Mantenibilidad

- RNF-025. Codigo Documentado: el codigo debera incluir documentacion minima en componentes criticos y reglas de negocio complejas.
- RNF-026. Convenciones de Desarrollo: el proyecto debera seguir estandares de nomenclatura y estructura consistentes.
- RNF-027. Gestion de Dependencias: las dependencias utilizadas deberan administrarse mediante herramientas oficiales del ecosistema, por ejemplo Maven.
- RNF-028. Control de Versiones: todo el desarrollo debera gestionarse mediante Git.

## Calidad

- RNF-030. Validacion de Reglas de Negocio: las reglas de negocio criticas deberan implementarse en la capa de application.
- RNF-031. Manejo de Excepciones: el sistema debera implementar un mecanismo centralizado para el manejo de excepciones en cada modulo.
- RNF-032. DTOs: los endpoints no deberan exponer entidades JPA directamente.
- RNF-033. API Consistente: la API debera mantener una estructura uniforme para URLs, respuestas, errores y paginacion futura.

### Convencion de API

```text
/api/v1/<modulo>
```

## Despliegue

- RNF-034. Contenerizacion: la aplicacion debera poder ejecutarse mediante Docker.
- RNF-035. Configuracion Externa: los parametros de configuracion deberan gestionarse mediante variables de entorno.
- RNF-036. Portabilidad: el sistema debera poder desplegarse en una nube de infraestructura.

## Evolucion Futura

Estos requerimientos no corresponden al MVP, pero deben ser considerados en la arquitectura base.

- RNF-039. Compatibilidad con Tiempo Real: la arquitectura debera permitir incorporar WebSockets en futuras versiones.
- RNF-040. Compatibilidad con IA y MCP: la arquitectura debera permitir integrar servicios de Inteligencia Artificial y MCP mediante APIs o adaptadores sin afectar los modulos academicos existentes.
