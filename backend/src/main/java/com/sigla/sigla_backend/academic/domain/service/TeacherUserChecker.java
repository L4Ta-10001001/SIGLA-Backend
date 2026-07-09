package com.sigla.sigla_backend.academic.domain.service;

import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;

public interface TeacherUserChecker {

    boolean existsEnabledTeacher(TeacherId teacherId);
}
