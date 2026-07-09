package com.sigla.sigla_backend.auth.application.user.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.application.user.command.CreateUserCommand;
import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.exception.UserAlreadyExistsException;
import com.sigla.sigla_backend.auth.domain.model.User;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.service.PasswordHasher;
import com.sigla.sigla_backend.auth.domain.valueobject.Email;
import com.sigla.sigla_backend.auth.domain.valueobject.UserRole;

@Service
public class CreateUserUseCase {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;

    public CreateUserUseCase(UserRepository userRepository, PasswordHasher passwordHasher) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
    }

    @Transactional
    public UserResponse execute(CreateUserCommand command) {
        var email = Email.of(command.email());
        var role = UserRole.from(command.role());
        var enabled = command.enabled() == null || command.enabled();

        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException(email.value());
        }

        var user = User.create(
            command.firstName(),
            command.lastName(),
            email.value(),
            passwordHasher.hash(command.password()),
            role,
            enabled
        );

        return UserResponse.from(userRepository.save(user));
    }
}
