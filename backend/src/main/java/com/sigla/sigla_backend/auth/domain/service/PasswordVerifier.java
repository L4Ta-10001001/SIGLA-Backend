package com.sigla.sigla_backend.auth.domain.service;

public interface PasswordVerifier {

    boolean matches(String rawPassword, String passwordHash);
}
