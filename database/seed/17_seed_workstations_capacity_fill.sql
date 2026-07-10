-- Backfills each computing/networking laboratory's workstation grid so the
-- total number of puestos matches the laboratory's declared `capacity`
-- (previously several labs showed e.g. "Capacidad: 25 puestos" on the card
-- but only had a handful of actual workstation rows seeded — the "Puestos"
-- tab and the capacity badge must agree on the same count).
--
-- For each lab this generates every (row, column) cell up to its target
-- grid size and inserts only the ones not already present in 09_seed_
-- workstations.sql, so it is safe to run alongside/after that file.
INSERT INTO workstations (id, laboratory_id, code, row_number, column_number, status, created_at, updated_at)
SELECT
    gen_random_uuid(),
    laboratories.id,
    'WS-' || grid.tag || '-R' || pos.row_number || 'C' || pos.column_number,
    pos.row_number,
    pos.column_number,
    'ACTIVE',
    NOW(),
    NOW()
FROM (
    VALUES
        -- laboratory_code, tag, max_row, max_col (max_row * max_col = capacity)
        ('LAB-SI-101', 'SI101', 6, 5),      -- capacity 30
        ('LAB-SI-102', 'SI102', 4, 7),      -- capacity 28
        ('LAB-SI-201', 'SI201', 4, 8),      -- capacity 32
        ('LAB-SI-202', 'SI202', 6, 5),      -- capacity 30
        ('LAB-NET-101', 'NET101', 4, 6),    -- capacity 24
        ('LAB-NET-102', 'NET102', 4, 6),    -- capacity 24
        ('LAB-AI-301', 'AI301', 5, 5),      -- capacity 25
        ('LAB-CLOUD-302', 'CLOUD302', 5, 6) -- capacity 26 (last row trimmed to 2 seats below)
) AS grid(laboratory_code, tag, max_row, max_col)
INNER JOIN laboratories ON LOWER(laboratories.code) = LOWER(grid.laboratory_code)
CROSS JOIN LATERAL (
    SELECT r AS row_number, c AS column_number
    FROM generate_series(1, grid.max_row) AS r
    CROSS JOIN generate_series(1, grid.max_col) AS c
) AS pos
WHERE NOT EXISTS (
        SELECT 1 FROM workstations w
        WHERE w.laboratory_id = laboratories.id
          AND w.row_number = pos.row_number
          AND w.column_number = pos.column_number
    )
    -- LAB-CLOUD-302 capacity (26) isn't a perfect rectangle: keep a full
    -- 4x6 block (24) plus only the first 2 seats of row 5.
    AND NOT (grid.tag = 'CLOUD302' AND pos.row_number = 5 AND pos.column_number > 2)
ON CONFLICT DO NOTHING;
