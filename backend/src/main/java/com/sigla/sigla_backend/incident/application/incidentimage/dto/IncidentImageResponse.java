package com.sigla.sigla_backend.incident.application.incidentimage.dto;

import java.time.Instant;
import java.util.UUID;

public record IncidentImageResponse(
        UUID id,
        UUID incidentId,
        String fileName,
        String contentType,
        long sizeBytes,
        String storagePath,
        String publicUrl,
        Instant createdAt) {
}
