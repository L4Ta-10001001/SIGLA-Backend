CREATE TABLE IF NOT EXISTS buildings (
    id           UUID PRIMARY KEY,
    name         VARCHAR(100) NOT NULL,
    description  VARCHAR(255),
    total_floors INT,
    created_at   TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at   TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT chk_buildings_total_floors
        CHECK (total_floors IS NULL OR total_floors > 0)
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_buildings_name ON buildings (name);
