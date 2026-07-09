package com.sigla.sigla_backend.academic.domain.model;

import java.time.LocalDate;
import java.util.Objects;

import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodName;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodStatus;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public class AcademicPeriod {

    private final AcademicPeriodId id;
    private AcademicPeriodName name;
    private LocalDate startDate;
    private LocalDate endDate;
    private AcademicPeriodStatus status;
    private final DomainTimestamp createdAt;
    private DomainTimestamp updatedAt;

    private AcademicPeriod(
            AcademicPeriodId id,
            AcademicPeriodName name,
            LocalDate startDate,
            LocalDate endDate,
            AcademicPeriodStatus status,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        this.id = Objects.requireNonNull(id, "El identificador del periodo academico es obligatorio");
        this.name = Objects.requireNonNull(name, "El nombre del periodo academico es obligatorio");
        this.startDate = Objects.requireNonNull(startDate, "La fecha de inicio del periodo academico es obligatoria");
        this.endDate = Objects.requireNonNull(endDate, "La fecha de fin del periodo academico es obligatoria");
        this.status = Objects.requireNonNull(status, "El estado del periodo academico es obligatorio");
        this.createdAt = Objects.requireNonNull(createdAt, "La fecha de creacion del periodo academico es obligatoria");
        this.updatedAt = Objects.requireNonNull(updatedAt, "La fecha de actualizacion del periodo academico es obligatoria");
        validateDateRange(this.startDate, this.endDate);
    }

    public static AcademicPeriod create(String name, LocalDate startDate, LocalDate endDate, AcademicPeriodStatus status) {
        var now = DomainTimestamp.now();
        return new AcademicPeriod(AcademicPeriodId.newId(), AcademicPeriodName.of(name), startDate, endDate, status, now, now);
    }

    public static AcademicPeriod restore(
            AcademicPeriodId id,
            String name,
            LocalDate startDate,
            LocalDate endDate,
            AcademicPeriodStatus status,
            DomainTimestamp createdAt,
            DomainTimestamp updatedAt) {
        return new AcademicPeriod(id, AcademicPeriodName.of(name), startDate, endDate, status, createdAt, updatedAt);
    }

    public void update(String newName, LocalDate newStartDate, LocalDate newEndDate, AcademicPeriodStatus newStatus) {
        validateDateRange(newStartDate, newEndDate);
        this.name = AcademicPeriodName.of(newName);
        this.startDate = Objects.requireNonNull(newStartDate, "La fecha de inicio del periodo academico es obligatoria");
        this.endDate = Objects.requireNonNull(newEndDate, "La fecha de fin del periodo academico es obligatoria");
        this.status = Objects.requireNonNull(newStatus, "El estado del periodo academico es obligatorio");
        this.updatedAt = DomainTimestamp.now();
    }

    public void activate() {
        this.status = AcademicPeriodStatus.ACTIVE;
        this.updatedAt = DomainTimestamp.now();
    }

    public void close() {
        this.status = AcademicPeriodStatus.CLOSED;
        this.updatedAt = DomainTimestamp.now();
    }

    public AcademicPeriodId id() {
        return id;
    }

    public AcademicPeriodName name() {
        return name;
    }

    public LocalDate startDate() {
        return startDate;
    }

    public LocalDate endDate() {
        return endDate;
    }

    public AcademicPeriodStatus status() {
        return status;
    }

    public DomainTimestamp createdAt() {
        return createdAt;
    }

    public DomainTimestamp updatedAt() {
        return updatedAt;
    }

    private static void validateDateRange(LocalDate startDate, LocalDate endDate) {
        Objects.requireNonNull(startDate, "La fecha de inicio del periodo academico es obligatoria");
        Objects.requireNonNull(endDate, "La fecha de fin del periodo academico es obligatoria");

        if (endDate.isBefore(startDate)) {
            throw new IllegalArgumentException("La fecha de fin no puede ser anterior a la fecha de inicio");
        }
    }
}
