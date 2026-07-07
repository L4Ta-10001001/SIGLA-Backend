INSERT INTO laboratory_categories (id, name, description, created_at, updated_at)
VALUES
    ('71000000-0000-0000-0000-000000000001'::UUID, 'Computacion', 'Laboratorios orientados a practicas con equipos de computo, desarrollo de software y servicios digitales.', NOW(), NOW()),
    ('71000000-0000-0000-0000-000000000002'::UUID, 'Redes y Telecomunicaciones', 'Laboratorios orientados a practicas de redes, conectividad e infraestructura de comunicaciones.', NOW(), NOW()),
    ('71000000-0000-0000-0000-000000000003'::UUID, 'Industrial', 'Laboratorios orientados a practicas tecnicas, maquinaria, ensayos o procesos industriales.', NOW(), NOW()),
    ('71000000-0000-0000-0000-000000000004'::UUID, 'Teorico', 'Espacios academicos destinados a actividades teoricas o demostrativas.', NOW(), NOW()),
    ('71000000-0000-0000-0000-000000000005'::UUID, 'Salud', 'Laboratorios o espacios especializados para practicas de ciencias de la salud.', NOW(), NOW()),
    ('71000000-0000-0000-0000-000000000006'::UUID, 'Quimica y Biologia', 'Laboratorios especializados para practicas quimicas, biologicas o experimentales.', NOW(), NOW()),
    ('71000000-0000-0000-0000-000000000007'::UUID, 'Otro', 'Categoria general para laboratorios que no encajan en una clasificacion especifica.', NOW(), NOW())
ON CONFLICT DO NOTHING;

INSERT INTO laboratories (id, faculty_id, category_id, code, name, capacity, status, created_at, updated_at)
SELECT source.id, faculties.id, laboratory_categories.id, source.code, source.name, source.capacity, source.status, NOW(), NOW()
FROM (
    VALUES
        ('70000000-0000-0000-0000-000000000001'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Computacion', 'LAB-SI-101', 'Laboratorio de Sistemas 101', 30, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000002'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Computacion', 'LAB-SI-102', 'Laboratorio de Sistemas 102', 28, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000003'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Computacion', 'LAB-SI-201', 'Laboratorio de Desarrollo Web', 32, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000004'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Computacion', 'LAB-SI-202', 'Laboratorio de Bases de Datos', 30, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000005'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Redes y Telecomunicaciones', 'LAB-NET-101', 'Laboratorio de Redes 101', 24, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000006'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Redes y Telecomunicaciones', 'LAB-NET-102', 'Laboratorio de Redes 102', 24, 'UNDER_MAINTENANCE'),
        ('70000000-0000-0000-0000-000000000007'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Computacion', 'LAB-AI-301', 'Laboratorio de Inteligencia Artificial', 25, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000008'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Computacion', 'LAB-CLOUD-302', 'Laboratorio de Computacion en la Nube', 26, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000009'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Teorico', 'AULA-TIC-401', 'Aula Teorica TIC 401', 40, 'ACTIVE'),
        ('70000000-0000-0000-0000-000000000010'::UUID, 'Facultad de Ingenieria y Ciencias Aplicadas', 'Industrial', 'LAB-IND-101', 'Laboratorio Industrial 101', 20, 'CLOSED')
) AS source(id, faculty_name, category_name, code, name, capacity, status)
INNER JOIN faculties ON LOWER(faculties.name) = LOWER(source.faculty_name)
INNER JOIN laboratory_categories ON LOWER(laboratory_categories.name) = LOWER(source.category_name)
ON CONFLICT DO NOTHING;
