CREATE TABLE IF NOT EXISTS workstations (
    id             UUID PRIMARY KEY,
    laboratory_id  UUID        NOT NULL,
    code           VARCHAR(30) NOT NULL,
    row_number     INT         NOT NULL CHECK (row_number > 0),
    column_number  INT         NOT NULL CHECK (column_number > 0),
    status         VARCHAR(30) NOT NULL,
    created_at     TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at     TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT chk_workstations_status
        CHECK (status IN ('ACTIVE', 'INACTIVE', 'UNDER_MAINTENANCE')),
    CONSTRAINT fk_workstations_laboratory
        FOREIGN KEY (laboratory_id)
        REFERENCES laboratories (id)
        ON DELETE RESTRICT
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_workstations_code ON workstations (code);
CREATE UNIQUE INDEX IF NOT EXISTS uk_workstations_laboratory_position
    ON workstations (laboratory_id, row_number, column_number);
CREATE INDEX IF NOT EXISTS idx_workstations_laboratory_id ON workstations (laboratory_id);
