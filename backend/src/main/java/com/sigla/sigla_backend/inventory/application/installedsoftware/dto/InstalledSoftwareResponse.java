package com.sigla.sigla_backend.inventory.application.installedsoftware.dto;

import com.sigla.sigla_backend.inventory.domain.model.InstalledSoftware;

import java.time.Instant;
import java.util.UUID;

public record InstalledSoftwareResponse(
        UUID id,
        UUID equipmentId,
        String name,
        String version,
        Instant createdAt,
        Instant updatedAt
) {
    public static InstalledSoftwareResponse from(InstalledSoftware installedSoftware) {
        return new InstalledSoftwareResponse(
                installedSoftware.id().value(),
                installedSoftware.equipmentId().value(),
                installedSoftware.name().value(),
                installedSoftware.version().value(),
                installedSoftware.createdAt().value(),
                installedSoftware.updatedAt().value()
        );
    }
}
