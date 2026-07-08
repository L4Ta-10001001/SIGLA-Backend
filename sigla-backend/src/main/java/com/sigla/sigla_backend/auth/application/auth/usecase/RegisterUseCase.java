package com.sigla.sigla_backend.auth.application.auth.usecase;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.application.auth.command.RegisterCommand;
import com.sigla.sigla_backend.auth.application.auth.dto.AuthResponse;
import com.sigla.sigla_backend.auth.application.auth.port.JwtTokenIssuer;
import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.exception.UserAlreadyExistsException;
import com.sigla.sigla_backend.auth.domain.model.User;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.service.PasswordHasher;
import com.sigla.sigla_backend.auth.domain.valueobject.Email;
import com.sigla.sigla_backend.auth.domain.valueobject.UserRole;

@Service
public class RegisterUseCase {

    private final UserRepository userRepository;
    private final PasswordHasher passwordHasher;
    private final JwtTokenIssuer jwtTokenIssuer;

    public RegisterUseCase(UserRepository userRepository, PasswordHasher passwordHasher, JwtTokenIssuer jwtTokenIssuer) {
        this.userRepository = userRepository;
        this.passwordHasher = passwordHasher;
        this.jwtTokenIssuer = jwtTokenIssuer;
    }

    @Transactional
    public AuthResponse execute(RegisterCommand command) {
        var email = Email.of(command.email());

        if (userRepository.existsByEmail(email)) {
            throw new UserAlreadyExistsException(email.value());
        }

        var user = User.create(
                command.firstName(),
                command.lastName(),
                email.value(),
                passwordHasher.hash(command.password()),
                UserRole.TEACHER,
                true);

        var saved = userRepository.save(user);
        return AuthResponse.bearer(jwtTokenIssuer.issue(saved), UserResponse.from(saved));
    }
}
