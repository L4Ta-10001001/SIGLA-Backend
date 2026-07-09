package com.sigla.sigla_backend.scheduling.domain.model;

import java.util.Objects;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.exception.InvalidSessionStatusTransitionException;
import com.sigla.sigla_backend.scheduling.domain.exception.TeacherAttendanceNotAllowedForSessionStatusException;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionDate;
import com.sigla.sigla_backend.scheduling.domain.valueobject.SessionId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.StudentCount;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class Session {

    private final SessionId id;
    private BaseScheduleId baseScheduleId;
    private AcademicPeriodId academicPeriodId;
    private TeacherId teacherId;
    private SubjectId subjectId;
    private LaboratoryId laboratoryId;
    private SessionDate sessionDate;
    private TimeRange timeRange;
    private StudentCount registeredStudentCount;
    private StudentCount attendedStudentCount;
    private SessionStatus status;
    private TeacherAttendance teacherAttendance;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private Session(
            SessionId id,
            BaseScheduleId baseScheduleId,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange,
            StudentCount registeredStudentCount,
            StudentCount attendedStudentCount,
            SessionStatus status,
            TeacherAttendance teacherAttendance,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador de la sesion es obligatorio");
        this.baseScheduleId = baseScheduleId;
        this.academicPeriodId = Objects.requireNonNull(academicPeriodId, "El periodo academico de la sesion es obligatorio");
        this.teacherId = Objects.requireNonNull(teacherId, "El docente de la sesion es obligatorio");
        this.subjectId = Objects.requireNonNull(subjectId, "La materia de la sesion es obligatoria");
        this.laboratoryId = Objects.requireNonNull(laboratoryId, "El laboratorio de la sesion es obligatorio");
        this.sessionDate = Objects.requireNonNull(sessionDate, "La fecha de la sesion es obligatoria");
        this.timeRange = Objects.requireNonNull(timeRange, "El rango horario de la sesion es obligatorio");
        this.registeredStudentCount = Objects.requireNonNull(registeredStudentCount, "La cantidad de estudiantes registrados de la sesion es obligatoria");
        this.attendedStudentCount = Objects.requireNonNull(attendedStudentCount, "La cantidad de estudiantes asistentes de la sesion es obligatoria");
        this.status = Objects.requireNonNull(status, "El estado de la sesion es obligatorio");
        this.teacherAttendance = Objects.requireNonNull(teacherAttendance, "La asistencia docente de la sesion es obligatoria");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion de la sesion es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion de la sesion es obligatoria");
    }

    public static Session createManual(
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange,
            StudentCount registeredStudentCount,
            StudentCount attendedStudentCount) {
        var now = DomainTimestamp.now();
        return new Session(
                SessionId.newId(),
                null,
                academicPeriodId,
                teacherId,
                subjectId,
                laboratoryId,
                sessionDate,
                timeRange,
                registeredStudentCount,
                attendedStudentCount,
                SessionStatus.SCHEDULED,
                TeacherAttendance.NOT_RECORDED,
                now,
                now
        );
    }

    public static Session createFromBaseSchedule(BaseSchedule baseSchedule, SessionDate sessionDate) {
        var now = DomainTimestamp.now();
        return new Session(
                SessionId.newId(),
                baseSchedule.id(),
                baseSchedule.academicPeriodId(),
                baseSchedule.teacherId(),
                baseSchedule.subjectId(),
                baseSchedule.laboratoryId(),
                sessionDate,
                baseSchedule.timeRange(),
                baseSchedule.registeredStudentCount(),
                StudentCount.from(0),
                SessionStatus.SCHEDULED,
                TeacherAttendance.NOT_RECORDED,
                now,
                now
        );
    }

    public static Session restore(
            SessionId id,
            BaseScheduleId baseScheduleId,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            SessionDate sessionDate,
            TimeRange timeRange,
            StudentCount registeredStudentCount,
            StudentCount attendedStudentCount,
            SessionStatus status,
            TeacherAttendance teacherAttendance,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        return new Session(
                id,
                baseScheduleId,
                academicPeriodId,
                teacherId,
                subjectId,
                laboratoryId,
                sessionDate,
                timeRange,
                registeredStudentCount,
                attendedStudentCount,
                status,
                teacherAttendance,
                createdAt,
                updatedAt
        );
    }

    public void updateManualData(
            AcademicPeriodId newAcademicPeriodId,
            TeacherId newTeacherId,
            SubjectId newSubjectId,
            LaboratoryId newLaboratoryId,
            SessionDate newSessionDate,
            TimeRange newTimeRange,
            StudentCount newRegisteredStudentCount,
            StudentCount newAttendedStudentCount) {
        this.academicPeriodId = Objects.requireNonNull(newAcademicPeriodId, "El periodo academico de la sesion es obligatorio");
        this.teacherId = Objects.requireNonNull(newTeacherId, "El docente de la sesion es obligatorio");
        this.subjectId = Objects.requireNonNull(newSubjectId, "La materia de la sesion es obligatoria");
        this.laboratoryId = Objects.requireNonNull(newLaboratoryId, "El laboratorio de la sesion es obligatorio");
        this.sessionDate = Objects.requireNonNull(newSessionDate, "La fecha de la sesion es obligatoria");
        this.timeRange = Objects.requireNonNull(newTimeRange, "El rango horario de la sesion es obligatorio");
        this.registeredStudentCount = Objects.requireNonNull(newRegisteredStudentCount, "La cantidad de estudiantes registrados de la sesion es obligatoria");
        this.attendedStudentCount = Objects.requireNonNull(newAttendedStudentCount, "La cantidad de estudiantes asistentes de la sesion es obligatoria");
        this.updatedAt = DomainTimestamp.now();
    }

    public void changeStatus(SessionStatus newStatus) {
        Objects.requireNonNull(newStatus, "El nuevo estado de la sesion es obligatorio");

        if (status == SessionStatus.SCHEDULED && (newStatus == SessionStatus.IN_PROGRESS || newStatus == SessionStatus.CANCELLED)) {
            this.status = newStatus;
            this.updatedAt = DomainTimestamp.now();
            return;
        }

        if (status == SessionStatus.IN_PROGRESS && newStatus == SessionStatus.FINISHED) {
            this.status = newStatus;
            this.updatedAt = DomainTimestamp.now();
            return;
        }

        if (status == newStatus) {
            return;
        }

        throw new InvalidSessionStatusTransitionException(status, newStatus);
    }

    public void cancel() {
        changeStatus(SessionStatus.CANCELLED);
    }

    public void registerTeacherAttendance(TeacherAttendance newTeacherAttendance) {
        if (status != SessionStatus.SCHEDULED && status != SessionStatus.IN_PROGRESS) {
            throw new TeacherAttendanceNotAllowedForSessionStatusException(status);
        }

        this.teacherAttendance = Objects.requireNonNull(newTeacherAttendance, "La asistencia docente de la sesion es obligatoria");
        this.updatedAt = DomainTimestamp.now();
    }

    public SessionId id() { return id; }
    public BaseScheduleId baseScheduleId() { return baseScheduleId; }
    public AcademicPeriodId academicPeriodId() { return academicPeriodId; }
    public TeacherId teacherId() { return teacherId; }
    public SubjectId subjectId() { return subjectId; }
    public LaboratoryId laboratoryId() { return laboratoryId; }
    public SessionDate sessionDate() { return sessionDate; }
    public TimeRange timeRange() { return timeRange; }
    public StudentCount registeredStudentCount() { return registeredStudentCount; }
    public StudentCount attendedStudentCount() { return attendedStudentCount; }
    public SessionStatus status() { return status; }
    public TeacherAttendance teacherAttendance() { return teacherAttendance; }
    public DomainTimestamp createdAt() { return createdAt; }
    public DomainTimestamp updatedAt() { return updatedAt; }
}
