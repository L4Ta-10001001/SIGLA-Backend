package com.sigla.sigla_backend.shared.infrastructure.in.web;

import java.io.IOException;

import org.springframework.web.multipart.MultipartFile;

import com.sigla.sigla_backend.shared.application.storage.ImageUpload;
import com.sigla.sigla_backend.shared.domain.media.ImageValidationException;

public final class MultipartImageMapper {

    private MultipartImageMapper() {
    }

    public static ImageUpload toImageUpload(MultipartFile file) {
        if (file == null || file.isEmpty()) {
            throw new ImageValidationException("La imagen es obligatoria");
        }

        try {
            return new ImageUpload(
                    file.getOriginalFilename(),
                    file.getContentType(),
                    file.getSize(),
                    file.getBytes());
        } catch (IOException exception) {
            throw new ImageValidationException("No se pudo leer la imagen enviada");
        }
    }
}
