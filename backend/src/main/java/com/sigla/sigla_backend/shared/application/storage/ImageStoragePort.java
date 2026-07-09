package com.sigla.sigla_backend.shared.application.storage;

public interface ImageStoragePort {

    StoredImage upload(String ownerFolder, ImageUpload imageUpload);

    void delete(String storagePath);
}
