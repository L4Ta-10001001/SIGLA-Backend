package com.sigla.sigla_backend.shared.application.storage;

public record StoredImage(
        String fileName,
        String contentType,
        long sizeBytes,
        String storagePath,
        String publicUrl) {
}
