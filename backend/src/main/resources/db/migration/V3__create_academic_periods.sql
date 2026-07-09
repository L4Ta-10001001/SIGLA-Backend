CREATE TABLE academic_periods (
    id UUID PRIMARY KEY,
    name VARCHAR(120) NOT NULL,
    start_date DATE NOT NULL,
    end_date DATE NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT chk_academic_periods_status CHECK (status IN ('ACTIVE', 'CLOSED')),
    CONSTRAINT chk_academic_periods_date_range CHECK (end_date >= start_date)
);

CREATE UNIQUE INDEX uk_academic_periods_name_lower
    ON academic_periods (LOWER(name));

CREATE UNIQUE INDEX uk_academic_periods_single_active
    ON academic_periods (status)
    WHERE status = 'ACTIVE';
