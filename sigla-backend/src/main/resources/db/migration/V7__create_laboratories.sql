CREATE TABLE IF NOT EXISTS laboratories (
    id          UUID PRIMARY KEY,
    faculty_id  UUID         NOT NULL,
    code        VARCHAR(20)  NOT NULL,
    name        VARCHAR(100) NOT NULL,
    type        VARCHAR(50)  NOT NULL,
    capacity    INT          NOT NULL CHECK (capacity > 0),
    status      VARCHAR(20)  NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT chk_laboratories_type
        CHECK (type IN ('COMPUTING', 'NETWORKS', 'INDUSTRIAL', 'THEORETICAL', 'OTHER')),
    CONSTRAINT chk_laboratories_status
        CHECK (status IN ('ACTIVE', 'UNDER_MAINTENANCE', 'CLOSED')),
    CONSTRAINT fk_laboratories_faculty
        FOREIGN KEY (faculty_id)
        REFERENCES faculties (id)
        ON DELETE RESTRICT
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_laboratories_code ON laboratories (code);
CREATE INDEX IF NOT EXISTS idx_laboratories_faculty_id ON laboratories (faculty_id);
