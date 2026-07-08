package com.sigla.sigla_backend.laboratory.application.image.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.laboratory.domain.exception.LaboratoryImageNotFoundException;
import com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image.LaboratoryImageJpaRepository;
import com.sigla.sigla_backend.shared.application.storage.ImageStoragePort;

@Service
public class DeleteLaboratoryImageUseCase {

    private final LaboratoryImageJpaRepository laboratoryImageRepository;
    private final ImageStoragePort imageStoragePort;

    public DeleteLaboratoryImageUseCase(
            LaboratoryImageJpaRepository laboratoryImageRepository,
            ImageStoragePort imageStoragePort) {
        this.laboratoryImageRepository = laboratoryImageRepository;
        this.imageStoragePort = imageStoragePort;
    }

    @Transactional
    public void execute(UUID laboratoryId, UUID imageId) {
        var image = laboratoryImageRepository.findByIdAndLaboratoryId(imageId, laboratoryId)
                .orElseThrow(() -> new LaboratoryImageNotFoundException("La imagen del laboratorio no existe"));

        imageStoragePort.delete(image.getStoragePath());
        laboratoryImageRepository.delete(image);
    }
}
