package com.sigla.sigla_backend.auth.application.user.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.application.user.command.UpdateUserCommand;
import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.exception.UserAlreadyExistsException;
import com.sigla.sigla_backend.auth.domain.exception.UserNotFoundException;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.Email;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;

@Service
public class UpdateUserUseCase {

    private final UserRepository userRepository;

    public UpdateUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @Transactional
    public UserResponse execute(UpdateUserCommand command) {
        var userId = UserId.from(command.id());
        var email = Email.of(command.email());
        var user = userRepository.findById(userId)
            .orElseThrow(() -> new UserNotFoundException(command.id()));

        if (userRepository.existsByEmailExcludingId(email, userId)) {
            throw new UserAlreadyExistsException(email.value());
        }

        user.update(command.firstName(), command.lastName(), email.value());
        return UserResponse.from(userRepository.save(user));
    }
}
