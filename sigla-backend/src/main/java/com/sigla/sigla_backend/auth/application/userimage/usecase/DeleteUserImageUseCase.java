package com.sigla.sigla_backend.auth.application.userimage.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.auth.domain.exception.UserImageNotFoundException;
import com.sigla.sigla_backend.auth.infrastructure.out.persistence.userimage.UserImageJpaRepository;
import com.sigla.sigla_backend.shared.application.storage.ImageStoragePort;

@Service
public class DeleteUserImageUseCase {

    private final UserImageJpaRepository userImageRepository;
    private final ImageStoragePort imageStoragePort;

    public DeleteUserImageUseCase(UserImageJpaRepository userImageRepository, ImageStoragePort imageStoragePort) {
        this.userImageRepository = userImageRepository;
        this.imageStoragePort = imageStoragePort;
    }

    @Transactional
    public void execute(UUID userId) {
        var image = userImageRepository.findByUserId(userId)
                .orElseThrow(() -> new UserImageNotFoundException("El usuario no tiene imagen registrada"));

        imageStoragePort.delete(image.getStoragePath());
        userImageRepository.delete(image);
    }
}
