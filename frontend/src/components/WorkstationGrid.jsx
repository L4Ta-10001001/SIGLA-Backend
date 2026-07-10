import { wsStatusMeta, WS_STATUS_META } from "../lib/labUi"

/**
 * Visual grid of workstations ("puestos"), laid out on an actual CSS grid
 * that mirrors the row/column position defined in the database — not just
 * document order wrapped to the container width. Each cell shows a
 * hover tooltip with an equipment summary (tap on mobile); the full detail
 * (including installed software) opens via onSelect.
 *
 * props:
 *  - workstations: [{ id, code, rowNumber, columnNumber, status, equipment?: {...} }]
 *  - onSelect?: (workstation) => void   // e.g. open a detail/edit modal
 *  - cell?: number                      // cell size in px (default 32)
 */
export function WorkstationGrid({ workstations = [], onSelect, cell = 32 }) {
  if (!workstations.length) {
    return <p className="text-sm text-[#6B7280]">Esta aula no tiene puestos registrados.</p>
  }

  const maxColumn = Math.max(1, ...workstations.map((w) => w.columnNumber || 1))
  const maxRow = Math.max(1, ...workstations.map((w) => w.rowNumber || 1))

  return (
    // Centered, no overflow-x wrapper: an x-only scroll container forces
    // overflow-y to clip too (per the CSS overflow spec), which was hiding
    // the hover tooltip since it renders above the grid via `bottom-full`.
    <div className="flex justify-center">
      <div
        className="grid gap-1.5"
        style={{
          gridTemplateColumns: `repeat(${maxColumn}, ${cell}px)`,
          gridTemplateRows: `repeat(${maxRow}, ${cell}px)`,
        }}
        role="list"
        aria-label="Puestos de trabajo"
      >
        {workstations.map((ws) => {
          const row = ws.rowNumber || 1
          const column = ws.columnNumber || 1
          const meta = wsStatusMeta(ws.status)
          const items = Array.isArray(ws.equipment) ? ws.equipment : ws.equipment ? [ws.equipment] : []
          // Summary only — full equipment detail (incl. installed software) shows on click.
          const typeCounts = items.reduce((acc, eq) => {
            const label = eq.categoryName || "Equipo"
            acc[label] = (acc[label] || 0) + 1
            return acc
          }, {})
          const isNearLeftEdge = column <= 2
          const isNearRightEdge = column >= maxColumn - 1
          const tooltipAlign = isNearLeftEdge ? "left-0" : isNearRightEdge ? "right-0" : "left-1/2 -translate-x-1/2"
          return (
            <div
              key={ws.id}
              className="group relative"
              style={{ gridColumn: column, gridRow: row }}
              role="listitem"
            >
              <button
                type="button"
                onClick={() => onSelect?.(ws)}
                className="flex h-full w-full items-center justify-center rounded-md border text-[9px] font-bold transition-transform hover:scale-110 focus:outline-none focus-visible:ring-2 focus-visible:ring-[#003B7A]"
                style={{ backgroundColor: meta.bg, borderColor: meta.border, color: meta.dot }}
                aria-label={`Puesto ${ws.code} — fila ${row}, columna ${column} — ${meta.label}`}
              >
                {row}.{column}
              </button>
              {/* Tooltip: quantity/type summary only — click for full detail */}
              <div
                className={`pointer-events-none absolute bottom-full z-20 mb-1.5 hidden w-44 rounded-lg bg-[#1F2937] px-3 py-2 text-left text-xs leading-relaxed text-white shadow-lg group-hover:block group-focus-within:block ${tooltipAlign}`}
              >
                <p className="font-semibold">Puesto {ws.code}</p>
                <p className="text-white/60">
                  Fila {row}, columna {column}
                </p>
                {items.length ? (
                  <>
                    <p className="mt-0.5 text-white/90">
                      {Object.entries(typeCounts)
                        .map(([label, count]) => `${count} ${label}`)
                        .join(", ")}
                    </p>
                    <p className="mt-1 text-white/50">Clic para ver detalle y software instalado</p>
                  </>
                ) : (
                  <p className="text-white/70">Sin equipos asignados</p>
                )}
                <p className="mt-0.5 font-medium" style={{ color: meta.dot }}>
                  {meta.label}
                </p>
              </div>
            </div>
          )
        })}
      </div>
    </div>
  )
}

/** Compact legend shown below the grid. */
export function WorkstationLegend() {
  return (
    <div className="flex flex-wrap gap-x-4 gap-y-1.5">
      {Object.entries(WS_STATUS_META).map(([key, meta]) => (
        <div key={key} className="flex items-center gap-1.5">
          <span
            className="h-3 w-3 rounded-sm border"
            style={{ backgroundColor: meta.bg, borderColor: meta.border }}
            aria-hidden="true"
          />
          <span className="text-xs text-[#6B7280]">{meta.label}</span>
        </div>
      ))}
    </div>
  )
}
