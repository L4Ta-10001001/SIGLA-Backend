package com.sigla.sigla_backend.auth.application.user.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.domain.exception.UserNotFoundException;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;

@Service
public class DeleteUserUseCase {

    private final UserRepository userRepository;

    public DeleteUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public void execute(UUID id) {
        var userId = UserId.from(id);

        userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(id));

        userRepository.deleteById(userId);
    }
}
