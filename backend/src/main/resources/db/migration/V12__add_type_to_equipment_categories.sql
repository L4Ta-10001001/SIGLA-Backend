ALTER TABLE equipment_categories
    ADD COLUMN IF NOT EXISTS type VARCHAR(30) NOT NULL DEFAULT 'OTHER';

ALTER TABLE equipment_categories
    ALTER COLUMN type DROP DEFAULT;

ALTER TABLE equipment_categories
    ADD CONSTRAINT chk_equipment_categories_type
        CHECK (type IN ('COMPUTER', 'NETWORK_DEVICE', 'PERIPHERAL', 'INDUSTRIAL_MACHINERY', 'MEDICAL_DEVICE', 'OTHER'));
