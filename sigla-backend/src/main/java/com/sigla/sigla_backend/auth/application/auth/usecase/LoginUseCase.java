package com.sigla.sigla_backend.auth.application.auth.usecase;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.auth.application.auth.command.LoginCommand;
import com.sigla.sigla_backend.auth.application.auth.dto.AuthResponse;
import com.sigla.sigla_backend.auth.application.auth.port.JwtTokenIssuer;
import com.sigla.sigla_backend.auth.application.user.dto.UserResponse;
import com.sigla.sigla_backend.auth.domain.exception.InvalidCredentialsException;
import com.sigla.sigla_backend.auth.domain.exception.UserDisabledException;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.service.PasswordVerifier;
import com.sigla.sigla_backend.auth.domain.valueobject.Email;

@Service
public class LoginUseCase {

    private final UserRepository userRepository;
    private final PasswordVerifier passwordVerifier;
    private final JwtTokenIssuer jwtTokenIssuer;

    public LoginUseCase(UserRepository userRepository, PasswordVerifier passwordVerifier, JwtTokenIssuer jwtTokenIssuer) {
        this.userRepository = userRepository;
        this.passwordVerifier = passwordVerifier;
        this.jwtTokenIssuer = jwtTokenIssuer;
    }

    public AuthResponse execute(LoginCommand command) {
        var user = userRepository.findByEmail(Email.of(command.email()))
                .orElseThrow(InvalidCredentialsException::new);

        if (!user.enabled()) {
            throw new UserDisabledException();
        }

        if (!passwordVerifier.matches(command.password(), user.passwordHash().value())) {
            throw new InvalidCredentialsException();
        }

        return AuthResponse.bearer(jwtTokenIssuer.issue(user), UserResponse.from(user));
    }
}
