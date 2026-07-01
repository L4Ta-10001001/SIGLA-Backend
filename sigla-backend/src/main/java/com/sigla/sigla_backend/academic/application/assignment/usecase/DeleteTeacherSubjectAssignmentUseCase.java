package com.sigla.sigla_backend.academic.application.assignment.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.domain.exception.TeacherSubjectAssignmentNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;

@Service
public class DeleteTeacherSubjectAssignmentUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;

    public DeleteTeacherSubjectAssignmentUseCase(TeacherSubjectAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional
    public void execute(UUID id) {
        var assignmentId = TeacherSubjectAssignmentId.from(id);

        assignmentRepository.findById(assignmentId)
            .orElseThrow(() -> new TeacherSubjectAssignmentNotFoundException(id));

        assignmentRepository.deleteById(assignmentId);
    }
}
