package com.sigla.sigla_backend.incident.application.incidentimage.usecase;

import java.util.UUID;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.sigla.sigla_backend.incident.domain.exception.IncidentImageNotFoundException;
import com.sigla.sigla_backend.incident.infrastructure.out.persistence.incidentimage.IncidentImageJpaRepository;
import com.sigla.sigla_backend.shared.application.storage.ImageStoragePort;

@Service
public class DeleteIncidentImageUseCase {

    private final IncidentImageJpaRepository incidentImageRepository;
    private final ImageStoragePort imageStoragePort;

    public DeleteIncidentImageUseCase(
            IncidentImageJpaRepository incidentImageRepository,
            ImageStoragePort imageStoragePort) {
        this.incidentImageRepository = incidentImageRepository;
        this.imageStoragePort = imageStoragePort;
    }

    @Transactional
    public void execute(UUID incidentId, UUID imageId) {
        var image = incidentImageRepository.findByIdAndIncidentId(imageId, incidentId)
                .orElseThrow(() -> new IncidentImageNotFoundException("La imagen de la incidencia no existe"));

        imageStoragePort.delete(image.getStoragePath());
        incidentImageRepository.delete(image);
    }
}
