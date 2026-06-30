package com.sigla.sigla_backend.academic.infrastructure.out.persistence.subject;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "subjects")
public class SubjectJpaEntity {

    @Id
    private UUID id;

    @Column(name = "academic_program_id", nullable = false)
    private UUID academicProgramId;

    @Column(nullable = false, length = 150)
    private String name;

    @Column(nullable = false)
    private Integer semester;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected SubjectJpaEntity() {
    }

    public SubjectJpaEntity(
            UUID id,
            UUID academicProgramId,
            String name,
            Integer semester,
            Instant createdAt,
            Instant updatedAt) {
        this.id = id;
        this.academicProgramId = academicProgramId;
        this.name = name;
        this.semester = semester;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() {
        return id;
    }

    public UUID getAcademicProgramId() {
        return academicProgramId;
    }

    public String getName() {
        return name;
    }

    public Integer getSemester() {
        return semester;
    }

    public Instant getCreatedAt() {
        return createdAt;
    }

    public Instant getUpdatedAt() {
        return updatedAt;
    }
}
