package com.sigla.sigla_backend.scheduling.domain.service;

import com.sigla.sigla_backend.academic.domain.valueobject.SubjectId;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;

public interface TeacherSubjectAssignmentChecker {

    boolean existsActiveAssignment(TeacherId teacherId, SubjectId subjectId);
}
