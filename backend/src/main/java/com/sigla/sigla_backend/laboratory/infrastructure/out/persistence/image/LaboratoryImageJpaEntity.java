package com.sigla.sigla_backend.laboratory.infrastructure.out.persistence.image;

import java.time.Instant;
import java.util.UUID;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "laboratory_images")
public class LaboratoryImageJpaEntity {

    @Id
    private UUID id;

    @Column(name = "laboratory_id", nullable = false)
    private UUID laboratoryId;

    @Column(name = "file_name", nullable = false)
    private String fileName;

    @Column(name = "content_type", nullable = false)
    private String contentType;

    @Column(name = "size_bytes", nullable = false)
    private long sizeBytes;

    @Column(name = "storage_path", nullable = false)
    private String storagePath;

    @Column(name = "public_url", nullable = false)
    private String publicUrl;

    @Column(name = "created_at", nullable = false)
    private Instant createdAt;

    @Column(name = "is_cover", nullable = false)
    private boolean cover;

    protected LaboratoryImageJpaEntity() {
    }

    public LaboratoryImageJpaEntity(UUID id, UUID laboratoryId, String fileName, String contentType, long sizeBytes,
                                    String storagePath, String publicUrl, Instant createdAt, boolean cover) {
        this.id = id;
        this.laboratoryId = laboratoryId;
        this.fileName = fileName;
        this.contentType = contentType;
        this.sizeBytes = sizeBytes;
        this.storagePath = storagePath;
        this.publicUrl = publicUrl;
        this.createdAt = createdAt;
        this.cover = cover;
    }

    public UUID getId() { return id; }
    public UUID getLaboratoryId() { return laboratoryId; }
    public String getFileName() { return fileName; }
    public String getContentType() { return contentType; }
    public long getSizeBytes() { return sizeBytes; }
    public String getStoragePath() { return storagePath; }
    public String getPublicUrl() { return publicUrl; }
    public Instant getCreatedAt() { return createdAt; }
    public boolean isCover() { return cover; }
    public void setCover(boolean cover) { this.cover = cover; }
}
