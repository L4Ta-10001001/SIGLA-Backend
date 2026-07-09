package com.sigla.sigla_backend.auth.application.user.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.UserRole;

@Service
public class ListUsersUseCase {

    private final UserRepository userRepository;

    public ListUsersUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> execute(UserRole role) {
        return userRepository.findAll()
            .stream()
            .filter(user -> role == null || user.role() == role)
            .map(UserResponse::from)
            .toList();
    }
}
