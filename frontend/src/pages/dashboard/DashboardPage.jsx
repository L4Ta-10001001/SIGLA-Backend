import { useCallback, useEffect, useMemo, useRef, useState } from "react"
import { useNavigate } from "react-router-dom"
import {
  FlaskConical,
  CircleCheck,
  Wrench,
  CircleX,
  RefreshCw,
  Clock,
  User,
  CalendarClock,
  ArrowRight,
  AlertTriangle,
  ShieldCheck,
  AlertCircle,
  X,
} from "lucide-react"
import { api } from "../../lib/api"
import { asList } from "../../lib/useAsync"
import { usePeriod } from "../../context/PeriodContext"
import { PageHeader } from "../../components/PageHeader"
import { Button } from "../../components/Button"
import { StatusBadge } from "../../components/Badge"
import { LabStatusCard } from "../public/LabStatusCard"
import { useCatalogs } from "../../lib/catalogs"
import { priorityMeta, relativeTime } from "../../lib/labUi"

const REFRESH_MS = 60000
const ACTIVE = (i) => i.status === "OPEN" || i.status === "IN_PROGRESS"
const hm = (t) => (t ? String(t).slice(0, 5) : "")

// Lazy loaders for the card's expandable panel (admin, authenticated).
async function fetchLabInventory(labId) {
  const [wsData, eqData] = await Promise.all([
    api.get(`/laboratories/${labId}/workstations`).catch(() => []),
    api.get(`/laboratories/${labId}/equipment`).catch(() => []),
  ])
  const equipment = asList(eqData)
  const workstations = asList(wsData).map((w) => ({
    ...w,
    equipment: equipment.find((e) => String(e.workstationId) === String(w.id)) || null,
  }))
  const devices = equipment.filter((e) => e.workstationId == null)
  return { workstations, devices }
}

async function fetchLabIncidents(labId) {
  const list = await api.get(`/laboratories/${labId}/incidents`).catch(() => [])
  return asList(list).filter(ACTIVE)
}

// Normalizes the summary payload: the real backend nests counts under
// `laboratoryStatusCounts`, the mock returns them flat. Support both.
function readSummary(s) {
  if (!s) return { total: 0, active: 0, maintenance: 0, closed: 0 }
  const counts = s.laboratoryStatusCounts || {}
  const active = s.active ?? counts.active ?? 0
  const maintenance = s.underMaintenance ?? counts.underMaintenance ?? 0
  const closed = s.closed ?? counts.closed ?? 0
  const total = s.totalLaboratories ?? active + maintenance + closed
  return { total, active, maintenance, closed }
}

/* ── Surface-styled KPI card (border-left accent, uppercase label) ─────── */
const KPI_TONE = {
  primary: { border: "border-l-primary", value: "text-primary" },
  success: { border: "border-l-success", value: "text-success" },
  warning: { border: "border-l-warning", value: "text-warning" },
  error: { border: "border-l-error", value: "text-error" },
}

function DashboardKpi({ icon: Icon, label, value, tone = "primary", loading }) {
  const t = KPI_TONE[tone] || KPI_TONE.primary
  return (
    <div
      className={`flex min-h-[112px] flex-col justify-between rounded-xl border-l-4 bg-surface-container-lowest p-4 shadow-sm ${t.border}`}
    >
      <div className="flex items-start justify-between gap-2">
        <span className="text-[11px] font-semibold uppercase tracking-wide text-on-surface-variant">{label}</span>
        <Icon className={`h-4 w-4 shrink-0 ${t.value}`} aria-hidden="true" />
      </div>
      <span className={`text-[28px] font-bold leading-tight ${t.value}`}>{loading ? "—" : (value ?? 0)}</span>
    </div>
  )
}

const selectClass =
  "h-10 w-full rounded-lg border border-outline-variant bg-surface-container-low px-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary/40 disabled:cursor-not-allowed disabled:opacity-50 sm:w-56"

export function DashboardPage() {
  const navigate = useNavigate()
  const { selected } = usePeriod()
  const catalogs = useCatalogs()

  const [facultyId, setFacultyId] = useState("")
  const [programId, setProgramId] = useState("")
  const [careers, setCareers] = useState([])

  const [data, setData] = useState(null)
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState(false)
  const [refreshing, setRefreshing] = useState(false)
  const [secondsAgo, setSecondsAgo] = useState(0)
  const lastUpdatedRef = useRef(null)
  const hasLoadedRef = useRef(false)

  const load = useCallback(async ({ silent } = {}) => {
    if (!silent) setLoading(!hasLoadedRef.current)
    setRefreshing(true)
    try {
      // Critical requests (summary + labs) reject to trigger the error state;
      // the rest are best-effort so a single failing catalog never blanks the page.
      const [summary, labs, sessions, incidents, faculties, subjects] = await Promise.all([
        api.get("/dashboard/summary"),
        api.get("/laboratories"),
        api.get("/dashboard/sessions/today").catch(() => []),
        api.get("/incidents").catch(() => []),
        api.get("/faculties").catch(() => []),
        api.get("/subjects").catch(() => []),
      ])
      setData({
        summary: readSummary(summary),
        labs: asList(labs),
        sessions: asList(sessions),
        incidents: asList(incidents).filter(ACTIVE),
        faculties: asList(faculties),
        subjects: asList(subjects),
      })
      setError(false)
      hasLoadedRef.current = true
      lastUpdatedRef.current = Date.now()
      setSecondsAgo(0)
    } catch {
      if (!hasLoadedRef.current) setError(true)
    } finally {
      setLoading(false)
      setRefreshing(false)
    }
  }, [])

  useEffect(() => {
    load()
    const interval = setInterval(() => load({ silent: true }), REFRESH_MS)
    return () => clearInterval(interval)
  }, [load])

  // "hace X seg" ticker for the refresh indicator.
  useEffect(() => {
    const tick = setInterval(() => {
      if (lastUpdatedRef.current) setSecondsAgo(Math.floor((Date.now() - lastUpdatedRef.current) / 1000))
    }, 1000)
    return () => clearInterval(tick)
  }, [])

  // Cascading academic programs when a faculty is selected.
  useEffect(() => {
    if (!facultyId) {
      setCareers([])
      setProgramId("")
      return
    }
    let active = true
    api
      .get(`/faculties/${facultyId}/academic-programs`)
      .then((d) => active && setCareers(asList(d)))
      .catch(() => active && setCareers([]))
    return () => {
      active = false
    }
  }, [facultyId])

  const summary = data?.summary || { total: 0, active: 0, maintenance: 0, closed: 0 }
  const allLabs = data?.labs || []
  const allSessions = data?.sessions || []
  const activeIncidents = data?.incidents || []
  const allFaculties = data?.faculties || []
  const allSubjects = data?.subjects || []

  const labFacultyMap = useMemo(() => {
    const map = new Map()
    for (const l of allLabs) map.set(String(l.id), l.facultyId)
    return map
  }, [allLabs])

  const subjectProgramMap = useMemo(() => {
    const map = new Map()
    for (const s of allSubjects) map.set(String(s.id), s.academicProgramId)
    return map
  }, [allSubjects])

  const filteredSessions = useMemo(() => {
    return allSessions.filter((s) => {
      if (facultyId && String(labFacultyMap.get(String(s.laboratoryId))) !== String(facultyId)) return false
      if (programId && String(subjectProgramMap.get(String(s.subjectId))) !== String(programId)) return false
      return true
    })
  }, [allSessions, facultyId, programId, labFacultyMap, subjectProgramMap])

  // When a career is selected, scope labs to those with a session for it today.
  const programLabIds = useMemo(() => {
    if (!programId) return null
    return new Set(filteredSessions.map((s) => String(s.laboratoryId)))
  }, [programId, filteredSessions])

  const filteredLabs = useMemo(() => {
    return allLabs.filter((l) => {
      if (facultyId && String(l.facultyId) !== String(facultyId)) return false
      if (programLabIds && !programLabIds.has(String(l.id))) return false
      return true
    })
  }, [allLabs, facultyId, programLabIds])

  const incidentsByLab = useMemo(() => {
    const map = new Map()
    for (const inc of activeIncidents) {
      const key = String(inc.laboratoryId)
      const arr = map.get(key) || []
      arr.push(inc)
      map.set(key, arr)
    }
    return map
  }, [activeIncidents])

  const incidentSummaryFor = useCallback(
    (labId) => {
      const list = incidentsByLab.get(String(labId)) || []
      return {
        openIncidents: list.filter((i) => i.status === "OPEN").length,
        inProgressIncidents: list.filter((i) => i.status === "IN_PROGRESS").length,
        criticalIncidents: list.filter((i) => i.priority === "CRITICAL").length,
      }
    },
    [incidentsByLab],
  )

  const cardLabs = useMemo(() => {
    return filteredLabs.map((lab) => {
      const current = filteredSessions.find(
        (s) => String(s.laboratoryId) === String(lab.id) && s.status === "IN_PROGRESS",
      )
      const currentSession = current
        ? {
            subject: current.subject || catalogs.subjectName(current.subjectId),
            teacher: current.teacher || catalogs.teacherName(current.teacherId),
            teacherImageUrl: current.teacherImageUrl,
            startTime: hm(current.startTime),
            endTime: hm(current.endTime),
            totalStudents: current.totalStudents ?? current.registeredStudentCount ?? 0,
          }
        : null
      return { ...lab, currentSession, inventorySummary: null, incidentSummary: incidentSummaryFor(lab.id) }
    })
  }, [filteredLabs, filteredSessions, catalogs, incidentSummaryFor])

  // Operational alerts: HIGH + CRITICAL active incidents.
  const alerts = useMemo(() => {
    return activeIncidents
      .filter((i) => i.priority === "HIGH" || i.priority === "CRITICAL")
      .filter((i) => !facultyId || String(labFacultyMap.get(String(i.laboratoryId))) === String(facultyId))
      .sort((a, b) => {
        const order = { CRITICAL: 0, HIGH: 1 }
        if (order[a.priority] !== order[b.priority]) return order[a.priority] - order[b.priority]
        return String(b.createdAt).localeCompare(String(a.createdAt))
      })
      .map((i) => {
        const lab = allLabs.find((l) => String(l.id) === String(i.laboratoryId))
        return { ...i, labCode: lab?.code, labName: lab?.name }
      })
  }, [activeIncidents, allLabs, facultyId, labFacultyMap])

  const selectedFaculty = allFaculties.find((f) => String(f.id) === String(facultyId))
  const selectedProgram = careers.find((p) => String(p.id) === String(programId))
  const hasActiveFilter = Boolean(facultyId || programId)

  const chips = []
  if (selectedFaculty)
    chips.push({ key: "faculty", label: `Facultad: ${selectedFaculty.name}`, clear: () => { setFacultyId(""); setProgramId("") } })
  if (selectedProgram) chips.push({ key: "program", label: `Carrera: ${selectedProgram.name}`, clear: () => setProgramId("") })

  function clearFilters() {
    setFacultyId("")
    setProgramId("")
  }

  const refreshButton = (
    <Button variant="secondary" onClick={() => load()} loading={refreshing}>
      <RefreshCw className={`h-4 w-4 ${refreshing ? "animate-spin" : ""}`} />
      Actualizar
    </Button>
  )

  // Full error state — only when the very first load failed.
  if (error && !hasLoadedRef.current) {
    return (
      <div>
        <PageHeader
          title="Panel de control"
          description="Resumen general del estado de los laboratorios y la actividad del día."
        />
        <div className="flex flex-col items-center justify-center gap-4 rounded-xl border border-outline-variant/40 bg-surface-container-lowest py-16 text-center shadow-sm">
          <AlertCircle className="h-10 w-10 text-error" aria-hidden="true" />
          <div>
            <p className="text-base font-semibold text-on-surface">No se pudo cargar el panel</p>
            <p className="mt-1 text-sm text-on-surface-variant">
              Ocurrió un problema al conectar con el servidor. Inténtalo de nuevo.
            </p>
          </div>
          <Button onClick={() => load()} loading={refreshing}>
            <RefreshCw className="h-4 w-4" />
            Reintentar
          </Button>
        </div>
      </div>
    )
  }

  return (
    <div>
      <PageHeader
        title="Panel de control"
        description="Resumen general del estado de los laboratorios y la actividad del día."
        actions={refreshButton}
      />

      {/* Filters */}
      <div className="mb-4 rounded-xl border border-outline-variant/30 bg-surface-container-lowest p-4 shadow-sm">
        <div className="flex flex-col gap-3 sm:flex-row sm:flex-wrap sm:items-end">
          <div className="flex flex-col gap-1.5">
            <label className="text-[11px] font-semibold uppercase tracking-wide text-on-surface-variant">Periodo</label>
            <div className="flex h-10 items-center rounded-lg border border-outline-variant bg-surface-container-high px-3 text-sm text-on-surface sm:w-44">
              {selected?.name || "Sin periodo"}
            </div>
          </div>
          <div className="flex flex-col gap-1.5">
            <label className="text-[11px] font-semibold uppercase tracking-wide text-on-surface-variant" htmlFor="dash-faculty">
              Facultad
            </label>
            <select
              id="dash-faculty"
              value={facultyId}
              onChange={(e) => {
                setFacultyId(e.target.value)
                setProgramId("")
              }}
              className={selectClass}
            >
              <option value="">Todas</option>
              {allFaculties.map((f) => (
                <option key={f.id} value={f.id}>
                  {f.name}
                </option>
              ))}
            </select>
          </div>
          <div className="flex flex-col gap-1.5">
            <label className="text-[11px] font-semibold uppercase tracking-wide text-on-surface-variant" htmlFor="dash-career">
              Carrera
            </label>
            <select
              id="dash-career"
              value={programId}
              onChange={(e) => setProgramId(e.target.value)}
              disabled={!facultyId}
              className={selectClass}
            >
              <option value="">Todas</option>
              {careers.map((p) => (
                <option key={p.id} value={p.id}>
                  {p.name}
                </option>
              ))}
            </select>
          </div>
          <span className="flex items-center gap-1.5 text-xs text-on-surface-variant sm:ml-auto sm:self-center">
            <RefreshCw className={`h-3.5 w-3.5 ${refreshing ? "animate-spin" : ""}`} aria-hidden="true" />
            {lastUpdatedRef.current ? `Actualizado hace ${secondsAgo} s` : "Sincronizando…"}
          </span>
        </div>
      </div>

      {/* Active filter chips */}
      {chips.length > 0 && (
        <div className="mb-4 overflow-x-auto rounded-xl bg-primary px-4 py-2.5 shadow-sm">
          <div className="flex min-w-max items-center gap-2">
            <span className="mr-1 text-[11px] font-semibold uppercase tracking-wide text-primary-foreground/90">
              Filtros activos:
            </span>
            {chips.map((chip) => (
              <button
                key={chip.key}
                type="button"
                onClick={chip.clear}
                className="flex items-center gap-1.5 rounded-full bg-primary-foreground px-3 py-1 text-[11px] font-semibold text-primary shadow-sm"
              >
                {chip.label}
                <X className="h-3.5 w-3.5" aria-hidden="true" />
              </button>
            ))}
            <button
              type="button"
              onClick={clearFilters}
              className="ml-2 text-[11px] font-bold text-primary-foreground hover:underline"
            >
              Limpiar todo
            </button>
          </div>
        </div>
      )}

      {/* KPIs */}
      <div className="grid grid-cols-2 gap-4 lg:grid-cols-4">
        <DashboardKpi icon={FlaskConical} label="Total de laboratorios" value={summary.total} tone="primary" loading={loading} />
        <DashboardKpi icon={CircleCheck} label="Activos" value={summary.active} tone="success" loading={loading} />
        <DashboardKpi icon={Wrench} label="En mantenimiento" value={summary.maintenance} tone="warning" loading={loading} />
        <DashboardKpi icon={CircleX} label="Cerrados" value={summary.closed} tone="error" loading={loading} />
      </div>

      {/* Operational alerts */}
      {!loading && alerts.length > 0 && (
        <section className="mt-6 rounded-xl border-l-4 border-l-error bg-surface-container-lowest p-4 shadow-sm">
          <div className="mb-3">
            <h2 className="flex items-center gap-2 text-sm font-semibold text-error">
              <AlertTriangle className="h-4 w-4" aria-hidden="true" />
              Alertas operativas
            </h2>
            <p className="text-xs text-on-surface-variant">
              {alerts.length} incidencia(s) de prioridad alta o crítica
            </p>
          </div>
          <div className="space-y-2">
            {alerts.slice(0, 5).map((a) => {
              const pm = priorityMeta(a.priority)
              return (
                <div
                  key={a.id}
                  className="flex flex-col gap-1 rounded-lg border border-outline-variant/40 bg-surface-container-low p-3 sm:flex-row sm:items-center sm:justify-between"
                >
                  <div className="min-w-0">
                    <div className="mb-0.5 flex items-center gap-2">
                      <span
                        className="rounded-full px-2 py-0.5 text-[10px] font-bold uppercase"
                        style={{ backgroundColor: pm.bg, color: pm.fg }}
                      >
                        {pm.label}
                      </span>
                      <span className="text-sm font-semibold text-on-surface">
                        {a.labCode} &mdash; {a.labName}
                      </span>
                    </div>
                    <p className="truncate text-sm text-on-surface-variant">
                      {a.code} &mdash; {a.description}
                    </p>
                  </div>
                  <span className="shrink-0 text-xs text-on-surface-variant">{relativeTime(a.createdAt)}</span>
                </div>
              )
            })}
            <button
              type="button"
              onClick={() => navigate("/admin/incidents")}
              className="inline-flex items-center gap-1 text-sm font-semibold text-primary hover:underline"
            >
              Ver todas las incidencias
              <ArrowRight className="h-4 w-4" aria-hidden="true" />
            </button>
          </div>
        </section>
      )}

      {/* Laboratories */}
      <section className="mt-6">
        <div className="mb-4 flex items-center justify-between">
          <h2 className="text-lg font-semibold text-on-surface">Estado de laboratorios</h2>
          {!loading && alerts.length === 0 && (
            <span className="inline-flex items-center gap-1.5 text-sm text-success">
              <ShieldCheck className="h-4 w-4" aria-hidden="true" />
              Sin alertas críticas activas.
            </span>
          )}
        </div>
        {loading ? (
          <div className="grid grid-cols-1 gap-4 md:grid-cols-2 xl:grid-cols-3">
            {Array.from({ length: 6 }).map((_, i) => (
              <div key={i} className="h-40 animate-pulse rounded-2xl bg-surface-container-highest" />
            ))}
          </div>
        ) : cardLabs.length === 0 ? (
          <div className="rounded-xl border border-outline-variant/40 bg-surface-container-lowest py-10 text-center text-sm text-on-surface-variant shadow-sm">
            {hasActiveFilter
              ? "No hay laboratorios para el filtro seleccionado."
              : "No hay laboratorios registrados."}
          </div>
        ) : (
          <div className="grid grid-cols-1 gap-4 md:grid-cols-2 xl:grid-cols-3">
            {cardLabs.map((lab) => (
              <LabStatusCard
                key={lab.id}
                lab={lab}
                compact
                categoryName={catalogs.categoryName(lab.categoryId)}
                fetchInventory={fetchLabInventory}
                fetchIncidents={fetchLabIncidents}
              />
            ))}
          </div>
        )}
      </section>

      {/* Today's sessions */}
      <section className="mt-6 overflow-hidden rounded-xl border border-outline-variant/30 bg-surface-container-lowest shadow-sm">
        <div className="border-b border-outline-variant/40 px-5 py-4">
          <h2 className="text-base font-semibold text-on-surface">Sesiones de hoy</h2>
          <p className="text-sm text-on-surface-variant">{filteredSessions.length} sesión(es) programadas</p>
        </div>
        {loading ? (
          <div className="px-5 py-10 text-center text-sm text-on-surface-variant">Cargando…</div>
        ) : filteredSessions.length === 0 ? (
          <div className="flex flex-col items-center gap-2 px-5 py-10 text-center text-on-surface-variant">
            <CalendarClock className="h-8 w-8" aria-hidden="true" />
            <p className="text-sm">No hay sesiones programadas para hoy.</p>
            {hasActiveFilter && <p className="text-xs">No hay sesiones para el filtro seleccionado.</p>}
          </div>
        ) : (
          <ul className="divide-y divide-outline-variant/40">
            {filteredSessions.map((s) => (
              <li key={s.id} className="flex items-center gap-4 px-5 py-3.5">
                <div className="flex w-16 shrink-0 flex-col">
                  <span className="flex items-center gap-1 text-sm font-semibold text-on-surface">
                    <Clock className="h-3.5 w-3.5 text-on-surface-variant" aria-hidden="true" />
                    {hm(s.startTime)}
                  </span>
                  <span className="text-xs text-on-surface-variant">{hm(s.endTime)}</span>
                </div>
                <div className="min-w-0 flex-1">
                  <p className="truncate text-sm font-medium text-on-surface">
                    {s.subject || catalogs.subjectName(s.subjectId)}
                  </p>
                  <p className="truncate text-xs text-on-surface-variant">
                    {s.laboratory || catalogs.labName(s.laboratoryId)}
                    {" · "}
                    <span className="inline-flex items-center gap-1">
                      <User className="h-3 w-3" aria-hidden="true" />
                      {s.teacher || catalogs.teacherName(s.teacherId)}
                    </span>
                  </p>
                </div>
                <StatusBadge value={s.status} />
              </li>
            ))}
          </ul>
        )}
      </section>
    </div>
  )
}
