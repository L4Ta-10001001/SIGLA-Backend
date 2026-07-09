package com.sigla.sigla_backend.auth.infrastructure.out.security;

import java.util.Objects;

import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;

import com.sigla.sigla_backend.auth.domain.service.PasswordHasher;
import com.sigla.sigla_backend.auth.domain.service.PasswordVerifier;

@Component
public class BCryptPasswordHasher implements PasswordHasher, PasswordVerifier {

    private final PasswordEncoder passwordEncoder;

    public BCryptPasswordHasher(PasswordEncoder passwordEncoder) {
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public String hash(String rawPassword) {
        var password = Objects.requireNonNull(rawPassword, "La contrasena del usuario es obligatoria").trim();

        if (password.isBlank()) {
            throw new IllegalArgumentException("La contrasena del usuario es obligatoria");
        }

        return passwordEncoder.encode(password);
    }

    @Override
    public boolean matches(String rawPassword, String passwordHash) {
        var password = Objects.requireNonNull(rawPassword, "La contrasena del usuario es obligatoria");
        var hash = Objects.requireNonNull(passwordHash, "El hash de la contrasena del usuario es obligatorio");
        return passwordEncoder.matches(password, hash);
    }
}
