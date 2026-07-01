package com.sigla.sigla_backend.academic.application.assignment.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;

@Service
public class ListTeacherSubjectAssignmentsUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;

    public ListTeacherSubjectAssignmentsUseCase(TeacherSubjectAssignmentRepository assignmentRepository) {
        this.assignmentRepository = assignmentRepository;
    }

    @Transactional(readOnly = true)
    public List<TeacherSubjectAssignmentResponse> execute() {
        return assignmentRepository.findAll()
            .stream()
            .map(TeacherSubjectAssignmentResponse::from)
            .toList();
    }
}
