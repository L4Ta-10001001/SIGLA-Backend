INSERT INTO incident_types (id, name, description, created_at, updated_at)
VALUES
    ('d0000000-0000-0000-0000-000000000001'::UUID, 'Equipo', 'Fallo o mal funcionamiento de un equipo, sin importar su categoria.', NOW(), NOW()),
    ('d0000000-0000-0000-0000-000000000002'::UUID, 'Infraestructura', 'Problemas de electricidad, red, mobiliario o estructura del laboratorio.', NOW(), NOW()),
    ('d0000000-0000-0000-0000-000000000003'::UUID, 'Seguridad', 'Riesgo o incidente que compromete la seguridad de personas o instalaciones.', NOW(), NOW()),
    ('d0000000-0000-0000-0000-000000000004'::UUID, 'Insumos', 'Falta o deterioro de materiales o insumos necesarios para el laboratorio.', NOW(), NOW()),
    ('d0000000-0000-0000-0000-000000000005'::UUID, 'Otro', 'Cualquier incidencia que no corresponda a las categorias anteriores.', NOW(), NOW())
ON CONFLICT DO NOTHING;
