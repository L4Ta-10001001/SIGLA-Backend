package com.sigla.sigla_backend.auth.domain.service;

public interface PasswordHasher {

    String hash(String rawPassword);
}
