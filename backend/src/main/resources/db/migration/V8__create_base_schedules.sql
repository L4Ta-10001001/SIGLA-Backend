CREATE TABLE base_schedules (
    id UUID PRIMARY KEY,
    academic_period_id UUID NOT NULL,
    teacher_id UUID NOT NULL,
    subject_id UUID NOT NULL,
    laboratory_id UUID NOT NULL,
    week_day VARCHAR(20) NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    registered_student_count INTEGER NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_base_schedules_academic_period
        FOREIGN KEY (academic_period_id)
        REFERENCES academic_periods (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_base_schedules_teacher
        FOREIGN KEY (teacher_id)
        REFERENCES users (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_base_schedules_subject
        FOREIGN KEY (subject_id)
        REFERENCES subjects (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_base_schedules_laboratory
        FOREIGN KEY (laboratory_id)
        REFERENCES laboratories (id)
        ON DELETE RESTRICT,
    CONSTRAINT chk_base_schedules_week_day
        CHECK (week_day IN ('MONDAY', 'TUESDAY', 'WEDNESDAY', 'THURSDAY', 'FRIDAY', 'SATURDAY')),
    CONSTRAINT chk_base_schedules_time_range
        CHECK (end_time > start_time),
    CONSTRAINT chk_base_schedules_registered_student_count
        CHECK (registered_student_count >= 0)
);

CREATE INDEX idx_base_schedules_academic_period_id
    ON base_schedules (academic_period_id);

CREATE INDEX idx_base_schedules_teacher_id
    ON base_schedules (teacher_id);

CREATE INDEX idx_base_schedules_subject_id
    ON base_schedules (subject_id);

CREATE INDEX idx_base_schedules_laboratory_id
    ON base_schedules (laboratory_id);

CREATE INDEX idx_base_schedules_laboratory_conflict
    ON base_schedules (academic_period_id, laboratory_id, week_day, start_time, end_time);

CREATE INDEX idx_base_schedules_teacher_conflict
    ON base_schedules (academic_period_id, teacher_id, week_day, start_time, end_time);
