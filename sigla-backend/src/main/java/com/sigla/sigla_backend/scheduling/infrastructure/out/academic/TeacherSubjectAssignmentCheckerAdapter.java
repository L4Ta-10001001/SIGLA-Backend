package com.sigla.sigla_backend.scheduling.infrastructure.out.academic;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.scheduling.domain.service.TeacherSubjectAssignmentChecker;

@Component
public class TeacherSubjectAssignmentCheckerAdapter implements TeacherSubjectAssignmentChecker {

    private final TeacherSubjectAssignmentRepository assignmentRepository;

    public TeacherSubjectAssignmentCheckerAdapter(TeacherSubjectAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @Override
    public boolean existsActiveAssignment(TeacherId teacherId, SubjectId subjectId) {
        return assignmentRepository.existsActiveByTeacherIdAndSubjectId(teacherId, subjectId);
    }
}
