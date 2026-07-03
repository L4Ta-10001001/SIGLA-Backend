package com.sigla.sigla_backend.scheduling.domain.model;

import java.util.Objects;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.BaseScheduleId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.LaboratoryId;
import com.sigla.sigla_backend.scheduling.domain.valueobject.StudentCount;
import com.sigla.sigla_backend.scheduling.domain.valueobject.TimeRange;
import com.sigla.sigla_backend.scheduling.domain.valueobject.WeekDay;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class BaseSchedule {

    private final BaseScheduleId id;
    private AcademicPeriodId academicPeriodId;
    private TeacherId teacherId;
    private SubjectId subjectId;
    private LaboratoryId laboratoryId;
    private WeekDay weekDay;
    private TimeRange timeRange;
    private StudentCount registeredStudentCount;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private BaseSchedule(
            BaseScheduleId id,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            WeekDay weekDay,
            TimeRange timeRange,
            StudentCount registeredStudentCount,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador del horario base es obligatorio");
        this.academicPeriodId = Objects.requireNonNull(academicPeriodId, "El periodo academico del horario base es obligatorio");
        this.teacherId = Objects.requireNonNull(teacherId, "El docente del horario base es obligatorio");
        this.subjectId = Objects.requireNonNull(subjectId, "La materia del horario base es obligatoria");
        this.laboratoryId = Objects.requireNonNull(laboratoryId, "El laboratorio del horario base es obligatorio");
        this.weekDay = Objects.requireNonNull(weekDay, "El dia de la semana del horario base es obligatorio");
        this.timeRange = Objects.requireNonNull(timeRange, "El rango horario del horario base es obligatorio");
        this.registeredStudentCount = Objects.requireNonNull(registeredStudentCount, "La cantidad de estudiantes registrados del horario base es obligatoria");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del horario base es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del horario base es obligatoria");
    }

    public static BaseSchedule create(
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            WeekDay weekDay,
            TimeRange timeRange,
            StudentCount registeredStudentCount) {
        var now = DomainTimestamp.now();
        return new BaseSchedule(
            BaseScheduleId.newId(),
            academicPeriodId,
            teacherId,
            subjectId,
            laboratoryId,
            weekDay,
            timeRange,
            registeredStudentCount,
            now,
            now
        );
    }

    public static BaseSchedule restore(
            BaseScheduleId id,
            AcademicPeriodId academicPeriodId,
            TeacherId teacherId,
            SubjectId subjectId,
            LaboratoryId laboratoryId,
            WeekDay weekDay,
            TimeRange timeRange,
            StudentCount registeredStudentCount,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        return new BaseSchedule(id, academicPeriodId, teacherId, subjectId, laboratoryId, weekDay, timeRange, registeredStudentCount, createdAt, updatedAt);
    }

    public void update(
            AcademicPeriodId newAcademicPeriodId,
            TeacherId newTeacherId,
            SubjectId newSubjectId,
            LaboratoryId newLaboratoryId,
            WeekDay newWeekDay,
            TimeRange newTimeRange,
            StudentCount newRegisteredStudentCount) {
        this.academicPeriodId = Objects.requireNonNull(newAcademicPeriodId, "El periodo academico del horario base es obligatorio");
        this.teacherId = Objects.requireNonNull(newTeacherId, "El docente del horario base es obligatorio");
        this.subjectId = Objects.requireNonNull(newSubjectId, "La materia del horario base es obligatoria");
        this.laboratoryId = Objects.requireNonNull(newLaboratoryId, "El laboratorio del horario base es obligatorio");
        this.weekDay = Objects.requireNonNull(newWeekDay, "El dia de la semana del horario base es obligatorio");
        this.timeRange = Objects.requireNonNull(newTimeRange, "El rango horario del horario base es obligatorio");
        this.registeredStudentCount = Objects.requireNonNull(newRegisteredStudentCount, "La cantidad de estudiantes registrados del horario base es obligatoria");
        this.updatedAt = DomainTimestamp.now();
    }

    public BaseScheduleId id() {
        return id;
    }

    public AcademicPeriodId academicPeriodId() {
        return academicPeriodId;
    }

    public TeacherId teacherId() {
        return teacherId;
    }

    public SubjectId subjectId() {
        return subjectId;
    }

    public LaboratoryId laboratoryId() {
        return laboratoryId;
    }

    public WeekDay weekDay() {
        return weekDay;
    }

    public TimeRange timeRange() {
        return timeRange;
    }

    public StudentCount registeredStudentCount() {
        return registeredStudentCount;
    }

    public DomainTimestamp createdAt() {
        return createdAt;
    }

    public DomainTimestamp updatedAt() {
        return updatedAt;
    }
}
