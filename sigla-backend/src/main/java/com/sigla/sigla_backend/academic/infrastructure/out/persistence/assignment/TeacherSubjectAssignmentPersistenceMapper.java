package com.sigla.sigla_backend.academic.infrastructure.out.persistence.assignment;

import com.sigla.sigla_backend.academic.domain.model.TeacherSubjectAssignment;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class TeacherSubjectAssignmentPersistenceMapper {

    private TeacherSubjectAssignmentPersistenceMapper() {
    }

    public static TeacherSubjectAssignmentJpaEntity toJpaEntity(TeacherSubjectAssignment assignment) {
        return new TeacherSubjectAssignmentJpaEntity(
            assignment.id().value(),
            assignment.teacherId().value(),
            assignment.subjectId().value(),
            assignment.status(),
            assignment.createdAt().value(),
            assignment.updatedAt().value()
        );
    }

    public static TeacherSubjectAssignment toDomain(TeacherSubjectAssignmentJpaEntity entity) {
        return TeacherSubjectAssignment.restore(
            TeacherSubjectAssignmentId.from(entity.getId()),
            TeacherId.from(entity.getTeacherId()),
            SubjectId.from(entity.getSubjectId()),
            entity.getStatus(),
            DomainTimestamp.from(entity.getCreatedAt()),
            DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
