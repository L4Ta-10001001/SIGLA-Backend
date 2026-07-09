CREATE TABLE IF NOT EXISTS installed_software (
    id            UUID PRIMARY KEY,
    equipment_id  UUID         NOT NULL,
    name          VARCHAR(100) NOT NULL,
    version       VARCHAR(50)  NOT NULL,
    created_at    TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at    TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_installed_software_equipment
        FOREIGN KEY (equipment_id)
        REFERENCES equipment (id)
        ON DELETE CASCADE
);

CREATE INDEX IF NOT EXISTS idx_installed_software_equipment_id ON installed_software (equipment_id);
