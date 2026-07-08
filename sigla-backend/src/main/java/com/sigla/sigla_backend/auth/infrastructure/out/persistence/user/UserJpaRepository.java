package com.sigla.sigla_backend.auth.infrastructure.out.persistence.user;

import java.util.UUID;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.sigla.sigla_backend.auth.domain.valueobject.UserRole;

public interface UserJpaRepository extends JpaRepository<UserJpaEntity, UUID> {

    Optional<UserJpaEntity> findByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCase(String email);

    boolean existsByEmailIgnoreCaseAndIdNot(String email, UUID id);

    boolean existsByIdAndRoleAndEnabled(UUID id, UserRole role, boolean enabled);
}
