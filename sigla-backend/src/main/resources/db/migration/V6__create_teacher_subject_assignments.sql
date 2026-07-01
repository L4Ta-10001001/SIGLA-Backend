CREATE TABLE teacher_subject_assignments (
    id UUID PRIMARY KEY,
    teacher_id UUID NOT NULL,
    subject_id UUID NOT NULL,
    status VARCHAR(20) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_teacher_subject_assignments_teacher
        FOREIGN KEY (teacher_id)
        REFERENCES users (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_teacher_subject_assignments_subject
        FOREIGN KEY (subject_id)
        REFERENCES subjects (id)
        ON DELETE RESTRICT,
    CONSTRAINT chk_teacher_subject_assignments_status
        CHECK (status IN ('ACTIVE', 'INACTIVE'))
);

CREATE UNIQUE INDEX uk_teacher_subject_assignments_teacher_subject
    ON teacher_subject_assignments (teacher_id, subject_id);

CREATE INDEX idx_teacher_subject_assignments_teacher_id
    ON teacher_subject_assignments (teacher_id);

CREATE INDEX idx_teacher_subject_assignments_subject_id
    ON teacher_subject_assignments (subject_id);
