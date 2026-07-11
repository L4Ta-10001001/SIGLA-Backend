package com.sigla.sigla_backend.laboratory.application.image.dto;

import java.time.Instant;
import java.util.UUID;

public record LaboratoryImageResponse(
        UUID id,
        UUID laboratoryId,
        String fileName,
        String contentType,
        long sizeBytes,
        String storagePath,
        String publicUrl,
        Instant createdAt,
        boolean isCover) {
}
