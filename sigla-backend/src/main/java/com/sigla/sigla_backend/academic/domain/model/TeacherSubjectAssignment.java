package com.sigla.sigla_backend.academic.domain.model;

import java.util.Objects;

import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentStatus;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class TeacherSubjectAssignment {

    private final TeacherSubjectAssignmentId id;
    private TeacherId teacherId;
    private SubjectId subjectId;
    private TeacherSubjectAssignmentStatus status;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private TeacherSubjectAssignment(
            TeacherSubjectAssignmentId id,
            TeacherId teacherId,
            SubjectId subjectId,
            TeacherSubjectAssignmentStatus status,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador de la asignacion docente-materia es obligatorio");
        this.teacherId = Objects.requireNonNull(teacherId, "El docente de la asignacion es obligatorio");
        this.subjectId = Objects.requireNonNull(subjectId, "La materia de la asignacion es obligatoria");
        this.status = Objects.requireNonNull(status, "El estado de la asignacion docente-materia es obligatorio");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion de la asignacion es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion de la asignacion es obligatoria");
    }

    public static TeacherSubjectAssignment create(
            TeacherId teacherId,
            SubjectId subjectId,
            TeacherSubjectAssignmentStatus status) {
        var now = DomainTimestamp.now();
        return new TeacherSubjectAssignment(
            TeacherSubjectAssignmentId.newId(),
            teacherId,
            subjectId,
            status,
            now,
            now
        );
    }

    public static TeacherSubjectAssignment restore(
            TeacherSubjectAssignmentId id,
            TeacherId teacherId,
            SubjectId subjectId,
            TeacherSubjectAssignmentStatus status,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        return new TeacherSubjectAssignment(id, teacherId, subjectId, status, createdAt, updatedAt);
    }

    public void update(TeacherId newTeacherId, SubjectId newSubjectId, TeacherSubjectAssignmentStatus newStatus) {
        this.teacherId = Objects.requireNonNull(newTeacherId, "El docente de la asignacion es obligatorio");
        this.subjectId = Objects.requireNonNull(newSubjectId, "La materia de la asignacion es obligatoria");
        this.status = Objects.requireNonNull(newStatus, "El estado de la asignacion docente-materia es obligatorio");
        this.updatedAt = DomainTimestamp.now();
    }

    public void activate() {
        this.status = TeacherSubjectAssignmentStatus.ACTIVE;
        this.updatedAt = DomainTimestamp.now();
    }

    public void deactivate() {
        this.status = TeacherSubjectAssignmentStatus.INACTIVE;
        this.updatedAt = DomainTimestamp.now();
    }

    public TeacherSubjectAssignmentId id() {
        return id;
    }

    public TeacherId teacherId() {
        return teacherId;
    }

    public SubjectId subjectId() {
        return subjectId;
    }

    public TeacherSubjectAssignmentStatus status() {
        return status;
    }

    public DomainTimestamp createdAt() {
        return createdAt;
    }

    public DomainTimestamp updatedAt() {
        return updatedAt;
    }
}
