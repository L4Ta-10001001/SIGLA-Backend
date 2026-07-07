INSERT INTO equipment (id, laboratory_id, workstation_id, category_id, code, name, status, created_at, updated_at)
SELECT
    source.id,
    laboratories.id,
    workstations.id,
    equipment_categories.id,
    source.code,
    source.name,
    source.status,
    NOW(),
    NOW()
FROM (
    VALUES
        ('b0000000-0000-0000-0000-000000000001'::UUID, 'LAB-SI-101', 'WS-SI101-01', 'Computadora de Escritorio', 'EQ-SI101-PC01', 'Computadora Dell OptiPlex 7010', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000002'::UUID, 'LAB-SI-101', 'WS-SI101-02', 'Computadora de Escritorio', 'EQ-SI101-PC02', 'Computadora Dell OptiPlex 7010', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000003'::UUID, 'LAB-SI-101', 'WS-SI101-03', 'Computadora de Escritorio', 'EQ-SI101-PC03', 'Computadora Dell OptiPlex 7010', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000004'::UUID, 'LAB-SI-101', 'WS-SI101-04', 'Computadora de Escritorio', 'EQ-SI101-PC04', 'Computadora Dell OptiPlex 7010', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000005'::UUID, 'LAB-SI-101', 'WS-SI101-05', 'Computadora de Escritorio', 'EQ-SI101-PC05', 'Computadora Dell OptiPlex 7010', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000006'::UUID, 'LAB-SI-101', 'WS-SI101-08', 'Computadora de Escritorio', 'EQ-SI101-PC08', 'Computadora HP ProDesk 600', 'UNDER_MAINTENANCE'),

        ('b0000000-0000-0000-0000-000000000007'::UUID, 'LAB-SI-102', 'WS-SI102-01', 'Computadora de Escritorio', 'EQ-SI102-PC01', 'Computadora Lenovo ThinkCentre M720', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000008'::UUID, 'LAB-SI-102', 'WS-SI102-02', 'Computadora de Escritorio', 'EQ-SI102-PC02', 'Computadora Lenovo ThinkCentre M720', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000009'::UUID, 'LAB-SI-102', 'WS-SI102-03', 'Computadora de Escritorio', 'EQ-SI102-PC03', 'Computadora Lenovo ThinkCentre M720', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000010'::UUID, 'LAB-SI-102', 'WS-SI102-04', 'Computadora de Escritorio', 'EQ-SI102-PC04', 'Computadora Lenovo ThinkCentre M720', 'ACTIVE'),

        ('b0000000-0000-0000-0000-000000000011'::UUID, 'LAB-SI-201', 'WS-SI201-01', 'Computadora de Escritorio', 'EQ-SI201-PC01', 'Computadora de Desarrollo Ryzen 7', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000012'::UUID, 'LAB-SI-201', 'WS-SI201-02', 'Computadora de Escritorio', 'EQ-SI201-PC02', 'Computadora de Desarrollo Ryzen 7', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000013'::UUID, 'LAB-SI-201', 'WS-SI201-03', 'Computadora de Escritorio', 'EQ-SI201-PC03', 'Computadora de Desarrollo Ryzen 7', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000014'::UUID, 'LAB-SI-201', NULL, 'Servidor', 'EQ-SI201-SRV01', 'Servidor de Practicas Web', 'ACTIVE'),

        ('b0000000-0000-0000-0000-000000000015'::UUID, 'LAB-NET-101', 'WS-NET101-01', 'Dispositivo de Red', 'EQ-NET101-SW01', 'Switch Cisco Catalyst 2960', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000016'::UUID, 'LAB-NET-101', 'WS-NET101-02', 'Dispositivo de Red', 'EQ-NET101-RTR01', 'Router Cisco ISR 4331', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000017'::UUID, 'LAB-NET-101', 'WS-NET101-03', 'Dispositivo de Red', 'EQ-NET101-FW01', 'Firewall FortiGate 60F', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000018'::UUID, 'LAB-NET-101', 'WS-NET101-05', 'Dispositivo de Red', 'EQ-NET101-AP01', 'Access Point WiFi 6', 'UNDER_MAINTENANCE'),

        ('b0000000-0000-0000-0000-000000000019'::UUID, 'LAB-AI-301', 'WS-AI301-01', 'Computadora de Escritorio', 'EQ-AI301-GPU01', 'Estacion de Trabajo GPU RTX', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000020'::UUID, 'LAB-AI-301', 'WS-AI301-02', 'Computadora de Escritorio', 'EQ-AI301-GPU02', 'Estacion de Trabajo GPU RTX', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000021'::UUID, 'LAB-AI-301', NULL, 'Servidor', 'EQ-AI301-SRV01', 'Servidor de Entrenamiento IA', 'ACTIVE'),

        ('b0000000-0000-0000-0000-000000000022'::UUID, 'LAB-CLOUD-302', 'WS-CLOUD302-01', 'Servidor', 'EQ-CLOUD302-SRV01', 'Servidor de Virtualizacion Proxmox', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000023'::UUID, 'LAB-CLOUD-302', 'WS-CLOUD302-02', 'Servidor', 'EQ-CLOUD302-SRV02', 'Servidor de Contenedores Kubernetes', 'ACTIVE'),
        ('b0000000-0000-0000-0000-000000000024'::UUID, 'LAB-IND-101', NULL, 'Equipo Industrial', 'EQ-IND101-BANCO01', 'Banco de Ensayo Industrial', 'INACTIVE')
) AS source(id, laboratory_code, workstation_code, category_name, code, name, status)
INNER JOIN laboratories ON LOWER(laboratories.code) = LOWER(source.laboratory_code)
INNER JOIN equipment_categories ON LOWER(equipment_categories.name) = LOWER(source.category_name)
LEFT JOIN workstations
    ON source.workstation_code IS NOT NULL
    AND LOWER(workstations.code) = LOWER(source.workstation_code)
    AND workstations.laboratory_id = laboratories.id
WHERE source.workstation_code IS NULL
   OR workstations.id IS NOT NULL
ON CONFLICT DO NOTHING;
