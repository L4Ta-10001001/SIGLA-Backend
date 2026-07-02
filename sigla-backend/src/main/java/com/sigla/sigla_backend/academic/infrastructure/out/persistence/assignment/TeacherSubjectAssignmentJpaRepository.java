package com.sigla.sigla_backend.academic.infrastructure.out.persistence.assignment;

import java.util.List;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentStatus;

public interface TeacherSubjectAssignmentJpaRepository extends JpaRepository<TeacherSubjectAssignmentJpaEntity, UUID> {

    List<TeacherSubjectAssignmentJpaEntity> findAllByTeacherId(UUID teacherId);

    List<TeacherSubjectAssignmentJpaEntity> findAllBySubjectId(UUID subjectId);

    boolean existsByTeacherIdAndSubjectId(UUID teacherId, UUID subjectId);

    boolean existsByTeacherIdAndSubjectIdAndStatus(UUID teacherId, UUID subjectId, TeacherSubjectAssignmentStatus status);

    boolean existsByTeacherIdAndSubjectIdAndIdNot(UUID teacherId, UUID subjectId, UUID id);
}
