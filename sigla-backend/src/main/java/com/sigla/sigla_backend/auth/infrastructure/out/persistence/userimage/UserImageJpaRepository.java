package com.sigla.sigla_backend.auth.infrastructure.out.persistence.userimage;

import java.util.Optional;
import java.util.UUID;

import org.springframework.data.jpa.repository.JpaRepository;

public interface UserImageJpaRepository extends JpaRepository<UserImageJpaEntity, UUID> {

    Optional<UserImageJpaEntity> findByUserId(UUID userId);
}
