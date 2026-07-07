INSERT INTO installed_software (id, equipment_id, name, version, created_at, updated_at)
SELECT
    source.id,
    equipment.id,
    source.name,
    source.version,
    NOW(),
    NOW()
FROM (
    VALUES
        ('c0000000-0000-0000-0000-000000000001'::UUID, 'EQ-SI101-PC01', 'Windows', '11 Pro'),
        ('c0000000-0000-0000-0000-000000000002'::UUID, 'EQ-SI101-PC01', 'Visual Studio Code', '1.90'),
        ('c0000000-0000-0000-0000-000000000003'::UUID, 'EQ-SI101-PC01', 'IntelliJ IDEA', '2024.1'),
        ('c0000000-0000-0000-0000-000000000004'::UUID, 'EQ-SI101-PC02', 'Windows', '11 Pro'),
        ('c0000000-0000-0000-0000-000000000005'::UUID, 'EQ-SI101-PC02', 'Microsoft Office', '365'),
        ('c0000000-0000-0000-0000-000000000006'::UUID, 'EQ-SI102-PC01', 'Ubuntu', '22.04 LTS'),
        ('c0000000-0000-0000-0000-000000000007'::UUID, 'EQ-SI102-PC01', 'PostgreSQL', '16'),
        ('c0000000-0000-0000-0000-000000000008'::UUID, 'EQ-SI102-PC01', 'Docker Engine', '26.1'),
        ('c0000000-0000-0000-0000-000000000009'::UUID, 'EQ-SI201-PC01', 'Windows', '11 Pro'),
        ('c0000000-0000-0000-0000-000000000010'::UUID, 'EQ-SI201-PC01', 'Java Development Kit', '21'),
        ('c0000000-0000-0000-0000-000000000011'::UUID, 'EQ-SI201-SRV01', 'Ubuntu Server', '22.04 LTS'),
        ('c0000000-0000-0000-0000-000000000012'::UUID, 'EQ-SI201-SRV01', 'Nginx', '1.26'),
        ('c0000000-0000-0000-0000-000000000013'::UUID, 'EQ-AI301-GPU01', 'Windows', '11 Pro'),
        ('c0000000-0000-0000-0000-000000000014'::UUID, 'EQ-AI301-GPU01', 'CUDA Toolkit', '12.4'),
        ('c0000000-0000-0000-0000-000000000015'::UUID, 'EQ-AI301-GPU01', 'Python', '3.12'),
        ('c0000000-0000-0000-0000-000000000016'::UUID, 'EQ-AI301-SRV01', 'Ubuntu Server', '22.04 LTS'),
        ('c0000000-0000-0000-0000-000000000017'::UUID, 'EQ-CLOUD302-SRV01', 'Proxmox VE', '8.2'),
        ('c0000000-0000-0000-0000-000000000018'::UUID, 'EQ-CLOUD302-SRV02', 'Kubernetes', '1.30')
) AS source(id, equipment_code, name, version)
INNER JOIN equipment ON LOWER(equipment.code) = LOWER(source.equipment_code)
ON CONFLICT DO NOTHING;
