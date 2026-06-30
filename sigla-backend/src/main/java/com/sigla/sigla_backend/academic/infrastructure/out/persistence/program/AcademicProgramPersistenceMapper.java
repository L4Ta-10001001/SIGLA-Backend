package com.sigla.sigla_backend.academic.infrastructure.out.persistence.program;

import com.sigla.sigla_backend.academic.domain.model.AcademicProgram;
import com.sigla.sigla_backend.academic.domain.valueobject.AcademicProgramId;
import com.sigla.sigla_backend.academic.domain.valueobject.FacultyId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class AcademicProgramPersistenceMapper {

    private AcademicProgramPersistenceMapper() {
    }

    public static AcademicProgramJpaEntity toJpaEntity(AcademicProgram academicProgram) {
        return new AcademicProgramJpaEntity(
            academicProgram.id().value(),
            academicProgram.facultyId().value(),
            academicProgram.name().value(),
            academicProgram.createdAt().value(),
            academicProgram.updatedAt().value()
        );
    }

    public static AcademicProgram toDomain(AcademicProgramJpaEntity entity) {
        return AcademicProgram.restore(
            AcademicProgramId.from(entity.getId()),
            FacultyId.from(entity.getFacultyId()),
            entity.getName(),
            DomainTimestamp.from(entity.getCreatedAt()),
            DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
