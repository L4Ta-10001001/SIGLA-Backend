INSERT INTO base_schedules (
    id,
    academic_period_id,
    teacher_id,
    subject_id,
    laboratory_id,
    week_day,
    start_time,
    end_time,
    registered_student_count,
    created_at,
    updated_at
)
SELECT
    source.id,
    academic_periods.id,
    users.id,
    subjects.id,
    laboratories.id,
    source.week_day,
    source.start_time,
    source.end_time,
    source.registered_student_count,
    NOW(),
    NOW()
FROM (
    VALUES
        ('80000000-0000-0000-0000-000000000001'::UUID, 'Periodo Academico 2026-2026', 'carlos.mendoza@sigla.edu.ec', 'Fundamentos de Matematica', 'LAB-SI-101', 'MONDAY', '07:00'::TIME, '09:00'::TIME, 32),
        ('80000000-0000-0000-0000-000000000002'::UUID, 'Periodo Academico 2026-2026', 'maria.torres@sigla.edu.ec', 'Programacion I', 'LAB-SI-102', 'MONDAY', '07:00'::TIME, '09:00'::TIME, 30),
        ('80000000-0000-0000-0000-000000000003'::UUID, 'Periodo Academico 2026-2026', 'jose.andrade@sigla.edu.ec', 'Fundamentos de Sistemas de Informacion', 'AULA-TIC-401', 'MONDAY', '09:00'::TIME, '11:00'::TIME, 35),
        ('80000000-0000-0000-0000-000000000004'::UUID, 'Periodo Academico 2026-2026', 'ana.paredes@sigla.edu.ec', 'Bases de Datos I', 'LAB-SI-202', 'MONDAY', '11:00'::TIME, '13:00'::TIME, 28),
        ('80000000-0000-0000-0000-000000000005'::UUID, 'Periodo Academico 2026-2026', 'luis.cevallos@sigla.edu.ec', 'Arquitectura de Computadores', 'LAB-SI-201', 'TUESDAY', '07:00'::TIME, '09:00'::TIME, 26),
        ('80000000-0000-0000-0000-000000000006'::UUID, 'Periodo Academico 2026-2026', 'gabriela.vargas@sigla.edu.ec', 'Ingenieria de Software I', 'AULA-TIC-401', 'TUESDAY', '09:00'::TIME, '11:00'::TIME, 34),
        ('80000000-0000-0000-0000-000000000007'::UUID, 'Periodo Academico 2026-2026', 'diego.morales@sigla.edu.ec', 'Redes de Computadores I', 'LAB-NET-101', 'TUESDAY', '11:00'::TIME, '13:00'::TIME, 24),
        ('80000000-0000-0000-0000-000000000008'::UUID, 'Periodo Academico 2026-2026', 'maria.torres@sigla.edu.ec', 'Programacion II', 'LAB-SI-101', 'WEDNESDAY', '07:00'::TIME, '09:00'::TIME, 29),
        ('80000000-0000-0000-0000-000000000009'::UUID, 'Periodo Academico 2026-2026', 'carlos.mendoza@sigla.edu.ec', 'Analisis I', 'AULA-TIC-401', 'WEDNESDAY', '09:00'::TIME, '11:00'::TIME, 36),
        ('80000000-0000-0000-0000-000000000010'::UUID, 'Periodo Academico 2026-2026', 'ana.paredes@sigla.edu.ec', 'Bases de Datos II', 'LAB-SI-202', 'WEDNESDAY', '11:00'::TIME, '13:00'::TIME, 27),
        ('80000000-0000-0000-0000-000000000011'::UUID, 'Periodo Academico 2026-2026', 'gabriela.vargas@sigla.edu.ec', 'Desarrollo Web', 'LAB-SI-201', 'THURSDAY', '07:00'::TIME, '09:00'::TIME, 25),
        ('80000000-0000-0000-0000-000000000012'::UUID, 'Periodo Academico 2026-2026', 'jose.andrade@sigla.edu.ec', 'Analisis y Diseno de Sistemas', 'AULA-TIC-401', 'THURSDAY', '09:00'::TIME, '11:00'::TIME, 33),
        ('80000000-0000-0000-0000-000000000013'::UUID, 'Periodo Academico 2026-2026', 'diego.morales@sigla.edu.ec', 'Redes de Computadores II', 'LAB-NET-101', 'THURSDAY', '11:00'::TIME, '13:00'::TIME, 23),
        ('80000000-0000-0000-0000-000000000014'::UUID, 'Periodo Academico 2026-2026', 'patricia.reyes@sigla.edu.ec', 'Inteligencia Artificial', 'LAB-AI-301', 'FRIDAY', '07:00'::TIME, '09:00'::TIME, 22),
        ('80000000-0000-0000-0000-000000000015'::UUID, 'Periodo Academico 2026-2026', 'luis.cevallos@sigla.edu.ec', 'Computacion en la Nube', 'LAB-CLOUD-302', 'FRIDAY', '09:00'::TIME, '11:00'::TIME, 24),
        ('80000000-0000-0000-0000-000000000016'::UUID, 'Periodo Academico 2026-2026', 'patricia.reyes@sigla.edu.ec', 'Mineria de Datos', 'LAB-AI-301', 'FRIDAY', '11:00'::TIME, '13:00'::TIME, 22),
        -- Afternoon block: fills out the day so the public/admin dashboards
        -- have a wider spread of schedules and demo sessions to display.
        ('80000000-0000-0000-0000-000000000017'::UUID, 'Periodo Academico 2026-2026', 'carlos.mendoza@sigla.edu.ec', 'Analisis II', 'LAB-SI-101', 'MONDAY', '14:00'::TIME, '16:00'::TIME, 27),
        ('80000000-0000-0000-0000-000000000018'::UUID, 'Periodo Academico 2026-2026', 'maria.torres@sigla.edu.ec', 'Estructuras de Datos', 'LAB-SI-102', 'MONDAY', '16:00'::TIME, '18:00'::TIME, 26),
        ('80000000-0000-0000-0000-000000000019'::UUID, 'Periodo Academico 2026-2026', 'jose.andrade@sigla.edu.ec', 'Gestion de Proyectos de TI', 'AULA-TIC-401', 'TUESDAY', '14:00'::TIME, '16:00'::TIME, 31),
        ('80000000-0000-0000-0000-000000000020'::UUID, 'Periodo Academico 2026-2026', 'ana.paredes@sigla.edu.ec', 'Inteligencia de Negocios', 'LAB-SI-202', 'TUESDAY', '16:00'::TIME, '18:00'::TIME, 25),
        ('80000000-0000-0000-0000-000000000021'::UUID, 'Periodo Academico 2026-2026', 'luis.cevallos@sigla.edu.ec', 'Sistemas Operativos', 'LAB-SI-201', 'WEDNESDAY', '14:00'::TIME, '16:00'::TIME, 24),
        ('80000000-0000-0000-0000-000000000022'::UUID, 'Periodo Academico 2026-2026', 'gabriela.vargas@sigla.edu.ec', 'Ingenieria de Software II', 'AULA-TIC-401', 'WEDNESDAY', '16:00'::TIME, '18:00'::TIME, 30),
        ('80000000-0000-0000-0000-000000000023'::UUID, 'Periodo Academico 2026-2026', 'diego.morales@sigla.edu.ec', 'Seguridad Informatica', 'LAB-NET-101', 'THURSDAY', '14:00'::TIME, '16:00'::TIME, 22),
        ('80000000-0000-0000-0000-000000000024'::UUID, 'Periodo Academico 2026-2026', 'patricia.reyes@sigla.edu.ec', 'Auditoria Informatica', 'LAB-AI-301', 'THURSDAY', '16:00'::TIME, '18:00'::TIME, 20)
) AS source(id, academic_period_name, teacher_email, subject_name, laboratory_code, week_day, start_time, end_time, registered_student_count)
INNER JOIN academic_periods ON LOWER(academic_periods.name) = LOWER(source.academic_period_name)
INNER JOIN users ON LOWER(users.email) = LOWER(source.teacher_email)
INNER JOIN subjects ON LOWER(subjects.name) = LOWER(source.subject_name)
INNER JOIN laboratories ON LOWER(laboratories.code) = LOWER(source.laboratory_code)
INNER JOIN teacher_subject_assignments
    ON teacher_subject_assignments.teacher_id = users.id
    AND teacher_subject_assignments.subject_id = subjects.id
    AND teacher_subject_assignments.status = 'ACTIVE'
WHERE academic_periods.status = 'ACTIVE'
  AND users.role = 'TEACHER'
  AND users.enabled = TRUE
  AND laboratories.status = 'ACTIVE'
ON CONFLICT DO NOTHING;
