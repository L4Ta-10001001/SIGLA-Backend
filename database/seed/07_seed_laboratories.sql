INSERT INTO laboratories (id, code, name, type, capacity, status, created_at, updated_at) VALUES
    ('70000000-0000-0000-0000-000000000001', 'LAB-SI-101', 'Laboratorio de Sistemas 101', 'COMPUTING', 30, 'ACTIVE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000002', 'LAB-SI-102', 'Laboratorio de Sistemas 102', 'COMPUTING', 28, 'ACTIVE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000003', 'LAB-SI-201', 'Laboratorio de Desarrollo Web', 'COMPUTING', 32, 'ACTIVE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000004', 'LAB-SI-202', 'Laboratorio de Bases de Datos', 'COMPUTING', 30, 'ACTIVE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000005', 'LAB-NET-101', 'Laboratorio de Redes 101', 'NETWORKS', 24, 'ACTIVE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000006', 'LAB-NET-102', 'Laboratorio de Redes 102', 'NETWORKS', 24, 'UNDER_MAINTENANCE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000007', 'LAB-AI-301', 'Laboratorio de Inteligencia Artificial', 'COMPUTING', 25, 'ACTIVE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000008', 'LAB-CLOUD-302', 'Laboratorio de Computacion en la Nube', 'COMPUTING', 26, 'ACTIVE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000009', 'AULA-TIC-401', 'Aula Teorica TIC 401', 'THEORETICAL', 40, 'ACTIVE', NOW(), NOW()),
    ('70000000-0000-0000-0000-000000000010', 'LAB-IND-101', 'Laboratorio Industrial 101', 'INDUSTRIAL', 20, 'CLOSED', NOW(), NOW())
ON CONFLICT DO NOTHING;
