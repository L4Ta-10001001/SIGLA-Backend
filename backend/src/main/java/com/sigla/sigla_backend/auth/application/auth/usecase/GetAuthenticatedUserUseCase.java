package com.sigla.sigla_backend.auth.application.auth.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.exception.UserNotFoundException;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.Email;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;

@Service
public class GetAuthenticatedUserUseCase {

    private final UserRepository userRepository;

    public GetAuthenticatedUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public UserResponse execute(UUID userId) {
        return userRepository.findById(UserId.from(userId))
                .map(UserResponse::from)
                .orElseThrow(() -> new UserNotFoundException(userId));
    }

    public UserResponse execute(String email) {
        return userRepository.findByEmail(Email.of(email))
                .map(UserResponse::from)
                .orElseThrow(() -> new UserNotFoundException(email));
    }
}
