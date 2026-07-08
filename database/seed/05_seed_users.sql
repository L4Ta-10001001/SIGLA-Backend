-- Initial password for all seeded users: arquitectura2026
INSERT INTO users (id, first_name, last_name, email, password_hash, role, enabled, created_at, updated_at) VALUES
    ('50000000-0000-0000-0000-000000000001', 'Admin', 'Principal', 'admin@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'ADMIN', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000002', 'Admin', 'Academico', 'admin.academico@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'ADMIN', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000003', 'Carlos', 'Mendoza', 'carlos.mendoza@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000004', 'Maria', 'Torres', 'maria.torres@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000005', 'Jose', 'Andrade', 'jose.andrade@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000006', 'Ana', 'Paredes', 'ana.paredes@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000007', 'Luis', 'Cevallos', 'luis.cevallos@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000008', 'Gabriela', 'Vargas', 'gabriela.vargas@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000009', 'Diego', 'Morales', 'diego.morales@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000010', 'Patricia', 'Reyes', 'patricia.reyes@sigla.edu.ec', '$2a$12$YD1YkYezO5x3UYl11Vcj3uwpTl8CP1fvIRGsMazK2ttWXGUL5nuF.', 'TEACHER', TRUE, NOW(), NOW())
ON CONFLICT DO NOTHING;
