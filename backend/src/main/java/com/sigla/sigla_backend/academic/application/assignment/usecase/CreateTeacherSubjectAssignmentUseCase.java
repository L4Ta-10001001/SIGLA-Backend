package com.sigla.sigla_backend.academic.application.assignment.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.assignment.command.CreateTeacherSubjectAssignmentCommand;
import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.domain.exception.SubjectNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.TeacherSubjectAssignmentAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.TeacherUserNotValidException;
import com.sigla.sigla_backend.academic.domain.model.TeacherSubjectAssignment;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.service.TeacherUserChecker;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentStatus;

@Service
public class CreateTeacherSubjectAssignmentUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;
    private final SubjectRepository subjectRepository;
    private final TeacherUserChecker teacherUserChecker;

    public CreateTeacherSubjectAssignmentUseCase(
            TeacherSubjectAssignmentRepository assignmentRepository,
            SubjectRepository subjectRepository,
            TeacherUserChecker teacherUserChecker) {
        this.assignmentRepository = assignmentRepository;
        this.subjectRepository = subjectRepository;
        this.teacherUserChecker = teacherUserChecker;
    }

    @Transactional
    public TeacherSubjectAssignmentResponse execute(CreateTeacherSubjectAssignmentCommand command) {
        var teacherId = TeacherId.from(command.teacherId());
        var subjectId = SubjectId.from(command.subjectId());
        var status = TeacherSubjectAssignmentStatus.from(command.status());

        validateTeacherAndSubject(command, teacherId, subjectId);

        if (assignmentRepository.existsByTeacherIdAndSubjectId(teacherId, subjectId)) {
            throw new TeacherSubjectAssignmentAlreadyExistsException();
        }

        var assignment = TeacherSubjectAssignment.create(teacherId, subjectId, status);
        return TeacherSubjectAssignmentResponse.from(assignmentRepository.save(assignment));
    }

    private void validateTeacherAndSubject(
            CreateTeacherSubjectAssignmentCommand command,
            TeacherId teacherId,
            SubjectId subjectId) {
        if (!teacherUserChecker.existsEnabledTeacher(teacherId)) {
            throw new TeacherUserNotValidException(command.teacherId());
        }

        subjectRepository.findById(subjectId)
            .orElseThrow(() -> new SubjectNotFoundException(command.subjectId()));
    }
}
