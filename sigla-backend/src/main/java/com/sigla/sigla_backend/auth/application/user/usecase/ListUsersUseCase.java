package com.sigla.sigla_backend.auth.application.user.usecase;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;

@Service
public class ListUsersUseCase {

    private final UserRepository userRepository;

    public ListUsersUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional(readOnly = true)
    public List<UserResponse> execute() {
        return userRepository.findAll()
            .stream()
            .map(UserResponse::from)
            .toList();
    }
}
