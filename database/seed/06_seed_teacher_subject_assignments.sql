INSERT INTO teacher_subject_assignments (id, teacher_id, subject_id, status, created_at, updated_at)
SELECT source.id, users.id, subjects.id, source.status, NOW(), NOW()
FROM (
    VALUES
        ('60000000-0000-0000-0000-000000000001'::UUID, 'carlos.mendoza@sigla.edu.ec', 'Fundamentos de Matematica', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000002'::UUID, 'carlos.mendoza@sigla.edu.ec', 'Analisis I', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000003'::UUID, 'carlos.mendoza@sigla.edu.ec', 'Analisis II', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000004'::UUID, 'maria.torres@sigla.edu.ec', 'Programacion I', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000005'::UUID, 'maria.torres@sigla.edu.ec', 'Programacion II', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000006'::UUID, 'maria.torres@sigla.edu.ec', 'Estructuras de Datos', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000007'::UUID, 'jose.andrade@sigla.edu.ec', 'Fundamentos de Sistemas de Informacion', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000008'::UUID, 'jose.andrade@sigla.edu.ec', 'Analisis y Diseno de Sistemas', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000009'::UUID, 'jose.andrade@sigla.edu.ec', 'Gestion de Proyectos de TI', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000010'::UUID, 'ana.paredes@sigla.edu.ec', 'Bases de Datos I', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000011'::UUID, 'ana.paredes@sigla.edu.ec', 'Bases de Datos II', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000012'::UUID, 'ana.paredes@sigla.edu.ec', 'Inteligencia de Negocios', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000013'::UUID, 'luis.cevallos@sigla.edu.ec', 'Arquitectura de Computadores', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000014'::UUID, 'luis.cevallos@sigla.edu.ec', 'Sistemas Operativos', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000015'::UUID, 'luis.cevallos@sigla.edu.ec', 'Computacion en la Nube', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000016'::UUID, 'gabriela.vargas@sigla.edu.ec', 'Ingenieria de Software I', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000017'::UUID, 'gabriela.vargas@sigla.edu.ec', 'Ingenieria de Software II', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000018'::UUID, 'gabriela.vargas@sigla.edu.ec', 'Desarrollo Web', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000019'::UUID, 'diego.morales@sigla.edu.ec', 'Redes de Computadores I', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000020'::UUID, 'diego.morales@sigla.edu.ec', 'Redes de Computadores II', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000021'::UUID, 'diego.morales@sigla.edu.ec', 'Seguridad Informatica', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000022'::UUID, 'patricia.reyes@sigla.edu.ec', 'Inteligencia Artificial', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000023'::UUID, 'patricia.reyes@sigla.edu.ec', 'Mineria de Datos', 'ACTIVE'),
        ('60000000-0000-0000-0000-000000000024'::UUID, 'patricia.reyes@sigla.edu.ec', 'Auditoria Informatica', 'ACTIVE')
) AS source(id, teacher_email, subject_name, status)
INNER JOIN users ON LOWER(users.email) = LOWER(source.teacher_email)
INNER JOIN subjects ON LOWER(subjects.name) = LOWER(source.subject_name)
ON CONFLICT DO NOTHING;
