package com.sigla.sigla_backend.auth.application.user.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.exception.UserNotFoundException;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;

@Service
public class DisableUserUseCase {

    private final UserRepository userRepository;

    public DisableUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse execute(UUID id) {
        var user = userRepository.findById(UserId.from(id))
            .orElseThrow(() -> new UserNotFoundException(id));

        user.disable();
        return UserResponse.from(userRepository.save(user));
    }
}
