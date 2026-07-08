package com.sigla.sigla_backend.shared.domain.media;

import java.util.Map;
import java.util.Set;

import com.sigla.sigla_backend.shared.application.storage.ImageUpload;

public final class ImageFileValidator {

    public static final long MAX_SIZE_BYTES = 5 * 1024 * 1024;

    private static final Set<String> ALLOWED_CONTENT_TYPES = Set.of(
            "image/jpeg",
            "image/png",
            "image/webp");

    private static final Map<String, String> EXTENSIONS_BY_CONTENT_TYPE = Map.of(
            "image/jpeg", "jpg",
            "image/png", "png",
            "image/webp", "webp");

    private ImageFileValidator() {
    }

    public static void validate(ImageUpload imageUpload) {
        if (imageUpload == null || imageUpload.content() == null || imageUpload.content().length == 0) {
            throw new ImageValidationException("La imagen es obligatoria");
        }

        if (imageUpload.sizeBytes() > MAX_SIZE_BYTES) {
            throw new ImageValidationException("La imagen supera el tamano maximo permitido de 5 MB");
        }

        if (!ALLOWED_CONTENT_TYPES.contains(imageUpload.contentType())) {
            throw new ImageValidationException("El formato de imagen no esta permitido");
        }
    }

    public static String extensionFor(String contentType) {
        return EXTENSIONS_BY_CONTENT_TYPE.getOrDefault(contentType, "bin");
    }
}
