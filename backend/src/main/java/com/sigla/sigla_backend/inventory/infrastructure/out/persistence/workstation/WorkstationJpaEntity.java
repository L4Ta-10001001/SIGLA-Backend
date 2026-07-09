package com.sigla.sigla_backend.inventory.infrastructure.out.persistence.workstation;

import com.sigla.sigla_backend.inventory.domain.model.WorkstationStatus;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.time.Instant;
import java.util.UUID;

@Entity
@Table(name = "workstations")
public class WorkstationJpaEntity {

    @Id
    @Column(nullable = false, updatable = false)
    private UUID id;

    @Column(name = "laboratory_id", nullable = false)
    private UUID laboratoryId;

    @Column(nullable = false, unique = true, length = 30)
    private String code;

    @Column(name = "row_number", nullable = false)
    private int rowNumber;

    @Column(name = "column_number", nullable = false)
    private int columnNumber;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private WorkstationStatus status;

    @Column(name = "created_at", nullable = false, updatable = false)
    private Instant createdAt;

    @Column(name = "updated_at", nullable = false)
    private Instant updatedAt;

    protected WorkstationJpaEntity() {}

    public WorkstationJpaEntity(UUID id, UUID laboratoryId, String code, int rowNumber, int columnNumber,
                                WorkstationStatus status, Instant createdAt, Instant updatedAt) {
        this.id = id;
        this.laboratoryId = laboratoryId;
        this.code = code;
        this.rowNumber = rowNumber;
        this.columnNumber = columnNumber;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public UUID getId() { return id; }
    public UUID getLaboratoryId() { return laboratoryId; }
    public String getCode() { return code; }
    public int getRowNumber() { return rowNumber; }
    public int getColumnNumber() { return columnNumber; }
    public WorkstationStatus getStatus() { return status; }
    public Instant getCreatedAt() { return createdAt; }
    public Instant getUpdatedAt() { return updatedAt; }
}
