package com.sigla.sigla_backend.auth.application.userimage.dto;

import java.time.Instant;
import java.util.UUID;

public record UserImageResponse(
        UUID id,
        UUID userId,
        String fileName,
        String contentType,
        long sizeBytes,
        String storagePath,
        String publicUrl,
        Instant createdAt) {
}
