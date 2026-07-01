package com.sigla.sigla_backend.academic.application.assignment.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.domain.exception.SubjectNotFoundException;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;

@Service
public class ListTeacherSubjectAssignmentsBySubjectUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;
    private final SubjectRepository subjectRepository;

    public ListTeacherSubjectAssignmentsBySubjectUseCase(
            TeacherSubjectAssignmentRepository assignmentRepository,
            SubjectRepository subjectRepository) {
        this.assignmentRepository = assignmentRepository;
        this.subjectRepository = subjectRepository;
    }

    @Transactional(readOnly = true)
    public List<TeacherSubjectAssignmentResponse> execute(UUID subjectIdValue) {
        var subjectId = SubjectId.from(subjectIdValue);

        subjectRepository.findById(subjectId)
            .orElseThrow(() -> new SubjectNotFoundException(subjectIdValue));

        return assignmentRepository.findAllBySubjectId(subjectId)
            .stream()
            .map(TeacherSubjectAssignmentResponse::from)
            .toList();
    }
}
