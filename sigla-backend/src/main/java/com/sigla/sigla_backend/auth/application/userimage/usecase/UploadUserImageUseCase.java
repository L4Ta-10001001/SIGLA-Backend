package com.sigla.sigla_backend.auth.application.userimage.usecase;

import java.time.Instant;
import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.application.userimage.dto.UserImageResponse;
import com.sigla.sigla_backend.auth.domain.exception.UserNotFoundException;
import com.sigla.sigla_backend.auth.domain.repository.UserRepository;
import com.sigla.sigla_backend.auth.domain.valueobject.UserId;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.userimage.UserImageJpaEntity;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.userimage.UserImageJpaRepository;
import com.sigla.sigla_backend.shared.application.storage.ImageStoragePort;
import com.sigla.sigla_backend.shared.application.storage.ImageUpload;

@Service
public class UploadUserImageUseCase {

    private final UserRepository userRepository;
    private final UserImageJpaRepository userImageRepository;
    private final ImageStoragePort imageStoragePort;

    public UploadUserImageUseCase(
            UserRepository userRepository,
            UserImageJpaRepository userImageRepository,
            ImageStoragePort imageStoragePort) {
        this.userRepository = userRepository;
        this.userImageRepository = userImageRepository;
        this.imageStoragePort = imageStoragePort;
    }

    @Transactional
    public UserImageResponse execute(UUID userId, ImageUpload imageUpload) {
        userRepository.findById(UserId.from(userId))
                .orElseThrow(() -> new UserNotFoundException(userId));

        userImageRepository.findByUserId(userId)
                .ifPresent(existing -> {
                    imageStoragePort.delete(existing.getStoragePath());
                    userImageRepository.delete(existing);
                    userImageRepository.flush();
                });

        var storedImage = imageStoragePort.upload("users/" + userId, imageUpload);
        var entity = userImageRepository.save(new UserImageJpaEntity(
                UUID.randomUUID(),
                userId,
                storedImage.fileName(),
                storedImage.contentType(),
                storedImage.sizeBytes(),
                storedImage.storagePath(),
                storedImage.publicUrl(),
                Instant.now()));

        return toResponse(entity);
    }

    private UserImageResponse toResponse(UserImageJpaEntity entity) {
        return new UserImageResponse(entity.getId(), entity.getUserId(), entity.getFileName(),
                entity.getContentType(), entity.getSizeBytes(), entity.getStoragePath(),
                entity.getPublicUrl(), entity.getCreatedAt());
    }
}
