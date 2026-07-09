package com.sigla.sigla_backend.auth.domain.repository;

import java.util.List;
import java.util.Optional;

import com.sigla.sigla_backend.auth.domain.model.User;
import com.sigla.sigla_backend.auth.domain.valueobject.Email;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;

public interface UserRepository {

    User save(User user);

    Optional<User> findById(UserId id);

    Optional<User> findByEmail(Email email);

    List<User> findAll();

    boolean existsByEmail(Email email);

    boolean existsByEmailExcludingId(Email email, UserId excludedId);

    void deleteById(UserId id);
}
