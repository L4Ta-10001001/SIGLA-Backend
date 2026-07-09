package com.sigla.sigla_backend.academic.infrastructure.out.persistence.subject;

import com.sigla.sigla_backend.academic.domain.model.Subject;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class SubjectPersistenceMapper {

    private SubjectPersistenceMapper() {
    }

    public static SubjectJpaEntity toJpaEntity(Subject subject) {
        return new SubjectJpaEntity(
            subject.id().value(),
            subject.academicProgramId().value(),
            subject.name().value(),
            subject.semester().value(),
            subject.createdAt().value(),
            subject.updatedAt().value()
        );
    }

    public static Subject toDomain(SubjectJpaEntity entity) {
        return Subject.restore(
            SubjectId.from(entity.getId()),
            AcademicProgramId.from(entity.getAcademicProgramId()),
            entity.getName(),
            entity.getSemester(),
            DomainTimestamp.from(entity.getCreatedAt()),
            DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
