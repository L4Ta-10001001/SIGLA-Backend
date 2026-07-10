import { CalendarX } from "lucide-react"

const STATUS_META = {
  SCHEDULED: { label: "Programada", classes: "bg-[#0891B2]/10 text-[#0e7490]" },
  IN_PROGRESS: { label: "En curso", classes: "bg-[#D97706]/15 text-[#B45309]" },
  FINISHED: { label: "Finalizada", classes: "bg-[#16A34A]/15 text-[#15803D]" },
  CANCELLED: { label: "Cancelada", classes: "bg-[#DC2626]/15 text-[#B91C1C]" },
}

function StatusBadge({ value }) {
  const meta = STATUS_META[value] || { label: value || "—", classes: "bg-[#E5E7EB] text-[#6B7280]" }
  return (
    <span className={`inline-flex rounded-full px-2.5 py-0.5 text-xs font-semibold ${meta.classes}`}>
      {meta.label}
    </span>
  )
}

/** A session is "past" when its end time is before the current clock time. */
function isPast(session, nowHM) {
  return session.endTime < nowHM && session.status !== "IN_PROGRESS"
}

export function TodayScheduleTable({ sessions, nowHM }) {
  if (!sessions || sessions.length === 0) {
    return (
      <div className="flex flex-col items-center justify-center gap-2 rounded-xl bg-surface-container-lowest py-12 text-center shadow-sm">
        <CalendarX className="h-10 w-10 text-on-surface-variant" aria-hidden="true" />
        <p className="text-sm text-on-surface-variant">No hay sesiones programadas para hoy.</p>
      </div>
    )
  }

  return (
    <>
      {/* Desktop: table */}
      <div className="hidden overflow-hidden rounded-xl bg-surface-container-lowest shadow-sm md:block">
        <table className="w-full border-collapse text-left text-sm">
          <thead>
            <tr className="border-b border-outline-variant text-[11px] font-semibold uppercase tracking-wider text-on-surface-variant">
              <th className="px-4 py-3">Hora</th>
              <th className="px-4 py-3">Laboratorio</th>
              <th className="px-4 py-3">Materia</th>
              <th className="px-4 py-3">Docente</th>
              <th className="px-4 py-3">Estudiantes</th>
              <th className="px-4 py-3">Estado</th>
            </tr>
          </thead>
          <tbody className="divide-y divide-outline-variant/30">
            {sessions.map((s) => {
              const past = isPast(s, nowHM)
              const current = s.status === "IN_PROGRESS"
              return (
                <tr
                  key={s.id}
                  className={`transition-colors ${
                    current ? "border-l-4 border-primary bg-primary/5" : "hover:bg-surface-container-low"
                  } ${past ? "opacity-50" : ""}`}
                >
                  <td className="whitespace-nowrap px-4 py-3 font-mono font-medium text-on-surface-variant">
                    <div className="flex items-center gap-2">
                      <span className={current ? "font-bold text-primary" : ""}>
                        {s.startTime}&ndash;{s.endTime}
                      </span>
                    </div>
                  </td>
                  <td className={`px-4 py-3 ${current ? "font-bold text-primary" : "font-medium text-on-surface"}`}>
                    {s.laboratory}
                    <span className="block text-xs font-normal text-on-surface-variant">{s.labCode}</span>
                  </td>
                  <td className={`px-4 py-3 ${current ? "font-semibold text-on-surface" : "text-on-surface-variant"}`}>
                    {s.subject}
                  </td>
                  <td className={`px-4 py-3 ${current ? "font-medium text-primary" : "text-on-surface-variant"}`}>
                    {s.teacher}
                  </td>
                  <td className="px-4 py-3 text-on-surface-variant">
                    {s.totalStudents}
                    {s.laboratoryCapacity != null && (
                      <span className="text-on-surface-variant/60"> / {s.laboratoryCapacity}</span>
                    )}
                  </td>
                  <td className="px-4 py-3">
                    {current ? (
                      <span className="flex w-max items-center gap-1 rounded bg-primary px-2 py-1 text-[11px] font-bold text-white">
                        <span className="h-1.5 w-1.5 animate-ping rounded-full bg-white" />
                        EN CURSO
                      </span>
                    ) : (
                      <StatusBadge value={s.status} />
                    )}
                  </td>
                </tr>
              )
            })}
          </tbody>
        </table>
      </div>

      {/* Mobile: stacked cards */}
      <div className="flex flex-col gap-3 md:hidden">
        {sessions.map((s) => {
          const past = isPast(s, nowHM)
          const current = s.status === "IN_PROGRESS"
          return (
            <div
              key={s.id}
              className={`rounded-xl bg-surface-container-lowest p-4 shadow-sm ${
                current ? "border-l-4 border-primary bg-primary/5" : ""
              } ${past ? "opacity-50" : ""}`}
            >
              <div className="flex items-center justify-between gap-2">
                <p className={`flex items-center gap-2 font-mono font-bold ${current ? "text-primary" : "text-on-surface"}`}>
                  {s.startTime}&ndash;{s.endTime}
                </p>
                {current ? (
                  <span className="flex items-center gap-1 rounded bg-primary px-1.5 py-0.5 text-[10px] font-bold text-white">
                    <span className="h-1.5 w-1.5 animate-ping rounded-full bg-white" />
                    EN CURSO
                  </span>
                ) : (
                  <StatusBadge value={s.status} />
                )}
              </div>
              <p className="mt-1 text-sm font-semibold text-on-surface">{s.subject}</p>
              <p className="text-[13px] text-on-surface-variant">
                Lab: {s.labCode} · {s.laboratory}
              </p>
              <p className="text-[13px] text-on-surface-variant">{s.teacher}</p>
              <p className="text-[13px] text-on-surface-variant">
                Estudiantes: {s.totalStudents}
                {s.laboratoryCapacity != null && ` / ${s.laboratoryCapacity}`}
              </p>
            </div>
          )
        })}
      </div>
    </>
  )
}
