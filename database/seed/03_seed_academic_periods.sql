INSERT INTO academic_periods (id, name, start_date, end_date, status, created_at, updated_at) VALUES
    ('30000000-0000-0000-0000-000000000001', 'Periodo Academico 2026-2026', '2026-04-01', '2026-09-30', 'ACTIVE', NOW(), NOW())
ON CONFLICT DO NOTHING;
