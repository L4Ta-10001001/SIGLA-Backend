package com.sigla.sigla_backend.academic.application.assignment.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.domain.exception.TeacherSubjectAssignmentNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;

@Service
public class DeactivateTeacherSubjectAssignmentUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;

    public DeactivateTeacherSubjectAssignmentUseCase(TeacherSubjectAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional
    public TeacherSubjectAssignmentResponse execute(UUID id) {
        var assignment = assignmentRepository.findById(TeacherSubjectAssignmentId.from(id))
            .orElseThrow(() -> new TeacherSubjectAssignmentNotFoundException(id));

        assignment.deactivate();
        return TeacherSubjectAssignmentResponse.from(assignmentRepository.save(assignment));
    }
}
