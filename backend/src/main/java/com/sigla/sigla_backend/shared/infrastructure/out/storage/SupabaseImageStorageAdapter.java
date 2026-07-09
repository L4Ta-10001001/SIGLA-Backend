package com.sigla.sigla_backend.shared.infrastructure.out.storage;

import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestClient;
import org.springframework.web.util.UriComponentsBuilder;

import com.sigla.sigla_backend.shared.application.storage.ImageStoragePort;
import com.sigla.sigla_backend.shared.application.storage.ImageUpload;
import com.sigla.sigla_backend.shared.application.storage.StoredImage;
import com.sigla.sigla_backend.shared.domain.media.ImageFileValidator;
import com.sigla.sigla_backend.shared.domain.media.ImageStorageException;

@Component
public class SupabaseImageStorageAdapter implements ImageStoragePort {

    private final RestClient restClient;
    private final String supabaseUrl;
    private final String serviceRoleKey;
    private final String bucket;

    public SupabaseImageStorageAdapter(
            RestClient.Builder restClientBuilder,
            @Value("${sigla.storage.supabase.url:}") String supabaseUrl,
            @Value("${sigla.storage.supabase.service-role-key:}") String serviceRoleKey,
            @Value("${sigla.storage.supabase.bucket:sigla-images}") String bucket) {
        this.restClient = restClientBuilder.build();
        this.supabaseUrl = supabaseUrl;
        this.serviceRoleKey = serviceRoleKey;
        this.bucket = bucket;
    }

    @Override
    public StoredImage upload(String ownerFolder, ImageUpload imageUpload) {
        ImageFileValidator.validate(imageUpload);
        ensureConfigured();

        var fileName = UUID.randomUUID() + "." + ImageFileValidator.extensionFor(imageUpload.contentType());
        var storagePath = ownerFolder + "/" + fileName;
        var uploadUrl = supabaseUrl + "/storage/v1/object/" + bucket + "/" + storagePath;

        try {
            restClient.post()
                    .uri(uploadUrl)
                    .header("apikey", serviceRoleKey)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + serviceRoleKey)
                    .header("x-upsert", "true")
                    .contentType(MediaType.parseMediaType(imageUpload.contentType()))
                    .body(imageUpload.content())
                    .retrieve()
                    .toBodilessEntity();

            return new StoredImage(
                    fileName,
                    imageUpload.contentType(),
                    imageUpload.sizeBytes(),
                    storagePath,
                    publicUrl(storagePath));
        } catch (RuntimeException exception) {
            throw new ImageStorageException("No se pudo cargar la imagen en Supabase", exception);
        }
    }

    @Override
    public void delete(String storagePath) {
        if (storagePath == null || storagePath.isBlank()) {
            return;
        }

        ensureConfigured();

        try {
            restClient.post()
                    .uri(supabaseUrl + "/storage/v1/object/" + bucket + "/remove")
                    .header("apikey", serviceRoleKey)
                    .header(HttpHeaders.AUTHORIZATION, "Bearer " + serviceRoleKey)
                    .contentType(MediaType.APPLICATION_JSON)
                    .body(Map.of("prefixes", List.of(storagePath)))
                    .retrieve()
                    .toBodilessEntity();
        } catch (RuntimeException exception) {
            throw new ImageStorageException("No se pudo eliminar la imagen de Supabase", exception);
        }
    }

    private void ensureConfigured() {
        if (supabaseUrl == null || supabaseUrl.isBlank() || serviceRoleKey == null || serviceRoleKey.isBlank()) {
            throw new ImageStorageException("La configuracion de Supabase Storage es obligatoria para cargar imagenes");
        }
    }

    private String publicUrl(String storagePath) {
        return UriComponentsBuilder
                .fromUriString(supabaseUrl)
                .pathSegment("storage", "v1", "object", "public", bucket)
                .path("/")
                .path(storagePath)
                .build()
                .toUriString();
    }
}
