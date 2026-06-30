CREATE TABLE academic_programs (
    id UUID PRIMARY KEY,
    faculty_id UUID NOT NULL,
    name VARCHAR(150) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_academic_programs_faculty
        FOREIGN KEY (faculty_id)
        REFERENCES faculties (id)
        ON DELETE RESTRICT
);

CREATE INDEX idx_academic_programs_faculty_id ON academic_programs (faculty_id);

CREATE UNIQUE INDEX uk_academic_programs_faculty_name_lower
    ON academic_programs (faculty_id, LOWER(name));
