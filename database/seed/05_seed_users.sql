-- Initial password for all seeded users: ChangeMe123!
INSERT INTO users (id, first_name, last_name, email, password_hash, role, enabled, created_at, updated_at) VALUES
    ('50000000-0000-0000-0000-000000000001', 'Admin', 'Principal', 'admin@sigla.edu.ec', '$2a$12$TZhiNNDI0iyFXNxpfB5XC.j2eJ6wPiRAo5Jyhio41b4oAbiHdCGF6', 'ADMIN', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000002', 'Admin', 'Academico', 'admin.academico@sigla.edu.ec', '$2a$12$7Avin57tCvMyne6eOgBYV.CE800kexQGGVSKexWUPUSmGPrOk/GRS', 'ADMIN', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000003', 'Carlos', 'Mendoza', 'carlos.mendoza@sigla.edu.ec', '$2a$12$E2TfwLomDBeoelv1Zq.9aurAWYide6QsmxgxrYwaJECJ5BBy1ejBG', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000004', 'Maria', 'Torres', 'maria.torres@sigla.edu.ec', '$2a$12$zsbHGh0QB5X4ALXFq2ltpe3AsgDSbdm50/qyciw09YY3UMrdTF86.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000005', 'Jose', 'Andrade', 'jose.andrade@sigla.edu.ec', '$2a$12$jwYW2CgnW9BMtpldveIvPOHP4LyzhstagP/WA66KdSRDmvxboIrLW', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000006', 'Ana', 'Paredes', 'ana.paredes@sigla.edu.ec', '$2a$12$L7CoAE7yy/.MPN7Rhr3eGuLJzY/b3V6SuhT5WvW4B2BabTmCRw.Bm', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000007', 'Luis', 'Cevallos', 'luis.cevallos@sigla.edu.ec', '$2a$12$1A9SSn80ShKcnG3M/by8j.NOcIQOpxO48FQT8fNBRCjSCJFzB1qp.', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000008', 'Gabriela', 'Vargas', 'gabriela.vargas@sigla.edu.ec', '$2a$12$YMJ0bvyfiSRjlZWk3fo5puJptUh8sQKvI7pingzEK1.nFO4Q7UQ7m', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000009', 'Diego', 'Morales', 'diego.morales@sigla.edu.ec', '$2a$12$3Me9fmsF8OuU1EmvDxBTGeEFKntDbpF67O3PXlrtWHjYvPAwN1m2W', 'TEACHER', TRUE, NOW(), NOW()),
    ('50000000-0000-0000-0000-000000000010', 'Patricia', 'Reyes', 'patricia.reyes@sigla.edu.ec', '$2a$12$Ky3Ieurpn9rpPnfSOD.Fq.xR32oQjez41eclGGObHUd3IikR7ydzS', 'TEACHER', TRUE, NOW(), NOW())
ON CONFLICT DO NOTHING;
