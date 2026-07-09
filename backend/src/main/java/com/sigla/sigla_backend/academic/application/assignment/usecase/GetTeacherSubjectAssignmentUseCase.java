package com.sigla.sigla_backend.academic.application.assignment.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.domain.exception.TeacherSubjectAssignmentNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;

@Service
public class GetTeacherSubjectAssignmentUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;

    public GetTeacherSubjectAssignmentUseCase(TeacherSubjectAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional(readOnly = true)
    public TeacherSubjectAssignmentResponse execute(UUID id) {
        return assignmentRepository.findById(TeacherSubjectAssignmentId.from(id))
            .map(TeacherSubjectAssignmentResponse::from)
            .orElseThrow(() -> new TeacherSubjectAssignmentNotFoundException(id));
    }
}
