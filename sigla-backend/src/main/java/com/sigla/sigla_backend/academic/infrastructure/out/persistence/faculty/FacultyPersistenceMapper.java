package com.sigla.sigla_backend.academic.infrastructure.out.persistence.faculty;

import com.sigla.sigla_backend.academic.domain.model.Faculty;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class FacultyPersistenceMapper {

    private FacultyPersistenceMapper() {
    }

    public static FacultyJpaEntity toJpaEntity(Faculty faculty) {
        return new FacultyJpaEntity(
            faculty.id().value(),
            faculty.name().value(),
            faculty.createdAt().value(),
            faculty.updatedAt().value()
        );
    }

    public static Faculty toDomain(FacultyJpaEntity entity) {
        return Faculty.restore(
            FacultyId.from(entity.getId()),
            entity.getName(),
            DomainTimestamp.from(entity.getCreatedAt()),
            DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
