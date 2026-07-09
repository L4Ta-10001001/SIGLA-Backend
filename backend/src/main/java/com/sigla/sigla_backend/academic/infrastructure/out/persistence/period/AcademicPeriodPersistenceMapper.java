package com.sigla.sigla_backend.academic.infrastructure.out.persistence.period;

import com.sigla.sigla_backend.academic.domain.model.AcademicPeriod;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicPeriodId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class AcademicPeriodPersistenceMapper {

    private AcademicPeriodPersistenceMapper() {
    }

    public static AcademicPeriodJpaEntity toJpaEntity(AcademicPeriod academicPeriod) {
        return new AcademicPeriodJpaEntity(
            academicPeriod.id().value(),
            academicPeriod.name().value(),
            academicPeriod.startDate(),
            academicPeriod.endDate(),
            academicPeriod.status(),
            academicPeriod.createdAt().value(),
            academicPeriod.updatedAt().value()
        );
    }

    public static AcademicPeriod toDomain(AcademicPeriodJpaEntity entity) {
        return AcademicPeriod.restore(
            AcademicPeriodId.from(entity.getId()),
            entity.getName(),
            entity.getStartDate(),
            entity.getEndDate(),
            entity.getStatus(),
            DomainTimestamp.from(entity.getCreatedAt()),
            DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
