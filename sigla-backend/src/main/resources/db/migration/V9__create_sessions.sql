CREATE TABLE sessions (
    id UUID PRIMARY KEY,
    base_schedule_id UUID,
    academic_period_id UUID NOT NULL,
    teacher_id UUID NOT NULL,
    subject_id UUID NOT NULL,
    laboratory_id UUID NOT NULL,
    date DATE NOT NULL,
    start_time TIME NOT NULL,
    end_time TIME NOT NULL,
    registered_student_count INTEGER NOT NULL,
    attended_student_count INTEGER NOT NULL,
    status VARCHAR(20) NOT NULL,
    teacher_attendance VARCHAR(20) NOT NULL,
    created_at TIMESTAMP WITH TIME ZONE NOT NULL,
    updated_at TIMESTAMP WITH TIME ZONE NOT NULL,
    CONSTRAINT fk_sessions_base_schedule
        FOREIGN KEY (base_schedule_id)
        REFERENCES base_schedules (id)
        ON DELETE SET NULL,
    CONSTRAINT fk_sessions_academic_period
        FOREIGN KEY (academic_period_id)
        REFERENCES academic_periods (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_sessions_teacher
        FOREIGN KEY (teacher_id)
        REFERENCES users (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_sessions_subject
        FOREIGN KEY (subject_id)
        REFERENCES subjects (id)
        ON DELETE RESTRICT,
    CONSTRAINT fk_sessions_laboratory
        FOREIGN KEY (laboratory_id)
        REFERENCES laboratories (id)
        ON DELETE RESTRICT,
    CONSTRAINT chk_sessions_time_range
        CHECK (end_time > start_time),
    CONSTRAINT chk_sessions_registered_student_count
        CHECK (registered_student_count >= 0),
    CONSTRAINT chk_sessions_attended_student_count
        CHECK (attended_student_count >= 0),
    CONSTRAINT chk_sessions_status
        CHECK (status IN ('SCHEDULED', 'IN_PROGRESS', 'FINISHED', 'CANCELLED')),
    CONSTRAINT chk_sessions_teacher_attendance
        CHECK (teacher_attendance IN ('ARRIVED', 'LATE', 'ABSENT', 'NOT_RECORDED'))
);

CREATE INDEX idx_sessions_base_schedule_id
    ON sessions (base_schedule_id);

CREATE INDEX idx_sessions_academic_period_id
    ON sessions (academic_period_id);

CREATE INDEX idx_sessions_teacher_id
    ON sessions (teacher_id);

CREATE INDEX idx_sessions_subject_id
    ON sessions (subject_id);

CREATE INDEX idx_sessions_laboratory_id
    ON sessions (laboratory_id);

CREATE INDEX idx_sessions_date
    ON sessions (date);

CREATE INDEX idx_sessions_laboratory_conflict
    ON sessions (laboratory_id, date, start_time, end_time);

CREATE INDEX idx_sessions_teacher_conflict
    ON sessions (teacher_id, date, start_time, end_time);

CREATE UNIQUE INDEX uq_sessions_base_schedule_date
    ON sessions (base_schedule_id, date)
    WHERE base_schedule_id IS NOT NULL;
