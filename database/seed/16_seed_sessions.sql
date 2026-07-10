-- Generates concrete sessions from the base schedules for the demo week
-- (today, 2026-07-10, through 2026-07-15), mirroring what the "generate
-- sessions" application use case produces for a date range. Only dates that
-- match a base schedule's week_day produce rows (weekends are included for
-- completeness but currently yield none, since no base schedule targets
-- them).
--
-- "Today" (2026-07-10) sessions are given a fixed, deterministic status so
-- the dashboards look populated regardless of the machine's real wall-clock
-- time: morning slots (ending by noon) are FINISHED, the slot spanning noon
-- is IN_PROGRESS, and anything later is SCHEDULED. All other dates are left
-- SCHEDULED, as they would be before the class actually happens.
INSERT INTO sessions (
    id,
    base_schedule_id,
    academic_period_id,
    teacher_id,
    subject_id,
    laboratory_id,
    date,
    start_time,
    end_time,
    registered_student_count,
    attended_student_count,
    status,
    teacher_attendance,
    created_at,
    updated_at
)
SELECT
    gen_random_uuid(),
    bs.id,
    bs.academic_period_id,
    bs.teacher_id,
    bs.subject_id,
    bs.laboratory_id,
    d.session_date,
    bs.start_time,
    bs.end_time,
    bs.registered_student_count,
    CASE
        WHEN d.session_date = DATE '2026-07-10' AND bs.end_time <= TIME '12:00'
            THEN GREATEST(bs.registered_student_count - 2, 0)
        WHEN d.session_date = DATE '2026-07-10' AND bs.start_time <= TIME '12:00' AND bs.end_time > TIME '12:00'
            THEN GREATEST(bs.registered_student_count - 3, 0)
        ELSE 0
    END,
    CASE
        WHEN d.session_date = DATE '2026-07-10' AND bs.end_time <= TIME '12:00' THEN 'FINISHED'
        WHEN d.session_date = DATE '2026-07-10' AND bs.start_time <= TIME '12:00' AND bs.end_time > TIME '12:00' THEN 'IN_PROGRESS'
        ELSE 'SCHEDULED'
    END,
    CASE
        WHEN d.session_date = DATE '2026-07-10' AND bs.start_time <= TIME '12:00' THEN 'ARRIVED'
        ELSE 'NOT_RECORDED'
    END,
    NOW(),
    NOW()
FROM base_schedules bs
CROSS JOIN (
    VALUES
        (DATE '2026-07-10', 'FRIDAY'),
        (DATE '2026-07-11', 'SATURDAY'),
        (DATE '2026-07-13', 'MONDAY'),
        (DATE '2026-07-14', 'TUESDAY'),
        (DATE '2026-07-15', 'WEDNESDAY')
) AS d(session_date, week_day)
WHERE bs.week_day = d.week_day
ON CONFLICT DO NOTHING;
