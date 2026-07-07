INSERT INTO incidents (id, laboratory_id, equipment_id, workstation_id, type_id, code, incident_date,
                        description, severity, priority, status, solution, created_at, updated_at)
SELECT
    source.id,
    laboratories.id,
    equipment.id,
    workstations.id,
    incident_types.id,
    source.code,
    NOW(),
    source.description,
    source.severity,
    source.priority,
    source.status,
    source.solution,
    NOW(),
    NOW()
FROM (
    VALUES
        ('e0000000-0000-0000-0000-000000000001'::UUID, 'LAB-SI-101', 'EQ-SI101-PC01', 'Equipo',
            'INC-0001', 'La computadora no enciende luego de un corte de energia.',
            'MAJOR', 'HIGH', 'OPEN', NULL),
        ('e0000000-0000-0000-0000-000000000002'::UUID, 'LAB-SI-101', 'EQ-SI101-PC08', 'Equipo',
            'INC-0002', 'Equipo en mantenimiento presenta sobrecalentamiento constante.',
            'MINOR', 'MEDIUM', 'IN_PROGRESS', NULL),
        ('e0000000-0000-0000-0000-000000000003'::UUID, 'LAB-NET-101', 'EQ-NET101-AP01', 'Infraestructura',
            'INC-0003', 'El access point pierde conexion intermitentemente.',
            'MAJOR', 'HIGH', 'RESOLVED', 'Se reemplazo el cable de red danado y se reinicio el equipo.'),
        ('e0000000-0000-0000-0000-000000000004'::UUID, 'LAB-IND-101', NULL, 'Seguridad',
            'INC-0004', 'Fuga detectada en el banco de ensayo industrial.',
            'CRITICAL', 'CRITICAL', 'OPEN', NULL),
        ('e0000000-0000-0000-0000-000000000005'::UUID, 'LAB-AI-301', NULL, 'Insumos',
            'INC-0005', 'Falta de insumos de limpieza para las estaciones de trabajo.',
            'MINOR', 'LOW', 'CLOSED', 'Se realizo la reposicion de insumos solicitada.')
) AS source(id, laboratory_code, equipment_code, type_name, code, description, severity, priority, status, solution)
INNER JOIN laboratories ON LOWER(laboratories.code) = LOWER(source.laboratory_code)
INNER JOIN incident_types ON LOWER(incident_types.name) = LOWER(source.type_name)
LEFT JOIN equipment
    ON source.equipment_code IS NOT NULL
    AND LOWER(equipment.code) = LOWER(source.equipment_code)
LEFT JOIN workstations ON workstations.id = equipment.workstation_id
WHERE source.equipment_code IS NULL
   OR equipment.id IS NOT NULL
ON CONFLICT DO NOTHING;
