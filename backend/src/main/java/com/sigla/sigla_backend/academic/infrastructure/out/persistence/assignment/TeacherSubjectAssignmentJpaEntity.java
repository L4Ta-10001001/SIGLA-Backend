package com.sigla.sigla_backend.academic.infrastructure.out.persistence.assignment;

import java.time.Instant;
import java.util.UUID;

import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentStatus;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "teacher_subject_assignments")
public class TeacherSubjectAssignmentJpaEntity {

    @Id
    private UUID id;

    @Column(name = "teacher_id", nullable = false)
    private UUID teacherId;

    @Column(name = "subject_id", nullable = false)
    private UUID subjectId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false, length = 20)
    private TeacherSubjectAssignmentStatus status;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected TeacherSubjectAssignmentJpaEntity() {
    }

    public TeacherSubjectAssignmentJpaEntity(
            UUID id,
            UUID teacherId,
            UUID subjectId,
            TeacherSubjectAssignmentStatus status,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.teacherId = teacherId;
        this.subjectId = subjectId;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public UUID getTeacherId() {
        return teacherId;
    }

    public UUID getSubjectId() {
        return subjectId;
    }

    public TeacherSubjectAssignmentStatus getStatus() {
        return status;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
