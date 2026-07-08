package com.sigla.sigla_backend.shared.application.storage;

public record ImageUpload(
        String originalFilename,
        String contentType,
        long sizeBytes,
        byte[] content) {
}
