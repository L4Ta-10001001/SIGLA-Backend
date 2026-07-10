INSERT INTO buildings (id, name, description, total_floors, created_at, updated_at)
VALUES
    ('75000000-0000-0000-0000-000000000001'::UUID, 'Bloque A', 'Edificio principal de la Facultad de Ingenieria y Ciencias Aplicadas.', 4, NOW(), NOW()),
    ('75000000-0000-0000-0000-000000000002'::UUID, 'Bloque B', 'Edificio de laboratorios de redes e infraestructura tecnologica.', 2, NOW(), NOW()),
    ('75000000-0000-0000-0000-000000000003'::UUID, 'Bloque C', 'Edificio de laboratorios industriales y talleres.', 1, NOW(), NOW())
ON CONFLICT DO NOTHING;

UPDATE laboratories SET building_id = '75000000-0000-0000-0000-000000000001'::UUID, floor = 1, location_description = 'Junto a la escalera principal, ala norte'
WHERE code IN ('LAB-SI-101', 'LAB-SI-102');

UPDATE laboratories SET building_id = '75000000-0000-0000-0000-000000000001'::UUID, floor = 2, location_description = 'Ala sur, frente al ascensor'
WHERE code IN ('LAB-SI-201', 'LAB-SI-202');

UPDATE laboratories SET building_id = '75000000-0000-0000-0000-000000000001'::UUID, floor = 3, location_description = 'Ala norte, junto a la sala de docentes'
WHERE code IN ('LAB-AI-301', 'LAB-CLOUD-302');

UPDATE laboratories SET building_id = '75000000-0000-0000-0000-000000000001'::UUID, floor = 4
WHERE code = 'AULA-TIC-401';

UPDATE laboratories SET building_id = '75000000-0000-0000-0000-000000000002'::UUID, floor = 1, location_description = 'Entrada principal del Bloque B'
WHERE code IN ('LAB-NET-101', 'LAB-NET-102');

UPDATE laboratories SET building_id = '75000000-0000-0000-0000-000000000003'::UUID, floor = 1, location_description = 'Planta baja, junto al taller de mantenimiento'
WHERE code = 'LAB-IND-101';
