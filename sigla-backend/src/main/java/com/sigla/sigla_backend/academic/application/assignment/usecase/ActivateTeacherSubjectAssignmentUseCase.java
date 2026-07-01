package com.sigla.sigla_backend.academic.application.assignment.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.domain.exception.TeacherSubjectAssignmentNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;

@Service
public class ActivateTeacherSubjectAssignmentUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;

    public ActivateTeacherSubjectAssignmentUseCase(TeacherSubjectAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional
    public TeacherSubjectAssignmentResponse execute(UUID id) {
        var assignment = assignmentRepository.findById(TeacherSubjectAssignmentId.from(id))
            .orElseThrow(() -> new TeacherSubjectAssignmentNotFoundException(id));

        assignment.activate();
        return TeacherSubjectAssignmentResponse.from(assignmentRepository.save(assignment));
    }
}
