# Contratos de API

Sistema Integral de Gestion de Laboratorios Academicos (SIGLA)

## 1. Descripcion del Documento

Este documento describe los contratos REST expuestos por el backend de SIGLA.

Incluye los endpoints disponibles, los parametros que reciben, los cuerpos de solicitud esperados y las respuestas devueltas por cada modulo.

La documentacion funcional se mantiene en espanol. Los nombres de campos, rutas y valores tecnicos se documentan en ingles, siguiendo las convenciones de implementacion del backend.

## 2. Convenciones Generales

- Prefijo base: `/api/v1`
- Formato de datos: `application/json`
- Identificadores: `UUID`
- Fechas: `YYYY-MM-DD`
- Horas: `HH:mm:ss`
- Timestamps: ISO-8601
- Eliminaciones exitosas: `200 OK` con mensaje en texto plano.
- Creaciones exitosas: `201 Created` con el recurso creado.
- Consultas exitosas: `200 OK`.
- Si no existe periodo academico activo: `204 No Content`.

## 3. Respuesta de Error

Los controladores devuelven una estructura de error equivalente a:

```json
{
  "timestamp": "2026-07-03T12:00:00Z",
  "status": 400,
  "error": "Bad Request",
  "message": "La validacion de la solicitud fallo",
  "details": ["name: El nombre es obligatorio"]
}
```

## 4. Auth - Autenticacion

### AuthResponse

```json
{
  "tokenType": "Bearer",
  "accessToken": "jwt",
  "user": {
    "id": "uuid",
    "firstName": "string",
    "lastName": "string",
    "email": "string",
    "role": "ADMIN | TEACHER",
    "enabled": true,
    "createdAt": "timestamp",
    "updatedAt": "timestamp"
  }
}
```

| Metodo | Endpoint                | Descripcion                                                      | Entrada                                 | Respuesta                                   |
| ------ | ----------------------- | ---------------------------------------------------------------- | --------------------------------------- | ------------------------------------------- |
| POST   | `/api/v1/auth/login`    | Autentica un usuario y devuelve un JWT.                          | `LoginRequest`                          | `200 OK` + `AuthResponse`                   |
| POST   | `/api/v1/auth/register` | Registra un usuario publico con rol `TEACHER` y devuelve un JWT. | `RegisterRequest`                       | `201 Created` + `AuthResponse`              |
| GET    | `/api/v1/auth/me`       | Obtiene el usuario autenticado desde el JWT.                     | Header `Authorization: Bearer <token>`. | `200 OK` + `UserResponse`                   |
| POST   | `/api/v1/auth/logout`   | Cierra la sesion en cliente eliminando el JWT local.             | Header `Authorization: Bearer <token>`. | `200 OK` + `"Sesion cerrada correctamente"` |

### LoginRequest

```json
{
  "email": "string",
  "password": "string"
}
```

### RegisterRequest

```json
{
  "firstName": "string",
  "lastName": "string",
  "email": "string",
  "password": "string"
}
```

## 5. Auth - Usuarios

### UserResponse

```json
{
  "id": "uuid",
  "firstName": "string",
  "lastName": "string",
  "email": "string",
  "role": "ADMIN | TEACHER",
  "enabled": true,
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                     | Descripcion                                   | Entrada                                   | Respuesta                                                |
| ------ | ---------------------------- | --------------------------------------------- | ----------------------------------------- | -------------------------------------------------------- |
| POST   | `/api/v1/users`              | Crea un usuario.                              | `CreateUserRequest`                       | `201 Created` + `UserResponse`                           |
| GET    | `/api/v1/users`              | Lista usuarios.                               | Query opcional: `role`.                   | `200 OK` + `UserResponse[]`                              |
| GET    | `/api/v1/users/{id}`         | Obtiene un usuario por id.                    | Path: `id` UUID.                          | `200 OK` + `UserResponse`                                |
| PUT    | `/api/v1/users/{id}`         | Actualiza datos basicos de usuario.           | Path: `id` UUID + `UpdateUserRequest`     | `200 OK` + `UserResponse`                                |
| PATCH  | `/api/v1/users/{id}/role`    | Cambia el rol de usuario.                     | Path: `id` UUID + `ChangeUserRoleRequest` | `200 OK` + `UserResponse`                                |
| PATCH  | `/api/v1/users/{id}/enable`  | Habilita un usuario.                          | Path: `id` UUID.                          | `200 OK` + `UserResponse`                                |
| PATCH  | `/api/v1/users/{id}/disable` | Deshabilita un usuario.                       | Path: `id` UUID.                          | `200 OK` + `UserResponse`                                |
| DELETE | `/api/v1/users/{id}`         | Elimina un usuario.                           | Path: `id` UUID.                          | `200 OK` + `"Usuario eliminado correctamente"`           |
| POST   | `/api/v1/users/{id}/image`   | Carga o reemplaza la imagen del usuario.      | Path: `id` UUID + multipart `file`.       | `200 OK` + `UserImageResponse`                           |
| GET    | `/api/v1/users/{id}/image`   | Obtiene la metadata de la imagen del usuario. | Path: `id` UUID.                          | `200 OK` + `UserImageResponse`                           |
| DELETE | `/api/v1/users/{id}/image`   | Elimina la imagen del usuario.                | Path: `id` UUID.                          | `200 OK` + `"Imagen de usuario eliminada correctamente"` |

### UserImageResponse

```json
{
  "id": "uuid",
  "userId": "uuid",
  "fileName": "string",
  "contentType": "image/jpeg | image/png | image/webp",
  "sizeBytes": 0,
  "storagePath": "string",
  "publicUrl": "string",
  "createdAt": "timestamp"
}
```

### CreateUserRequest

```json
{
  "firstName": "string",
  "lastName": "string",
  "email": "string",
  "password": "string",
  "role": "ADMIN | TEACHER",
  "enabled": true
}
```

### UpdateUserRequest

```json
{
  "firstName": "string",
  "lastName": "string",
  "email": "string"
}
```

### ChangeUserRoleRequest

```json
{
  "role": "ADMIN | TEACHER"
}
```

## 6. Academic - Facultades

### FacultyResponse

```json
{
  "id": "uuid",
  "name": "string",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                 | Descripcion                  | Entrada                                  | Respuesta                                       |
| ------ | ------------------------ | ---------------------------- | ---------------------------------------- | ----------------------------------------------- |
| POST   | `/api/v1/faculties`      | Crea una facultad.           | `CreateFacultyRequest`                   | `201 Created` + `FacultyResponse`               |
| GET    | `/api/v1/faculties`      | Lista facultades.            | No requiere body.                        | `200 OK` + `FacultyResponse[]`                  |
| GET    | `/api/v1/faculties/{id}` | Obtiene una facultad por id. | Path: `id` UUID.                         | `200 OK` + `FacultyResponse`                    |
| PUT    | `/api/v1/faculties/{id}` | Actualiza una facultad.      | Path: `id` UUID + `UpdateFacultyRequest` | `200 OK` + `FacultyResponse`                    |
| DELETE | `/api/v1/faculties/{id}` | Elimina una facultad.        | Path: `id` UUID.                         | `200 OK` + `"Facultad eliminada correctamente"` |

### CreateFacultyRequest / UpdateFacultyRequest

```json
{
  "name": "string"
}
```

## 7. Academic - Carreras

### AcademicProgramResponse

```json
{
  "id": "uuid",
  "facultyId": "uuid",
  "name": "string",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                          | Descripcion                  | Entrada                                          | Respuesta                                      |
| ------ | ------------------------------------------------- | ---------------------------- | ------------------------------------------------ | ---------------------------------------------- |
| POST   | `/api/v1/academic-programs`                       | Crea una carrera.            | `CreateAcademicProgramRequest`                   | `201 Created` + `AcademicProgramResponse`      |
| GET    | `/api/v1/academic-programs`                       | Lista carreras.              | No requiere body.                                | `200 OK` + `AcademicProgramResponse[]`         |
| GET    | `/api/v1/academic-programs/{id}`                  | Obtiene una carrera por id.  | Path: `id` UUID.                                 | `200 OK` + `AcademicProgramResponse`           |
| GET    | `/api/v1/faculties/{facultyId}/academic-programs` | Lista carreras por facultad. | Path: `facultyId` UUID.                          | `200 OK` + `AcademicProgramResponse[]`         |
| PUT    | `/api/v1/academic-programs/{id}`                  | Actualiza una carrera.       | Path: `id` UUID + `UpdateAcademicProgramRequest` | `200 OK` + `AcademicProgramResponse`           |
| DELETE | `/api/v1/academic-programs/{id}`                  | Elimina una carrera.         | Path: `id` UUID.                                 | `200 OK` + `"Carrera eliminada correctamente"` |

### CreateAcademicProgramRequest / UpdateAcademicProgramRequest

```json
{
  "facultyId": "uuid",
  "name": "string"
}
```

## 8. Academic - Periodos Academicos

### AcademicPeriodResponse

```json
{
  "id": "uuid",
  "name": "string",
  "startDate": "YYYY-MM-DD",
  "endDate": "YYYY-MM-DD",
  "status": "ACTIVE | CLOSED",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                 | Descripcion                     | Entrada                                         | Respuesta                                                |
| ------ | ---------------------------------------- | ------------------------------- | ----------------------------------------------- | -------------------------------------------------------- |
| POST   | `/api/v1/academic-periods`               | Crea un periodo academico.      | `CreateAcademicPeriodRequest`                   | `201 Created` + `AcademicPeriodResponse`                 |
| GET    | `/api/v1/academic-periods`               | Lista periodos academicos.      | No requiere body.                               | `200 OK` + `AcademicPeriodResponse[]`                    |
| GET    | `/api/v1/academic-periods/active`        | Obtiene el periodo activo.      | No requiere body.                               | `200 OK` + `AcademicPeriodResponse` o `204 No Content`   |
| GET    | `/api/v1/academic-periods/{id}`          | Obtiene un periodo por id.      | Path: `id` UUID.                                | `200 OK` + `AcademicPeriodResponse`                      |
| PUT    | `/api/v1/academic-periods/{id}`          | Actualiza un periodo academico. | Path: `id` UUID + `UpdateAcademicPeriodRequest` | `200 OK` + `AcademicPeriodResponse`                      |
| PATCH  | `/api/v1/academic-periods/{id}/activate` | Activa un periodo academico.    | Path: `id` UUID.                                | `200 OK` + `AcademicPeriodResponse`                      |
| PATCH  | `/api/v1/academic-periods/{id}/close`    | Cierra un periodo academico.    | Path: `id` UUID.                                | `200 OK` + `AcademicPeriodResponse`                      |
| DELETE | `/api/v1/academic-periods/{id}`          | Elimina un periodo academico.   | Path: `id` UUID.                                | `200 OK` + `"Periodo academico eliminado correctamente"` |

### CreateAcademicPeriodRequest / UpdateAcademicPeriodRequest

```json
{
  "name": "string",
  "startDate": "YYYY-MM-DD",
  "endDate": "YYYY-MM-DD",
  "status": "ACTIVE | CLOSED"
}
```

## 9. Academic - Materias

### SubjectResponse

```json
{
  "id": "uuid",
  "academicProgramId": "uuid",
  "name": "string",
  "semester": 1,
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                                 | Descripcion                 | Entrada                                  | Respuesta                                      |
| ------ | -------------------------------------------------------- | --------------------------- | ---------------------------------------- | ---------------------------------------------- |
| POST   | `/api/v1/subjects`                                       | Crea una materia.           | `CreateSubjectRequest`                   | `201 Created` + `SubjectResponse`              |
| GET    | `/api/v1/subjects`                                       | Lista materias.             | No requiere body.                        | `200 OK` + `SubjectResponse[]`                 |
| GET    | `/api/v1/subjects/{id}`                                  | Obtiene una materia por id. | Path: `id` UUID.                         | `200 OK` + `SubjectResponse`                   |
| GET    | `/api/v1/academic-programs/{academicProgramId}/subjects` | Lista materias por carrera. | Path: `academicProgramId` UUID.          | `200 OK` + `SubjectResponse[]`                 |
| PUT    | `/api/v1/subjects/{id}`                                  | Actualiza una materia.      | Path: `id` UUID + `UpdateSubjectRequest` | `200 OK` + `SubjectResponse`                   |
| DELETE | `/api/v1/subjects/{id}`                                  | Elimina una materia.        | Path: `id` UUID.                         | `200 OK` + `"Materia eliminada correctamente"` |

### CreateSubjectRequest / UpdateSubjectRequest

```json
{
  "academicProgramId": "uuid",
  "name": "string",
  "semester": 1
}
```

## 10. Academic - Asignacion Docente-Materia

### TeacherSubjectAssignmentResponse

```json
{
  "id": "uuid",
  "teacherId": "uuid",
  "subjectId": "uuid",
  "status": "ACTIVE | INACTIVE",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                              | Descripcion                          | Entrada                                                   | Respuesta                                                         |
| ------ | ----------------------------------------------------- | ------------------------------------ | --------------------------------------------------------- | ----------------------------------------------------------------- |
| POST   | `/api/v1/teacher-subject-assignments`                 | Crea una asignacion docente-materia. | `CreateTeacherSubjectAssignmentRequest`                   | `201 Created` + `TeacherSubjectAssignmentResponse`                |
| GET    | `/api/v1/teacher-subject-assignments`                 | Lista asignaciones.                  | No requiere body.                                         | `200 OK` + `TeacherSubjectAssignmentResponse[]`                   |
| GET    | `/api/v1/teacher-subject-assignments/{id}`            | Obtiene una asignacion por id.       | Path: `id` UUID.                                          | `200 OK` + `TeacherSubjectAssignmentResponse`                     |
| GET    | `/api/v1/users/{teacherId}/subject-assignments`       | Lista asignaciones por docente.      | Path: `teacherId` UUID.                                   | `200 OK` + `TeacherSubjectAssignmentResponse[]`                   |
| GET    | `/api/v1/subjects/{subjectId}/teacher-assignments`    | Lista asignaciones por materia.      | Path: `subjectId` UUID.                                   | `200 OK` + `TeacherSubjectAssignmentResponse[]`                   |
| PUT    | `/api/v1/teacher-subject-assignments/{id}`            | Actualiza una asignacion.            | Path: `id` UUID + `UpdateTeacherSubjectAssignmentRequest` | `200 OK` + `TeacherSubjectAssignmentResponse`                     |
| PATCH  | `/api/v1/teacher-subject-assignments/{id}/activate`   | Activa una asignacion.               | Path: `id` UUID.                                          | `200 OK` + `TeacherSubjectAssignmentResponse`                     |
| PATCH  | `/api/v1/teacher-subject-assignments/{id}/deactivate` | Desactiva una asignacion.            | Path: `id` UUID.                                          | `200 OK` + `TeacherSubjectAssignmentResponse`                     |
| DELETE | `/api/v1/teacher-subject-assignments/{id}`            | Elimina una asignacion.              | Path: `id` UUID.                                          | `200 OK` + `"Asignacion docente-materia eliminada correctamente"` |

### CreateTeacherSubjectAssignmentRequest / UpdateTeacherSubjectAssignmentRequest

```json
{
  "teacherId": "uuid",
  "subjectId": "uuid",
  "status": "ACTIVE | INACTIVE"
}
```

## 11. Laboratory - Laboratorios

### LaboratoryCategoryResponse

```json
{
  "id": "uuid",
  "name": "string",
  "description": "string",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                             | Descripcion                        | Entrada                                             | Respuesta                                                       |
| ------ | ------------------------------------ | ---------------------------------- | --------------------------------------------------- | --------------------------------------------------------------- |
| POST   | `/api/v1/laboratory-categories`      | Crea una categoria de laboratorio. | `CreateLaboratoryCategoryRequest`                   | `201 Created` + `LaboratoryCategoryResponse`                    |
| GET    | `/api/v1/laboratory-categories`      | Lista categorias de laboratorio.   | No requiere body.                                   | `200 OK` + `LaboratoryCategoryResponse[]`                       |
| GET    | `/api/v1/laboratory-categories/{id}` | Obtiene una categoria por id.      | Path: `id` UUID.                                    | `200 OK` + `LaboratoryCategoryResponse`                         |
| PUT    | `/api/v1/laboratory-categories/{id}` | Actualiza una categoria.           | Path: `id` UUID + `UpdateLaboratoryCategoryRequest` | `200 OK` + `LaboratoryCategoryResponse`                         |
| DELETE | `/api/v1/laboratory-categories/{id}` | Elimina una categoria.             | Path: `id` UUID.                                    | `200 OK` + `"Categoria de laboratorio eliminada correctamente"` |

### CreateLaboratoryCategoryRequest / UpdateLaboratoryCategoryRequest

```json
{
  "name": "string",
  "description": "string"
}
```

### BuildingResponse

```json
{
  "id": "uuid",
  "name": "string",
  "description": "string | null",
  "totalFloors": 4,
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                 | Descripcion                | Entrada                          | Respuesta                                |
| ------ | ------------------------ | --------------------------- | --------------------------------- | ----------------------------------------- |
| POST   | `/api/v1/buildings`      | Crea un edificio.           | `CreateBuildingRequest`           | `201 Created` + `BuildingResponse`        |
| GET    | `/api/v1/buildings`      | Lista edificios.            | No requiere body.                 | `200 OK` + `BuildingResponse[]`           |
| GET    | `/api/v1/buildings/{id}` | Obtiene un edificio por id. | Path: `id` UUID.                  | `200 OK` + `BuildingResponse`             |
| PUT    | `/api/v1/buildings/{id}` | Actualiza un edificio.      | Path: `id` UUID + `UpdateBuildingRequest` | `200 OK` + `BuildingResponse`      |
| DELETE | `/api/v1/buildings/{id}` | Elimina un edificio.        | Path: `id` UUID.                  | `200 OK` + `"Edificio eliminado correctamente"` |

No se puede eliminar un edificio con laboratorios asociados. `totalFloors` es opcional; si se define, el `floor` de cada laboratorio asociado a ese edificio no puede superarlo.

### CreateBuildingRequest / UpdateBuildingRequest

```json
{
  "name": "string",
  "description": "string | null",
  "totalFloors": 4
}
```

### LaboratoryResponse

```json
{
  "id": "uuid",
  "facultyId": "uuid",
  "categoryId": "uuid",
  "code": "string",
  "name": "string",
  "capacity": 30,
  "status": "ACTIVE | UNDER_MAINTENANCE | CLOSED",
  "buildingId": "uuid | null",
  "floor": 2,
  "locationDescription": "string | null",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

`buildingId`, `floor` y `locationDescription` son opcionales. Si se envia `floor`, debe ser coherente con `totalFloors` del edificio indicado (cuando este definido).

| Metodo | Endpoint                                     | Descripcion                          | Entrada                                              | Respuesta                                                    |
| ------ | -------------------------------------------- | ------------------------------------ | ---------------------------------------------------- | ------------------------------------------------------------ |
| POST   | `/api/v1/laboratories`                       | Crea un laboratorio.                 | `CreateLaboratoryRequest`                            | `201 Created` + `LaboratoryResponse`                         |
| GET    | `/api/v1/laboratories`                       | Lista laboratorios.                  | Query opcional: `status`, `categoryId`, `facultyId`. | `200 OK` + `LaboratoryResponse[]`                            |
| GET    | `/api/v1/laboratories/{id}`                  | Obtiene un laboratorio por id.       | Path: `id` UUID.                                     | `200 OK` + `LaboratoryResponse`                              |
| PUT    | `/api/v1/laboratories/{id}`                  | Actualiza un laboratorio.            | Path: `id` UUID + `UpdateLaboratoryRequest`          | `200 OK` + `LaboratoryResponse`                              |
| PATCH  | `/api/v1/laboratories/{id}/status`           | Actualiza el estado del laboratorio. | Path: `id` UUID + `UpdateLaboratoryStatusRequest`    | `200 OK` + `LaboratoryResponse`                              |
| DELETE | `/api/v1/laboratories/{id}`                  | Elimina un laboratorio.              | Path: `id` UUID.                                     | `200 OK` + `"Laboratorio eliminado correctamente"`           |
| POST   | `/api/v1/laboratories/{id}/images`           | Carga una imagen del laboratorio.    | Path: `id` UUID + multipart `file`.                  | `200 OK` + `LaboratoryImageResponse`                         |
| GET    | `/api/v1/laboratories/{id}/images`           | Lista imagenes del laboratorio, portada primero.  | Path: `id` UUID.                        | `200 OK` + `LaboratoryImageResponse[]`                       |
| DELETE | `/api/v1/laboratories/{id}/images/{imageId}` | Elimina una imagen del laboratorio.  | Path: `id` UUID + `imageId` UUID.                    | `200 OK` + `"Imagen de laboratorio eliminada correctamente"` |
| PATCH  | `/api/v1/laboratories/{id}/images/{imageId}/cover` | Marca una imagen como portada del laboratorio (las demas se desmarcan). | Path: `id` UUID + `imageId` UUID. | `200 OK` + `LaboratoryImageResponse[]` (lista actualizada, portada primero) |

### LaboratoryImageResponse

```json
{
  "id": "uuid",
  "laboratoryId": "uuid",
  "fileName": "string",
  "contentType": "image/jpeg | image/png | image/webp",
  "sizeBytes": 0,
  "storagePath": "string",
  "publicUrl": "string",
  "createdAt": "timestamp",
  "isCover": false
}
```

La primera imagen cargada para un laboratorio se marca como portada (`isCover: true`) automaticamente; un administrador puede cambiarla luego con el endpoint `PATCH .../cover`. `GET /api/v1/laboratories/{id}/images` siempre devuelve la portada en la posicion 0.

### CreateLaboratoryRequest / UpdateLaboratoryRequest

```json
{
  "facultyId": "uuid",
  "categoryId": "uuid",
  "code": "string",
  "name": "string",
  "capacity": 30,
  "buildingId": "uuid | null",
  "floor": 2,
  "locationDescription": "string | null"
}
```

### UpdateLaboratoryStatusRequest

```json
{
  "status": "ACTIVE | UNDER_MAINTENANCE | CLOSED"
}
```

## 12. Scheduling - Horarios Base

### BaseScheduleResponse

```json
{
  "id": "uuid",
  "academicPeriodId": "uuid",
  "teacherId": "uuid",
  "subjectId": "uuid",
  "laboratoryId": "uuid",
  "weekDay": "MONDAY | TUESDAY | WEDNESDAY | THURSDAY | FRIDAY | SATURDAY",
  "startTime": "HH:mm:ss",
  "endTime": "HH:mm:ss",
  "registeredStudentCount": 30,
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                                     | Descripcion                     | Entrada                                       | Respuesta                                           |
| ------ | ------------------------------------------------------------ | ------------------------------- | --------------------------------------------- | --------------------------------------------------- |
| POST   | `/api/v1/base-schedules`                                     | Crea un horario base.           | `CreateBaseScheduleRequest`                   | `201 Created` + `BaseScheduleResponse`              |
| GET    | `/api/v1/base-schedules`                                     | Lista horarios base.            | No requiere body.                             | `200 OK` + `BaseScheduleResponse[]`                 |
| GET    | `/api/v1/base-schedules/{id}`                                | Obtiene un horario base por id. | Path: `id` UUID.                              | `200 OK` + `BaseScheduleResponse`                   |
| GET    | `/api/v1/academic-periods/{academicPeriodId}/base-schedules` | Lista horarios por periodo.     | Path: `academicPeriodId` UUID.                | `200 OK` + `BaseScheduleResponse[]`                 |
| GET    | `/api/v1/users/{teacherId}/base-schedules`                   | Lista horarios por docente.     | Path: `teacherId` UUID.                       | `200 OK` + `BaseScheduleResponse[]`                 |
| GET    | `/api/v1/laboratories/{laboratoryId}/base-schedules`         | Lista horarios por laboratorio. | Path: `laboratoryId` UUID.                    | `200 OK` + `BaseScheduleResponse[]`                 |
| PUT    | `/api/v1/base-schedules/{id}`                                | Actualiza un horario base.      | Path: `id` UUID + `UpdateBaseScheduleRequest` | `200 OK` + `BaseScheduleResponse`                   |
| DELETE | `/api/v1/base-schedules/{id}`                                | Elimina un horario base.        | Path: `id` UUID.                              | `200 OK` + `"Horario base eliminado correctamente"` |

### CreateBaseScheduleRequest / UpdateBaseScheduleRequest

```json
{
  "academicPeriodId": "uuid",
  "teacherId": "uuid",
  "subjectId": "uuid",
  "laboratoryId": "uuid",
  "weekDay": "MONDAY | TUESDAY | WEDNESDAY | THURSDAY | FRIDAY | SATURDAY",
  "startTime": "HH:mm:ss",
  "endTime": "HH:mm:ss",
  "registeredStudentCount": 30
}
```

## 13. Scheduling - Sesiones

### SessionResponse

```json
{
  "id": "uuid",
  "baseScheduleId": "uuid | null",
  "academicPeriodId": "uuid",
  "teacherId": "uuid",
  "subjectId": "uuid",
  "laboratoryId": "uuid",
  "date": "YYYY-MM-DD",
  "startTime": "HH:mm:ss",
  "endTime": "HH:mm:ss",
  "registeredStudentCount": 30,
  "attendedStudentCount": 0,
  "status": "SCHEDULED | IN_PROGRESS | FINISHED | CANCELLED",
  "teacherAttendance": "ARRIVED | LATE | ABSENT | NOT_RECORDED",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                                                            | Descripcion                                                | Entrada                                                                    | Respuesta                                     |
| ------ | ----------------------------------------------------------------------------------- | ---------------------------------------------------------- | -------------------------------------------------------------------------- | --------------------------------------------- |
| POST   | `/api/v1/sessions`                                                                  | Crea una sesion manual.                                    | `CreateManualSessionRequest`                                               | `201 Created` + `SessionResponse`             |
| POST   | `/api/v1/academic-periods/{academicPeriodId}/sessions/generate`                     | Genera sesiones desde todos los horarios base del periodo. | Path: `academicPeriodId` UUID.                                             | `200 OK` + `SessionResponse[]`                |
| POST   | `/api/v1/academic-periods/{academicPeriodId}/sessions/generate-from-base-schedules` | Genera sesiones desde una lista de horarios base.          | Path: `academicPeriodId` UUID + `GenerateSessionsFromBaseSchedulesRequest` | `200 OK` + `SessionResponse[]`                |
| GET    | `/api/v1/sessions`                                                                  | Lista sesiones.                                            | Query opcional: `date=YYYY-MM-DD`, `academicPeriodId`, `status`.          | `200 OK` + `SessionResponse[]`                |
| GET    | `/api/v1/sessions/{id}`                                                             | Obtiene una sesion por id.                                 | Path: `id` UUID.                                                           | `200 OK` + `SessionResponse`                  |
| GET    | `/api/v1/laboratories/{laboratoryId}/sessions`                                      | Lista sesiones por laboratorio.                            | Path: `laboratoryId` UUID.                                                 | `200 OK` + `SessionResponse[]`                |
| PUT    | `/api/v1/sessions/{id}`                                                             | Actualiza una sesion.                                      | Path: `id` UUID + `UpdateSessionRequest`                                   | `200 OK` + `SessionResponse`                  |
| PATCH  | `/api/v1/sessions/{id}/status`                                                      | Cambia el estado de una sesion.                            | Path: `id` UUID + `ChangeSessionStatusRequest`                             | `200 OK` + `SessionResponse`                  |
| PATCH  | `/api/v1/sessions/{id}/cancel`                                                      | Cancela una sesion.                                        | Path: `id` UUID.                                                           | `200 OK` + `SessionResponse`                  |
| PATCH  | `/api/v1/sessions/{id}/teacher-attendance`                                          | Registra asistencia docente.                               | Path: `id` UUID + `RegisterTeacherAttendanceRequest`                       | `200 OK` + `SessionResponse`                  |
| DELETE | `/api/v1/sessions/{id}`                                                             | Elimina una sesion.                                        | Path: `id` UUID.                                                           | `200 OK` + `"Sesion eliminada correctamente"` |

### CreateManualSessionRequest / UpdateSessionRequest

```json
{
  "academicPeriodId": "uuid",
  "teacherId": "uuid",
  "subjectId": "uuid",
  "laboratoryId": "uuid",
  "date": "YYYY-MM-DD",
  "startTime": "HH:mm:ss",
  "endTime": "HH:mm:ss",
  "registeredStudentCount": 30,
  "attendedStudentCount": 0
}
```

### GenerateSessionsFromBaseSchedulesRequest

```json
{
  "baseScheduleIds": ["uuid"]
}
```

### ChangeSessionStatusRequest

```json
{
  "status": "SCHEDULED | IN_PROGRESS | FINISHED | CANCELLED"
}
```

### RegisterTeacherAttendanceRequest

```json
{
  "teacherAttendance": "ARRIVED | LATE | ABSENT | NOT_RECORDED"
}
```

## 14. Inventory - Puestos de Trabajo

### WorkstationResponse

```json
{
  "id": "uuid",
  "laboratoryId": "uuid",
  "code": "string",
  "rowNumber": 1,
  "columnNumber": 1,
  "status": "ACTIVE | INACTIVE | UNDER_MAINTENANCE",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                           | Descripcion                                | Entrada                                            | Respuesta                                                |
| ------ | -------------------------------------------------- | ------------------------------------------ | -------------------------------------------------- | -------------------------------------------------------- |
| POST   | `/api/v1/workstations`                             | Crea un puesto de trabajo.                 | `CreateWorkstationRequest`                         | `201 Created` + `WorkstationResponse`                    |
| GET    | `/api/v1/workstations`                             | Lista puestos de trabajo.                  | No requiere body.                                  | `200 OK` + `WorkstationResponse[]`                       |
| GET    | `/api/v1/workstations/{id}`                        | Obtiene un puesto de trabajo por id.       | Path: `id` UUID.                                   | `200 OK` + `WorkstationResponse`                         |
| GET    | `/api/v1/laboratories/{laboratoryId}/workstations` | Lista puestos por laboratorio.             | Path: `laboratoryId` UUID.                         | `200 OK` + `WorkstationResponse[]`                       |
| PUT    | `/api/v1/workstations/{id}`                        | Actualiza un puesto de trabajo.            | Path: `id` UUID + `UpdateWorkstationRequest`       | `200 OK` + `WorkstationResponse`                         |
| PATCH  | `/api/v1/workstations/{id}/status`                 | Actualiza el estado del puesto de trabajo. | Path: `id` UUID + `UpdateWorkstationStatusRequest` | `200 OK` + `WorkstationResponse`                         |
| DELETE | `/api/v1/workstations/{id}`                        | Elimina un puesto de trabajo.              | Path: `id` UUID.                                   | `200 OK` + `"Puesto de trabajo eliminado correctamente"` |

### CreateWorkstationRequest / UpdateWorkstationRequest

```json
{
  "laboratoryId": "uuid",
  "code": "string",
  "rowNumber": 1,
  "columnNumber": 1
}
```

### UpdateWorkstationStatusRequest

```json
{
  "status": "ACTIVE | INACTIVE | UNDER_MAINTENANCE"
}
```

## 15. Inventory - Equipos

### EquipmentCategoryResponse

```json
{
  "id": "uuid",
  "name": "string",
  "description": "string",
  "type": "COMPUTER | NETWORK_DEVICE | PERIPHERAL | INDUSTRIAL_MACHINERY | MEDICAL_DEVICE | OTHER",
  "supportsSoftware": true,
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                            | Descripcion                        | Entrada                                            | Respuesta                                                  |
| ------ | ----------------------------------- | ---------------------------------- | -------------------------------------------------- | ---------------------------------------------------------- |
| POST   | `/api/v1/equipment-categories`      | Crea una categoria de equipo.      | `CreateEquipmentCategoryRequest`                   | `201 Created` + `EquipmentCategoryResponse`                |
| GET    | `/api/v1/equipment-categories`      | Lista categorias de equipo.        | No requiere body.                                  | `200 OK` + `EquipmentCategoryResponse[]`                   |
| GET    | `/api/v1/equipment-categories/{id}` | Obtiene una categoria por id.      | Path: `id` UUID.                                   | `200 OK` + `EquipmentCategoryResponse`                     |
| PUT    | `/api/v1/equipment-categories/{id}` | Actualiza una categoria de equipo. | Path: `id` UUID + `UpdateEquipmentCategoryRequest` | `200 OK` + `EquipmentCategoryResponse`                     |
| DELETE | `/api/v1/equipment-categories/{id}` | Elimina una categoria de equipo.   | Path: `id` UUID.                                   | `200 OK` + `"Categoria de equipo eliminada correctamente"` |

### CreateEquipmentCategoryRequest / UpdateEquipmentCategoryRequest

```json
{
  "name": "string",
  "description": "string",
  "type": "COMPUTER | NETWORK_DEVICE | PERIPHERAL | INDUSTRIAL_MACHINERY | MEDICAL_DEVICE | OTHER",
  "supportsSoftware": true
}
```

`supportsSoftware` indica si los equipos asociados a la categoria pueden administrar software instalado mediante los endpoints de `InstalledSoftware`. Si es `false`, el backend debe rechazar la creacion o actualizacion de software instalado para equipos de esa categoria.

### EquipmentResponse

```json
{
  "id": "uuid",
  "laboratoryId": "uuid",
  "workstationId": "uuid | null",
  "categoryId": "uuid",
  "code": "string",
  "name": "string",
  "status": "ACTIVE | INACTIVE | DAMAGED | UNDER_MAINTENANCE",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                         | Descripcion                          | Entrada                                          | Respuesta                                     |
| ------ | ------------------------------------------------ | ------------------------------------ | ------------------------------------------------ | --------------------------------------------- |
| POST   | `/api/v1/equipment`                              | Crea un equipo.                      | `CreateEquipmentRequest`                         | `201 Created` + `EquipmentResponse`           |
| GET    | `/api/v1/equipment`                              | Lista equipos.                       | No requiere body.                                | `200 OK` + `EquipmentResponse[]`              |
| GET    | `/api/v1/equipment/{id}`                         | Obtiene un equipo por id.            | Path: `id` UUID.                                 | `200 OK` + `EquipmentResponse`                |
| GET    | `/api/v1/laboratories/{laboratoryId}/equipment`  | Lista equipos por laboratorio.       | Path: `laboratoryId` UUID.                       | `200 OK` + `EquipmentResponse[]`              |
| GET    | `/api/v1/workstations/{workstationId}/equipment` | Lista equipos por puesto de trabajo. | Path: `workstationId` UUID.                      | `200 OK` + `EquipmentResponse[]`              |
| PUT    | `/api/v1/equipment/{id}`                         | Actualiza un equipo.                 | Path: `id` UUID + `UpdateEquipmentRequest`       | `200 OK` + `EquipmentResponse`                |
| PATCH  | `/api/v1/equipment/{id}/status`                  | Actualiza el estado del equipo.      | Path: `id` UUID + `UpdateEquipmentStatusRequest` | `200 OK` + `EquipmentResponse`                |
| DELETE | `/api/v1/equipment/{id}`                         | Elimina un equipo.                   | Path: `id` UUID.                                 | `200 OK` + `"Equipo eliminado correctamente"` |

### CreateEquipmentRequest / UpdateEquipmentRequest

```json
{
  "laboratoryId": "uuid",
  "workstationId": "uuid | null",
  "categoryId": "uuid",
  "code": "string",
  "name": "string"
}
```

### UpdateEquipmentStatusRequest

```json
{
  "status": "ACTIVE | INACTIVE | DAMAGED | UNDER_MAINTENANCE"
}
```

## 16. Inventory - Software Instalado

### InstalledSoftwareResponse

```json
{
  "id": "uuid",
  "equipmentId": "uuid",
  "name": "string",
  "version": "string",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                             | Descripcion                                                       | Entrada                                            | Respuesta                                                 |
| ------ | ---------------------------------------------------- | ----------------------------------------------------------------- | -------------------------------------------------- | --------------------------------------------------------- |
| POST   | `/api/v1/installed-software`                         | Registra software instalado en un equipo de categoria `COMPUTER`. | `CreateInstalledSoftwareRequest`                   | `201 Created` + `InstalledSoftwareResponse`               |
| GET    | `/api/v1/installed-software`                         | Lista el software instalado registrado.                           | No requiere body.                                  | `200 OK` + `InstalledSoftwareResponse[]`                  |
| GET    | `/api/v1/installed-software/{id}`                    | Obtiene un registro de software instalado por id.                 | Path: `id` UUID.                                   | `200 OK` + `InstalledSoftwareResponse`                    |
| GET    | `/api/v1/equipment/{equipmentId}/installed-software` | Lista el software instalado de un equipo especifico.              | Path: `equipmentId` UUID.                          | `200 OK` + `InstalledSoftwareResponse[]`                  |
| PUT    | `/api/v1/installed-software/{id}`                    | Actualiza un registro de software instalado.                      | Path: `id` UUID + `UpdateInstalledSoftwareRequest` | `200 OK` + `InstalledSoftwareResponse`                    |
| DELETE | `/api/v1/installed-software/{id}`                    | Elimina un registro de software instalado.                        | Path: `id` UUID.                                   | `200 OK` + `"Software instalado eliminado correctamente"` |

### CreateInstalledSoftwareRequest / UpdateInstalledSoftwareRequest

```json
{
  "equipmentId": "uuid",
  "name": "string",
  "version": "string"
}
```

## 17. Incident - Tipos de Incidencia

### IncidentTypeResponse

```json
{
  "id": "uuid",
  "name": "string",
  "description": "string",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                      | Descripcion                                              | Entrada                                       | Respuesta                                                 |
| ------ | ----------------------------- | -------------------------------------------------------- | --------------------------------------------- | --------------------------------------------------------- |
| POST   | `/api/v1/incident-types`      | Crea un tipo de incidencia.                              | `CreateIncidentTypeRequest`                   | `201 Created` + `IncidentTypeResponse`                    |
| GET    | `/api/v1/incident-types`      | Lista tipos de incidencia.                               | No requiere body.                             | `200 OK` + `IncidentTypeResponse[]`                       |
| GET    | `/api/v1/incident-types/{id}` | Obtiene un tipo de incidencia por id.                    | Path: `id` UUID.                              | `200 OK` + `IncidentTypeResponse`                         |
| PUT    | `/api/v1/incident-types/{id}` | Actualiza un tipo de incidencia.                         | Path: `id` UUID + `UpdateIncidentTypeRequest` | `200 OK` + `IncidentTypeResponse`                         |
| DELETE | `/api/v1/incident-types/{id}` | Elimina un tipo de incidencia sin incidencias asociadas. | Path: `id` UUID.                              | `200 OK` + `"Tipo de incidencia eliminado correctamente"` |

### CreateIncidentTypeRequest / UpdateIncidentTypeRequest

```json
{
  "name": "string",
  "description": "string"
}
```

## 18. Incident - Incidencias

### IncidentResponse

```json
{
  "id": "uuid",
  "laboratoryId": "uuid",
  "equipmentId": "uuid | null",
  "workstationId": "uuid | null",
  "typeId": "uuid",
  "code": "string",
  "date": "timestamp",
  "description": "string",
  "severity": "MINOR | MAJOR | CRITICAL",
  "priority": "LOW | MEDIUM | HIGH | CRITICAL",
  "status": "OPEN | IN_PROGRESS | RESOLVED | CLOSED",
  "solution": "string | null",
  "institutionalEmail": "string | null",
  "reportKind": "INCIDENT | REQUEST",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                        | Descripcion                                     | Entrada                                         | Respuesta                                                   |
| ------ | ----------------------------------------------- | ----------------------------------------------- | ----------------------------------------------- | ----------------------------------------------------------- |
| POST   | `/api/v1/incidents`                             | Registra una incidencia.                        | `CreateIncidentRequest`                         | `201 Created` + `IncidentResponse`                          |
| GET    | `/api/v1/incidents`                             | Lista incidencias registradas.                  | Query opcional: `status`, `priority`.           | `200 OK` + `IncidentResponse[]`                             |
| GET    | `/api/v1/incidents/{id}`                        | Obtiene una incidencia por id.                  | Path: `id` UUID.                                | `200 OK` + `IncidentResponse`                               |
| GET    | `/api/v1/laboratories/{laboratoryId}/incidents` | Lista incidencias de un laboratorio.            | Path: `laboratoryId` UUID.                      | `200 OK` + `IncidentResponse[]`                             |
| PUT    | `/api/v1/incidents/{id}`                        | Actualiza una incidencia.                       | Path: `id` UUID + `UpdateIncidentRequest`       | `200 OK` + `IncidentResponse`                               |
| PATCH  | `/api/v1/incidents/{id}/status`                 | Cambia el estado de una incidencia.             | Path: `id` UUID + `ChangeIncidentStatusRequest` | `200 OK` + `IncidentResponse`                               |
| POST   | `/api/v1/incidents/{id}/images`                 | Carga una imagen de evidencia de la incidencia. | Path: `id` UUID + multipart `file`.             | `200 OK` + `IncidentImageResponse`                          |
| GET    | `/api/v1/incidents/{id}/images`                 | Lista imagenes de la incidencia.                | Path: `id` UUID.                                | `200 OK` + `IncidentImageResponse[]`                        |
| DELETE | `/api/v1/incidents/{id}/images/{imageId}`       | Elimina una imagen de la incidencia.            | Path: `id` UUID + `imageId` UUID.               | `200 OK` + `"Imagen de incidencia eliminada correctamente"` |

### IncidentImageResponse

```json
{
  "id": "uuid",
  "incidentId": "uuid",
  "fileName": "string",
  "contentType": "image/jpeg | image/png | image/webp",
  "sizeBytes": 0,
  "storagePath": "string",
  "publicUrl": "string",
  "createdAt": "timestamp"
}
```

### CreateIncidentRequest / UpdateIncidentRequest

```json
{
  "laboratoryId": "uuid",
  "equipmentId": "uuid | null",
  "workstationId": "uuid | null",
  "typeId": "uuid",
  "code": "string",
  "description": "string",
  "severity": "MINOR | MAJOR | CRITICAL",
  "priority": "LOW | MEDIUM | HIGH | CRITICAL",
  "institutionalEmail": "string | null",
  "reportKind": "INCIDENT | REQUEST | null"
}
```

`institutionalEmail` y `reportKind` son opcionales en los endpoints autenticados (`POST/PUT /api/v1/incidents`); si se omiten, la incidencia se guarda sin correo y con `reportKind = INCIDENT`. En el endpoint publico (`POST /api/v1/public/incidents`) ambos campos son obligatorios — ver `PublicCreateIncidentRequest` en la seccion 20.

### ChangeIncidentStatusRequest

```json
{
  "status": "OPEN | IN_PROGRESS | RESOLVED | CLOSED",
  "solution": "string | null"
}
```

## 19. Dashboard

El dashboard expone vistas agregadas para la operación diaria y para el análisis de ocupación.

### DashboardSummaryResponse

```json
{
  "generatedAt": "timestamp",
  "laboratoryStatusCounts": {
    "active": 0,
    "underMaintenance": 0,
    "closed": 0
  },
  "sessionsTodayCount": 0,
  "freeLaboratoriesCount": 0,
  "occupiedLaboratoriesCount": 0
}
```

### DashboardOccupancyItemResponse

```json
{
  "laboratoryId": "uuid",
  "laboratoryName": "string",
  "laboratoryCode": "string",
  "currentSessionId": "uuid | null",
  "occupancyPercent": 0,
  "registeredStudentCount": 0,
  "attendedStudentCount": 0
}
```

### DashboardMetricsResponse

```json
{
  "scope": "string",
  "generatedAt": "timestamp",
  "from": "YYYY-MM-DD",
  "to": "YYYY-MM-DD",
  "totalSessions": 0,
  "completedSessions": 0,
  "cancelledSessions": 0,
  "averageOccupancyPercent": 0,
  "averageRegisteredStudentCount": 0,
  "averageAttendedStudentCount": 0
}
```

### DashboardLayoutResponse

```json
{
  "laboratoryId": "uuid",
  "laboratoryName": "string",
  "laboratoryCode": "string",
  "rows": 0,
  "columns": 0,
  "workstations": [
    {
      "id": "uuid",
      "code": "string",
      "row": 1,
      "column": 1,
      "status": "ACTIVE | INACTIVE | UNDER_MAINTENANCE",
      "equipmentCount": 0
    }
  ]
}
```

### DashboardSessionTodayResponse

```json
{
  "id": "uuid",
  "baseScheduleId": "uuid | null",
  "academicPeriodId": "uuid",
  "teacherId": "uuid",
  "subjectId": "uuid",
  "laboratoryId": "uuid",
  "date": "YYYY-MM-DD",
  "startTime": "HH:mm:ss",
  "endTime": "HH:mm:ss",
  "registeredStudentCount": 30,
  "attendedStudentCount": 0,
  "status": "SCHEDULED | IN_PROGRESS | FINISHED | CANCELLED",
  "teacherAttendance": "ARRIVED | LATE | ABSENT | NOT_RECORDED",
  "createdAt": "timestamp",
  "updatedAt": "timestamp"
}
```

| Metodo | Endpoint                                                          | Descripcion                                          | Entrada                                                        | Respuesta                                     |
| ------ | ----------------------------------------------------------------- | ---------------------------------------------------- | -------------------------------------------------------------- | --------------------------------------------- |
| GET    | `/api/v1/dashboard/summary`                                       | Obtiene el resumen general del dashboard.            | No requiere body.                                              | `200 OK` + `DashboardSummaryResponse`         |
| GET    | `/api/v1/dashboard/laboratories/occupancy`                        | Obtiene la ocupacion actual de los laboratorios.     | No requiere body.                                              | `200 OK` + `DashboardOccupancyItemResponse[]` |
| GET    | `/api/v1/dashboard/sessions/today`                                | Obtiene las sesiones programadas para el dia actual. | No requiere body.                                              | `200 OK` + `DashboardSessionTodayResponse[]`  |
| GET    | `/api/v1/dashboard/metrics/occupancy`                             | Obtiene metricas generales de ocupacion.             | Query opcional: `from`, `to`.                                  | `200 OK` + `DashboardMetricsResponse`         |
| GET    | `/api/v1/dashboard/laboratories/{laboratoryId}/metrics`           | Obtiene metricas de ocupacion por laboratorio.       | Path: `laboratoryId` UUID + query opcional: `from`, `to`.      | `200 OK` + `DashboardMetricsResponse`         |
| GET    | `/api/v1/dashboard/academic-programs/{academicProgramId}/metrics` | Obtiene metricas de ocupacion por carrera.           | Path: `academicProgramId` UUID + query opcional: `from`, `to`. | `200 OK` + `DashboardMetricsResponse`         |
| GET    | `/api/v1/dashboard/laboratories/{laboratoryId}/layout`            | Obtiene la distribucion 2D del laboratorio.          | Path: `laboratoryId` UUID.                                     | `200 OK` + `DashboardLayoutResponse`          |

## 20. Dashboard - Pantalla Publica

Los endpoints bajo `/api/v1/public` no requieren autenticacion (`permitAll`), a diferencia del resto de la API. Estan pensados para una pantalla publica instalada a la entrada de los laboratorios, y son de solo lectura. Reutilizan los use cases de `academic` y `laboratory` para los catalogos, y agregan un modelo de lectura propio dentro del contexto `dashboard` para resolver nombres de docente/materia y fotos.

### PublicLaboratoryStatusResponse

```json
{
  "id": "uuid",
  "facultyId": "uuid",
  "facultyName": "string",
  "categoryId": "uuid",
  "categoryName": "string",
  "code": "string",
  "name": "string",
  "capacity": 30,
  "status": "ACTIVE | UNDER_MAINTENANCE | CLOSED",
  "buildingName": "string | null",
  "floor": 2,
  "locationDescription": "string | null",
  "coverImageUrl": "string | null",
  "currentSession": {
    "subjectId": "uuid",
    "subject": "string",
    "teacherId": "uuid",
    "teacher": "string",
    "teacherImageUrl": "string | null",
    "startTime": "HH:mm:ss",
    "endTime": "HH:mm:ss",
    "totalStudents": 30,
    "attendedStudentCount": 24,
    "sessionStatus": "SCHEDULED | IN_PROGRESS | FINISHED | CANCELLED",
    "teacherAttendance": "ARRIVED | LATE | ABSENT | NOT_RECORDED"
  } | null,
  "nextSession": {
    "subjectId": "uuid",
    "subject": "string",
    "teacherId": "uuid",
    "teacher": "string",
    "teacherImageUrl": "string | null",
    "startTime": "HH:mm:ss",
    "endTime": "HH:mm:ss"
  } | null,
  "inventorySummary": {
    "totalWorkstations": 30,
    "availableWorkstations": 25,
    "underMaintenance": 3,
    "outOfService": 2
  } | null,
  "incidentSummary": {
    "openIncidents": 5,
    "criticalIncidents": 1,
    "inProgressIncidents": 2
  }
}
```

`currentSession` es `null` si el laboratorio esta `UNDER_MAINTENANCE` o `CLOSED`, o si no hay ninguna sesion en curso. `inventorySummary` es `null` si el laboratorio no tiene puestos de trabajo registrados (por ejemplo, un aula teorica). `incidentSummary` siempre se devuelve, con ceros si no hay incidencias. `attendedStudentCount` y `teacherAttendance` reflejan la asistencia real registrada para la sesion en curso (los mismos valores que gestiona el panel autenticado de sesiones). `facultyName` y `categoryName` viajan resueltos junto a sus respectivos id, para que el cliente no necesite cruzarlos por separado contra `/public/faculties` o `/public/laboratory-categories`. `coverImageUrl` es la `publicUrl` de la imagen marcada como portada del laboratorio (o la mas antigua si ninguna esta marcada), o `null` si el laboratorio no tiene imagenes; se calcula en bloque para toda la pagina de resultados, sin requerir una llamada adicional a `/laboratories/{labId}/images` para mostrar la foto de portada.

El parametro opcional `date` permite consultar el estado de los laboratorios en una fecha distinta a hoy; si se omite, se usa la fecha actual. `currentSession` y `nextSession` representan un indicador **en vivo** (que sesion esta pasando ahora mismo) y por lo tanto solo se calculan cuando `date` es hoy — para cualquier otra fecha (pasada o futura) ambos quedan en `null`, sin inventar un sustituto. Para consultar que sesiones hay programadas en una fecha especifica (incluyendo quien ocupa un horario puntual), usar `/api/v1/public/sessions?date=` en su lugar, que si esta disenado para cualquier fecha.

### PublicSessionTodayResponse

```json
{
  "id": "uuid",
  "subjectId": "uuid",
  "laboratoryId": "uuid",
  "teacherId": "uuid",
  "subject": "string",
  "teacher": "string",
  "teacherImageUrl": "string | null",
  "laboratory": "string",
  "labCode": "string",
  "laboratoryCapacity": 30,
  "startTime": "HH:mm:ss",
  "endTime": "HH:mm:ss",
  "totalStudents": 30,
  "status": "SCHEDULED | IN_PROGRESS | FINISHED | CANCELLED"
}
```

### PublicLaboratoryInventoryResponse

```json
{
  "laboratoryId": "uuid",
  "totalWorkstations": 30,
  "availableWorkstations": 25,
  "underMaintenanceWorkstations": 3,
  "outOfServiceWorkstations": 2,
  "totalEquipment": 40,
  "operationalEquipment": 35,
  "underMaintenanceEquipment": 3,
  "workstations": [
    {
      "id": "uuid",
      "laboratoryId": "uuid",
      "code": "string",
      "rowNumber": 1,
      "columnNumber": 1,
      "status": "ACTIVE | INACTIVE | UNDER_MAINTENANCE",
      "equipment": {
        "id": "uuid",
        "laboratoryId": "uuid",
        "workstationId": "uuid | null",
        "categoryId": "uuid",
        "categoryName": "string | null",
        "code": "string",
        "name": "string",
        "status": "ACTIVE | INACTIVE | DAMAGED | UNDER_MAINTENANCE"
      } | null
    }
  ],
  "devices": [
    {
      "id": "uuid",
      "laboratoryId": "uuid",
      "workstationId": "uuid | null",
      "categoryId": "uuid",
      "categoryName": "string | null",
      "code": "string",
      "name": "string",
      "status": "ACTIVE | INACTIVE | DAMAGED | UNDER_MAINTENANCE"
    }
  ]
}
```

`workstations` incluye todos los puestos del laboratorio con su equipo asociado (o `null` si no tiene). `devices` son los equipos del laboratorio sin puesto de trabajo asignado — por eso su `workstationId` siempre es `null`; el equipo asociado a un puesto especifico viaja embebido en `workstations[].equipment`, no en `devices`. `categoryName` viaja resuelto junto a `categoryId` para no requerir una consulta adicional contra `/laboratory-categories`.

### PublicCreateIncidentRequest

```json
{
  "laboratoryId": "uuid",
  "equipmentId": "uuid | null",
  "workstationId": "uuid | null",
  "typeId": "uuid",
  "description": "string",
  "severity": "MINOR | MAJOR | CRITICAL",
  "priority": "LOW | MEDIUM | HIGH | CRITICAL",
  "institutionalEmail": "string",
  "reportKind": "INCIDENT | REQUEST"
}
```

Todos los campos son obligatorios salvo `equipmentId` y `workstationId`; si se envian, deben pertenecer a `laboratoryId` (la misma validacion que usan los endpoints autenticados de incidentes). `institutionalEmail` debe tener formato de correo valido. El `code` se genera en el servidor (`PUB-<timestamp>`), no se recibe del cliente.

| Metodo | Endpoint                                                 | Descripcion                                                                                 | Entrada                 | Respuesta                                      |
| ------ | -------------------------------------------------------- | ------------------------------------------------------------------------------------------- | ----------------------- | ---------------------------------------------- |
| GET    | `/api/v1/public/laboratories/status`                     | Estado paginado de los laboratorios: sesion actual/proxima e inventario/incidencias resumidos. | Query opcional: `date`, `page`, `size`, `facultyId`, `search`. | `200 OK` + `PagedResponse<PublicLaboratoryStatusResponse>` |
| GET    | `/api/v1/public/sessions`                                | Sesiones con nombres de materia/docente resueltos, filtrables por fecha y horario.           | Query opcional: `date`, `startTime`, `endTime`, `laboratoryId`, `facultyId`, `academicProgramId`, `search`. | `200 OK` + `PublicSessionTodayResponse[]`      |
| GET    | `/api/v1/public/laboratories/{labId}/inventory`          | Inventario completo (puestos y equipos) de un laboratorio.                                  | Path: `labId` UUID.     | `200 OK` + `PublicLaboratoryInventoryResponse` |
| GET    | `/api/v1/public/laboratories/{labId}/incidents`          | Incidencias activas (`OPEN`, `IN_PROGRESS`) del laboratorio.                                | Path: `labId` UUID.     | `200 OK` + `IncidentResponse[]`                |
| GET    | `/api/v1/public/laboratories/{labId}/images`              | Imagenes del laboratorio (delega en el mismo use case que `/laboratories/{id}/images`, sin requerir autenticacion). | Path: `labId` UUID.     | `200 OK` + `LaboratoryImageResponse[]`         |
| GET    | `/api/v1/public/incident-types`                          | Lista tipos de incidencia (delega en el mismo use case que `/incident-types`).              | No requiere body.       | `200 OK` + `IncidentTypeResponse[]`            |
| POST   | `/api/v1/public/incidents`                               | Registra una incidencia o solicitud publica, sin autenticacion.                             | `PublicCreateIncidentRequest` | `201 Created` + `IncidentResponse`        |
| POST   | `/api/v1/public/incidents/{incidentId}/images`           | Carga una imagen de evidencia para un reporte publico (delega en `UploadIncidentImageUseCase`, mismo limite de 3 imagenes que el endpoint autenticado). | Path: `incidentId` UUID + multipart `file`. | `201 Created` + `IncidentImageResponse` |
| GET    | `/api/v1/public/faculties`                               | Lista facultades (delega en el mismo use case que `/faculties`).                            | No requiere body.       | `200 OK` + `FacultyResponse[]`                 |
| GET    | `/api/v1/public/subjects`                                | Lista materias (delega en el mismo use case que `/subjects`).                               | No requiere body.       | `200 OK` + `SubjectResponse[]`                 |
| GET    | `/api/v1/public/faculties/{facultyId}/academic-programs` | Lista carreras por facultad.                                                                | Path: `facultyId` UUID. | `200 OK` + `AcademicProgramResponse[]`         |
| GET    | `/api/v1/public/laboratory-categories`                   | Lista categorias de laboratorio.                                                            | No requiere body.       | `200 OK` + `LaboratoryCategoryResponse[]`      |

Todos los `GET` bajo `/api/v1/public/**` son publicos (`permitAll`). `POST /api/v1/public/incidents` y `POST /api/v1/public/incidents/{incidentId}/images` son las unicas escrituras publicas habilitadas en `SecurityConfig`; el resto de metodos de escritura siguen requiriendo autenticacion.

### PagedResponse&lt;T&gt;

Sobre de paginacion generico, reutilizable por cualquier endpoint paginado del backend:

```json
{
  "content": [],
  "page": 0,
  "size": 12,
  "totalElements": 0,
  "totalPages": 0
}
```

`/api/v1/public/laboratories/status` lo usa con `T = PublicLaboratoryStatusResponse`. `page` es 0-indexado; `size` por defecto es `12` si no se especifica (o si se envia un valor invalido); `facultyId` filtra por la facultad del laboratorio; `search` compara contra nombre/codigo del laboratorio, sin distinguir mayusculas/minusculas.

Todos los filtros de `/api/v1/public/sessions` son opcionales y combinables entre si; sin ninguno, devuelve todas las sesiones registradas. `startTime`/`endTime` filtran por solapamiento de horario (una sesion que empieza antes de `endTime` y termina despues de `startTime` coincide, aunque no arranque exactamente en ese instante) — es la misma logica que el backend ya usa para detectar conflictos de horario en `scheduling`. `facultyId` filtra por la facultad del laboratorio de la sesion; `academicProgramId` filtra por la carrera de la materia de la sesion; `search` compara contra el nombre/codigo del laboratorio o el nombre de la materia, sin distinguir mayusculas/minusculas. Esta es la fuente de verdad para consultar ocupacion en cualquier fecha (pasada, hoy o futura) — a diferencia de `BaseSchedule`, que es solo la plantilla semanal recurrente y no refleja cancelaciones ni sesiones manuales.
