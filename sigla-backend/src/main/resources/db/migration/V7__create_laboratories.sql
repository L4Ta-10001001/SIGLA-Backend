CREATE TABLE IF NOT EXISTS laboratories (
    id          UUID PRIMARY KEY,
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
        CHECK (status IN ('ACTIVE', 'UNDER_MAINTENANCE', 'CLOSED'))
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_laboratories_code ON laboratories (code);
