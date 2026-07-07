INSERT INTO equipment_categories (id, name, description, created_at, updated_at)
VALUES
    ('a0000000-0000-0000-0000-000000000001'::UUID, 'Computadora de Escritorio', 'Equipo de computo destinado a puestos de trabajo en laboratorios de sistemas o computacion.', NOW(), NOW()),
    ('a0000000-0000-0000-0000-000000000002'::UUID, 'Laptop', 'Equipo portatil utilizado para practicas academicas, demostraciones o movilidad dentro del laboratorio.', NOW(), NOW()),
    ('a0000000-0000-0000-0000-000000000003'::UUID, 'Servidor', 'Equipo de procesamiento centralizado para servicios, virtualizacion, bases de datos o practicas de infraestructura.', NOW(), NOW()),
    ('a0000000-0000-0000-0000-000000000004'::UUID, 'Dispositivo de Red', 'Equipo de conectividad como routers, switches, access points o firewalls academicos.', NOW(), NOW()),
    ('a0000000-0000-0000-0000-000000000005'::UUID, 'Periferico', 'Dispositivo complementario como monitor, teclado, mouse, impresora o proyector.', NOW(), NOW()),
    ('a0000000-0000-0000-0000-000000000006'::UUID, 'Equipo Industrial', 'Maquinaria, banco de pruebas o equipo tecnico usado en laboratorios industriales o de ingenieria.', NOW(), NOW()),
    ('a0000000-0000-0000-0000-000000000007'::UUID, 'Equipo Especializado de Salud', 'Equipo especializado usado en laboratorios de salud, odontologia o practicas clinicas.', NOW(), NOW())
ON CONFLICT DO NOTHING;
