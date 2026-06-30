package com.sigla.sigla_backend.auth.infrastructure.out.persistence.user;

import com.sigla.sigla_backend.auth.domain.model.User;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;
import com.sigla.sigla_backend.shared.domain.valueobject.DomainTimestamp;

public final class UserPersistenceMapper {

    private UserPersistenceMapper() {
    }

    public static UserJpaEntity toJpaEntity(User user) {
        return new UserJpaEntity(
            user.id().value(),
            user.firstName().value(),
            user.lastName().value(),
            user.email().value(),
            user.passwordHash().value(),
            user.role(),
            user.enabled(),
            user.createdAt().value(),
            user.updatedAt().value()
        );
    }

    public static User toDomain(UserJpaEntity entity) {
        return User.restore(
            UserId.from(entity.getId()),
            entity.getFirstName(),
            entity.getLastName(),
            entity.getEmail(),
            entity.getPasswordHash(),
            entity.getRole(),
            entity.isEnabled(),
            DomainTimestamp.from(entity.getCreatedAt()),
            DomainTimestamp.from(entity.getUpdatedAt())
        );
    }
}
