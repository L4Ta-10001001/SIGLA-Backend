CREATE TABLE IF NOT EXISTS incidents (
    id              UUID PRIMARY KEY,
    laboratory_id   UUID          NOT NULL,
    equipment_id    UUID,
    workstation_id  UUID,
    type_id         UUID          NOT NULL,
    code            VARCHAR(30)   NOT NULL,
    incident_date   TIMESTAMP WITH TIME ZONE NOT NULL,
    description     VARCHAR(2000) NOT NULL,
    severity        VARCHAR(20)   NOT NULL,
    priority        VARCHAR(20)   NOT NULL,
    status          VARCHAR(20)   NOT NULL,
    solution        VARCHAR(2000),
    created_at      TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at      TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT chk_incidents_severity
        CHECK (severity IN ('MINOR', 'MAJOR', 'CRITICAL')),
    CONSTRAINT chk_incidents_priority
        CHECK (priority IN ('LOW', 'MEDIUM', 'HIGH', 'CRITICAL')),
    CONSTRAINT chk_incidents_status
        CHECK (status IN ('OPEN', 'IN_PROGRESS', 'RESOLVED', 'CLOSED')),
    CONSTRAINT fk_incidents_laboratory
        FOREIGN KEY (laboratory_id)
        REFERENCES laboratories (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_incidents_equipment
        FOREIGN KEY (equipment_id)
        REFERENCES equipment (id)
        ON DELETE SET NULL,
    CONSTRAINT fk_incidents_workstation
        FOREIGN KEY (workstation_id)
        REFERENCES workstations (id)
        ON DELETE SET NULL,
    CONSTRAINT fk_incidents_type
        FOREIGN KEY (type_id)
        REFERENCES incident_types (id)
        ON DELETE RESTRICT
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_incidents_code ON incidents (code);
CREATE INDEX IF NOT EXISTS idx_incidents_laboratory_id ON incidents (laboratory_id);
CREATE INDEX IF NOT EXISTS idx_incidents_type_id ON incidents (type_id);
