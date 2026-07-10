ALTER TABLE incidents
    ADD COLUMN institutional_email VARCHAR(160),
    ADD COLUMN report_kind VARCHAR(20) NOT NULL DEFAULT 'INCIDENT';

ALTER TABLE incidents
    ADD CONSTRAINT chk_incidents_report_kind
        CHECK (report_kind IN ('INCIDENT', 'REQUEST'));
