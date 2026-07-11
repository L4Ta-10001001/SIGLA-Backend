CREATE TABLE IF NOT EXISTS equipment_categories (
    id           UUID PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    description  VARCHAR(255) NOT NULL,
    supports_software BOOLEAN NOT NULL DEFAULT FALSE,
    created_at   TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at   TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_equipment_categories_name ON equipment_categories (name);

CREATE TABLE IF NOT EXISTS equipment (
    id              UUID PRIMARY KEY,
    laboratory_id   UUID         NOT NULL,
    workstation_id  UUID,
    category_id     UUID         NOT NULL,
    code            VARCHAR(30)  NOT NULL,
    name            VARCHAR(100) NOT NULL,
    status          VARCHAR(30)  NOT NULL,
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at      TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT chk_equipment_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'DAMAGED', 'UNDER_MAINTENANCE')),
    CONSTRAINT fk_equipment_laboratory
        FOREIGN KEY (laboratory_id)
        REFERENCES laboratories (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_equipment_workstation
        FOREIGN KEY (workstation_id)
        REFERENCES workstations (id)
        ON DELETE SET NULL,
    CONSTRAINT fk_equipment_category
        FOREIGN KEY (category_id)
        REFERENCES equipment_categories (id)
        ON DELETE RESTRICT
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_equipment_code ON equipment (code);
CREATE UNIQUE INDEX IF NOT EXISTS uk_equipment_workstation_id
    ON equipment (workstation_id)
    WHERE workstation_id IS NOT NULL;
CREATE INDEX IF NOT EXISTS idx_equipment_laboratory_id ON equipment (laboratory_id);
CREATE INDEX IF NOT EXISTS idx_equipment_category_id ON equipment (category_id);
