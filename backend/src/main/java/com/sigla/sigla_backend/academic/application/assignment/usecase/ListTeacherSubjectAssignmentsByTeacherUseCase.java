package com.sigla.sigla_backend.academic.application.assignment.usecase;

import java.util.List;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.academic.application.assignment.dto.TeacherSubjectAssignmentResponse;
import com.sigla.sigla_backend.academic.domain.exception.TeacherUserNotValidException;
import com.sigla.sigla_backend.academic.domain.repository.TeacherSubjectAssignmentRepository;
import com.sigla.sigla_backend.academic.domain.service.TeacherUserChecker;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;

@Service
public class ListTeacherSubjectAssignmentsByTeacherUseCase {

    private final TeacherSubjectAssignmentRepository assignmentRepository;
    private final TeacherUserChecker teacherUserChecker;

    public ListTeacherSubjectAssignmentsByTeacherUseCase(
            TeacherSubjectAssignmentRepository assignmentRepository,
            TeacherUserChecker teacherUserChecker) {
        this.assignmentRepository = assignmentRepository;
        this.teacherUserChecker = teacherUserChecker;
    }

    @Transactional(readOnly = true)
    public List<TeacherSubjectAssignmentResponse> execute(UUID teacherIdValue) {
        var teacherId = TeacherId.from(teacherIdValue);

        if (!teacherUserChecker.existsEnabledTeacher(teacherId)) {
            throw new TeacherUserNotValidException(teacherIdValue);
        }

        return assignmentRepository.findAllByTeacherId(teacherId)
            .stream()
            .map(TeacherSubjectAssignmentResponse::from)
            .toList();
    }
}
