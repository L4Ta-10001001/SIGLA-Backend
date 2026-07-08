package com.sigla.sigla_backend.auth.infrastructure.out.persistence.user;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Repository;

import com.sigla.sigla_backend.auth.domain.model.User;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.Email;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;

@Repository
public class UserPersistenceAdapter implements UserRepository {

    private final UserJpaRepository userJpaRepository;

    public UserPersistenceAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        var entity = userJpaRepository.save(UserPersistenceMapper.toJpaEntity(user));
        return UserPersistenceMapper.toDomain(entity);
    }

    @Override
    public Optional<User> findById(UserId id) {
        return userJpaRepository.findById(id.value())
            .map(UserPersistenceMapper::toDomain);
    }

    @Override
    public Optional<User> findByEmail(Email email) {
        return userJpaRepository.findByEmailIgnoreCase(email.value())
            .map(UserPersistenceMapper::toDomain);
    }

    @Override
    public List<User> findAll() {
        return userJpaRepository.findAll()
            .stream()
            .map(UserPersistenceMapper::toDomain)
            .sorted(Comparator.comparing(user -> user.email().value()))
            .toList();
    }

    @Override
    public boolean existsByEmail(Email email) {
        return userJpaRepository.existsByEmailIgnoreCase(email.value());
    }

    @Override
    public boolean existsByEmailExcludingId(Email email, UserId excludedId) {
        return userJpaRepository.existsByEmailIgnoreCaseAndIdNot(email.value(), excludedId.value());
    }

    @Override
    public void deleteById(UserId id) {
        userJpaRepository.deleteById(id.value());
    }
}
