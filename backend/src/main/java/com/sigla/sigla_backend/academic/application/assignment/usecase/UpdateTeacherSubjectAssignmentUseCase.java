package com.sigla.sigla_backend.academic.application.assignment.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.assignment.command.UpdateTeacherSubjectAssignmentCommand;
import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.domain.exception.SubjectNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.TeacherSubjectAssignmentAlreadyExistsException;
import com.sigla.sigla_backend.academic.domain.exception.TeacherSubjectAssignmentNotFoundException;
import com.sigla.sigla_backend.academic.domain.exception.TeacherUserNotValidException;
import com.sigla.sigla_backend.academic.domain.repository.SubjectRepository;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.service.TeacherUserChecker;
import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherSubjectAssignmentStatus;

@Service
public class UpdateTeacherSubjectAssignmentUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;
    private final SubjectRepository subjectRepository;
    private final TeacherUserChecker teacherUserChecker;

    public UpdateTeacherSubjectAssignmentUseCase(
            TeacherSubjectAssignmentRepository assignmentRepository,
            SubjectRepository subjectRepository,
            TeacherUserChecker teacherUserChecker) {
        this.assignmentRepository = assignmentRepository;
        this.subjectRepository = subjectRepository;
        this.teacherUserChecker = teacherUserChecker;
    }

    @Transactional
    public TeacherSubjectAssignmentResponse execute(UpdateTeacherSubjectAssignmentCommand command) {
        var assignmentId = TeacherSubjectAssignmentId.from(command.id());
        var teacherId = TeacherId.from(command.teacherId());
        var subjectId = SubjectId.from(command.subjectId());
        var status = TeacherSubjectAssignmentStatus.from(command.status());
        var assignment = assignmentRepository.findById(assignmentId)
            .orElseThrow(() -> new TeacherSubjectAssignmentNotFoundException(command.id()));

        if (!teacherUserChecker.existsEnabledTeacher(teacherId)) {
            throw new TeacherUserNotValidException(command.teacherId());
        }

        subjectRepository.findById(subjectId)
            .orElseThrow(() -> new SubjectNotFoundException(command.subjectId()));

        if (assignmentRepository.existsByTeacherIdAndSubjectIdExcludingId(teacherId, subjectId, assignmentId)) {
            throw new TeacherSubjectAssignmentAlreadyExistsException();
        }

        assignment.update(teacherId, subjectId, status);
        return TeacherSubjectAssignmentResponse.from(assignmentRepository.save(assignment));
    }
}
