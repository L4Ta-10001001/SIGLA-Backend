package com.sigla.sigla_backend.academic.infrastructure.out.auth;

import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.academic.domain.service.TeacherUserChecker;
import com.sigla.sigla_backend.academic.domain.valueobject.TeacherId;
import com.sigla.sigla_backend.auth.domain.valueobject.UserRole;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.user.UserJpaRepository;

@Component
public class AuthTeacherUserCheckerAdapter implements TeacherUserChecker {

    private final UserJpaRepository userJpaRepository;

    public AuthTeacherUserCheckerAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public boolean existsEnabledTeacher(TeacherId teacherId) {
        return userJpaRepository.existsByIdAndRoleAndEnabled(teacherId.value(), UserRole.TEACHER, true);
    }
}
