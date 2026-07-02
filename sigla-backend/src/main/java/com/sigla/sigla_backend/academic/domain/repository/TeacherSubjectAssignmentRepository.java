package com.sigla.sigla_backend.academic.domain.repository;

import java.util.List;
import java.util.Optional;

import com.sigla.sigla_backend.academic.domain.model.TeacherSubjectAssignment;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;

public interface TeacherSubjectAssignmentRepository {

    TeacherSubjectAssignment save(TeacherSubjectAssignment assignment);

    Optional<TeacherSubjectAssignment> findById(TeacherSubjectAssignmentId id);

    List<TeacherSubjectAssignment> findAll();

    List<TeacherSubjectAssignment> findAllByTeacherId(TeacherId teacherId);

    List<TeacherSubjectAssignment> findAllBySubjectId(SubjectId subjectId);

    boolean existsByTeacherIdAndSubjectId(TeacherId teacherId, SubjectId subjectId);

    boolean existsActiveByTeacherIdAndSubjectId(TeacherId teacherId, SubjectId subjectId);

    boolean existsByTeacherIdAndSubjectIdExcludingId(
            TeacherId teacherId,
            SubjectId subjectId,
            TeacherSubjectAssignmentId excludedId);

    void deleteById(TeacherSubjectAssignmentId id);
}
