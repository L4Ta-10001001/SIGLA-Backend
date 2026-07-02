package com.sigla.sigla_backend.academic.infrastructure.out.persistence.assignment;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.sigla.sigla_backend.academic.domain.model.TeacherSubjectAssignment;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentStatus;

@Repository
public class TeacherSubjectAssignmentPersistenceAdapter implements TeacherSubjectAssignmentRepository {

    private final TeacherSubjectAssignmentJpaRepository assignmentJpaRepository;

    public TeacherSubjectAssignmentPersistenceAdapter(TeacherSubjectAssignmentJpaRepository assignmentJpaRepository) {
        this.assignmentJpaRepository = assignmentJpaRepository;
    }

    @Override
    public TeacherSubjectAssignment save(TeacherSubjectAssignment assignment) {
        var entity = assignmentJpaRepository.save(TeacherSubjectAssignmentPersistenceMapper.toJpaEntity(assignment));
        return TeacherSubjectAssignmentPersistenceMapper.toDomain(entity);
    }

    @Override
    public Optional<TeacherSubjectAssignment> findById(TeacherSubjectAssignmentId id) {
        return assignmentJpaRepository.findById(id.value())
            .map(TeacherSubjectAssignmentPersistenceMapper::toDomain);
    }

    @Override
    public List<TeacherSubjectAssignment> findAll() {
        return assignmentJpaRepository.findAll()
            .stream()
            .map(TeacherSubjectAssignmentPersistenceMapper::toDomain)
            .sorted(Comparator.comparing(assignment -> assignment.createdAt().value()))
            .toList();
    }

    @Override
    public List<TeacherSubjectAssignment> findAllByTeacherId(TeacherId teacherId) {
        return assignmentJpaRepository.findAllByTeacherId(teacherId.value())
            .stream()
            .map(TeacherSubjectAssignmentPersistenceMapper::toDomain)
            .sorted(Comparator.comparing(assignment -> assignment.createdAt().value()))
            .toList();
    }

    @Override
    public List<TeacherSubjectAssignment> findAllBySubjectId(SubjectId subjectId) {
        return assignmentJpaRepository.findAllBySubjectId(subjectId.value())
            .stream()
            .map(TeacherSubjectAssignmentPersistenceMapper::toDomain)
            .sorted(Comparator.comparing(assignment -> assignment.createdAt().value()))
            .toList();
    }

    @Override
    public boolean existsByTeacherIdAndSubjectId(TeacherId teacherId, SubjectId subjectId) {
        return assignmentJpaRepository.existsByTeacherIdAndSubjectId(teacherId.value(), subjectId.value());
    }

    @Override
    public boolean existsActiveByTeacherIdAndSubjectId(TeacherId teacherId, SubjectId subjectId) {
        return assignmentJpaRepository.existsByTeacherIdAndSubjectIdAndStatus(
            teacherId.value(),
            subjectId.value(),
            TeacherSubjectAssignmentStatus.ACTIVE
        );
    }

    @Override
    public boolean existsByTeacherIdAndSubjectIdExcludingId(
            TeacherId teacherId,
            SubjectId subjectId,
            TeacherSubjectAssignmentId excludedId) {
        return assignmentJpaRepository.existsByTeacherIdAndSubjectIdAndIdNot(
            teacherId.value(),
            subjectId.value(),
            excludedId.value()
        );
    }

    @Override
    public void deleteById(TeacherSubjectAssignmentId id) {
        assignmentJpaRepository.deleteById(id.value());
    }
}
