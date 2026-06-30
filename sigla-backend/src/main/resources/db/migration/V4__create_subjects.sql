CREATE TABLE subjects (
    id UUID PRIMARY KEY,
    academic_program_id UUID NOT NULL,
    name VARCHAR(150) NOT NULL,
    semester INTEGER NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_subjects_academic_program
        FOREIGN KEY (academic_program_id)
        REFERENCES academic_programs (id)
        ON DELETE RESTRICT,
    CONSTRAINT chk_subjects_semester
        CHECK (semester BETWEEN 1 AND 12)
);

CREATE INDEX idx_subjects_academic_program_id
    ON subjects (academic_program_id);

CREATE UNIQUE INDEX uk_subjects_academic_program_name_lower
    ON subjects (academic_program_id, LOWER(name));
