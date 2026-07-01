package com.sigla.sigla_backend.academic.infrastructure.out.persistence.assignment;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherSubjectAssignmentJpaRepository extends JpaRepository<TeacherSubjectAssignmentJpaEntity, UUID> {

    List<TeacherSubjectAssignmentJpaEntity> findAllByTeacherId(UUID teacherId);

    List<TeacherSubjectAssignmentJpaEntity> findAllBySubjectId(UUID subjectId);

    boolean existsByTeacherIdAndSubjectId(UUID teacherId, UUID subjectId);

    boolean existsByTeacherIdAndSubjectIdAndIdNot(UUID teacherId, UUID subjectId, UUID id);
}
