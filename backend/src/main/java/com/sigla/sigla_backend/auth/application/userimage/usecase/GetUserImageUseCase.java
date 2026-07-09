package com.sigla.sigla_backend.auth.application.userimage.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;

import com.sigla.sigla_backend.auth.application.userimage.dto.UserImageResponse;
import com.sigla.sigla_backend.auth.domain.exception.UserImageNotFoundException;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.userimage.UserImageJpaEntity;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.userimage.UserImageJpaRepository;

@Service
public class GetUserImageUseCase {

    private final UserImageJpaRepository userImageRepository;

    public GetUserImageUseCase(UserImageJpaRepository userImageRepository) {
        this.userImageRepository = userImageRepository;
    }

    public UserImageResponse execute(UUID userId) {
        return userImageRepository.findByUserId(userId)
                .map(this::toResponse)
                .orElseThrow(() -> new UserImageNotFoundException("El usuario no tiene imagen registrada"));
    }

    private UserImageResponse toResponse(UserImageJpaEntity entity) {
        return new UserImageResponse(entity.getId(), entity.getUserId(), entity.getFileName(),
                entity.getContentType(), entity.getSizeBytes(), entity.getStoragePath(),
                entity.getPublicUrl(), entity.getCreatedAt());
    }
}
