CREATE TABLE user_images (
    id UUID PRIMARY KEY,
    user_id UUID NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(100) NOT NULL,
    size_bytes BIGINT NOT NULL,
    storage_path VARCHAR(500) NOT NULL,
    public_url VARCHAR(1000) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_user_images_user
        FOREIGN KEY (user_id)
        REFERENCES users(id)
        ON DELETE CASCADE,
    CONSTRAINT uq_user_images_user
        UNIQUE (user_id),
    CONSTRAINT chk_user_images_size
        CHECK (size_bytes > 0 AND size_bytes <= 5242880),
    CONSTRAINT chk_user_images_content_type
        CHECK (content_type IN ('image/jpeg', 'image/png', 'image/webp'))
);

CREATE TABLE laboratory_images (
    id UUID PRIMARY KEY,
    laboratory_id UUID NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(100) NOT NULL,
    size_bytes BIGINT NOT NULL,
    storage_path VARCHAR(500) NOT NULL,
    public_url VARCHAR(1000) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_laboratory_images_laboratory
        FOREIGN KEY (laboratory_id)
        REFERENCES laboratories(id)
        ON DELETE CASCADE,
    CONSTRAINT chk_laboratory_images_size
        CHECK (size_bytes > 0 AND size_bytes <= 5242880),
    CONSTRAINT chk_laboratory_images_content_type
        CHECK (content_type IN ('image/jpeg', 'image/png', 'image/webp'))
);

CREATE INDEX idx_laboratory_images_laboratory_id
    ON laboratory_images(laboratory_id);

CREATE TABLE incident_images (
    id UUID PRIMARY KEY,
    incident_id UUID NOT NULL,
    file_name VARCHAR(255) NOT NULL,
    content_type VARCHAR(100) NOT NULL,
    size_bytes BIGINT NOT NULL,
    storage_path VARCHAR(500) NOT NULL,
    public_url VARCHAR(1000) NOT NULL,
    created_at TIMESTAMP NOT NULL,
    CONSTRAINT fk_incident_images_incident
        FOREIGN KEY (incident_id)
        REFERENCES incidents(id)
        ON DELETE CASCADE,
    CONSTRAINT chk_incident_images_size
        CHECK (size_bytes > 0 AND size_bytes <= 5242880),
    CONSTRAINT chk_incident_images_content_type
        CHECK (content_type IN ('image/jpeg', 'image/png', 'image/webp'))
);

CREATE INDEX idx_incident_images_incident_id
    ON incident_images(incident_id);
