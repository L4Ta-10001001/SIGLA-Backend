INSERT INTO laboratories (id, faculty_id, code, name, type, capacity, status, created_at, updated_at)
SELECT source.id, faculties.id, source.code, source.name, source.type, source.capacity, source.status, NOW(), NOW()
FROM (
    VALUES
        ('70000000-0000-0000-0000-000000000001'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-SI-101', 'Laboratorio de Sistemas 101', 'COMPUTING', 30, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000002'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-SI-102', 'Laboratorio de Sistemas 102', 'COMPUTING', 28, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000003'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-SI-201', 'Laboratorio de Desarrollo Web', 'COMPUTING', 32, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000004'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-SI-202', 'Laboratorio de Bases de Datos', 'COMPUTING', 30, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000005'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-NET-101', 'Laboratorio de Redes 101', 'NETWORKS', 24, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000006'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-NET-102', 'Laboratorio de Redes 102', 'NETWORKS', 24, 'UNDER_MAINTENANCE'),
        ('70000000-0000-0000-0000-000000000007'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-AI-301', 'Laboratorio de Inteligencia Artificial', 'COMPUTING', 25, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000008'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-CLOUD-302', 'Laboratorio de Computacion en la Nube', 'COMPUTING', 26, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000009'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'AULA-TIC-401', 'Aula Teorica TIC 401', 'THEORETICAL', 40, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000010'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'LAB-IND-101', 'Laboratorio Industrial 101', 'INDUSTRIAL', 20, 'CLOSED')
) AS source(id, faculty_name, code, name, type, capacity, status)
INNER JOIN faculties ON LOWER(faculties.name) = LOWER(source.faculty_name)
ON CONFLICT DO NOTHING;
