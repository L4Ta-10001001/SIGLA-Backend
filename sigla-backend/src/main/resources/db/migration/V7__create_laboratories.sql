CREATE TABLE IF NOT EXISTS laboratory_categories (
    id          UUID PRIMARY KEY,
    name        VARCHAR(100) NOT NULL,
    description VARCHAR(255) NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_laboratory_categories_name ON laboratory_categories (name);

CREATE TABLE IF NOT EXISTS laboratories (
    id          UUID PRIMARY KEY,
    faculty_id  UUID         NOT NULL,
    category_id UUID         NOT NULL,
    code        VARCHAR(20)  NOT NULL,
    name        VARCHAR(100) NOT NULL,
    capacity    INT          NOT NULL CHECK (capacity > 0),
    status      VARCHAR(20)  NOT NULL,
    created_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at  TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT chk_laboratories_status
        CHECK (status IN ('ACTIVE', 'UNDER_MAINTENANCE', 'CLOSED')),
    CONSTRAINT fk_laboratories_faculty
        FOREIGN KEY (faculty_id)
        REFERENCES faculties (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_laboratories_category
        FOREIGN KEY (category_id)
        REFERENCES laboratory_categories (id)
        ON DELETE RESTRICT
);

CREATE UNIQUE INDEX IF NOT EXISTS uk_laboratories_code ON laboratories (code);
CREATE INDEX IF NOT EXISTS idx_laboratories_faculty_id ON laboratories (faculty_id);
CREATE INDEX IF NOT EXISTS idx_laboratories_category_id ON laboratories (category_id);
