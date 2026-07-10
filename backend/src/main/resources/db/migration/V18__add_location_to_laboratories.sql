ALTER TABLE laboratories
    ADD COLUMN building_id UUID,
    ADD COLUMN floor INT,
    ADD COLUMN location_description VARCHAR(300);

ALTER TABLE laboratories
    ADD CONSTRAINT fk_laboratories_building
        FOREIGN KEY (building_id)
        REFERENCES buildings (id)
        ON DELETE RESTRICT;

ALTER TABLE laboratories
    ADD CONSTRAINT chk_laboratories_floor
        CHECK (floor IS NULL OR floor > 0);

CREATE INDEX IF NOT EXISTS idx_laboratories_building_id ON laboratories (building_id);
