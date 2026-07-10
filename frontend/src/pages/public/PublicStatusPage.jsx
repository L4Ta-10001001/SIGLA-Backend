import { useCallback, useEffect, useMemo, useRef, useState } from "react"
import { useNavigate } from "react-router-dom"
import {
  Search,
  LogIn,
  RefreshCw,
  AlertCircle,
  WifiOff,
  LayoutGrid,
  List,
  Filter,
  X,
  ArrowRight,
  Monitor,
  ChevronDown,
  EyeOff,
} from "lucide-react"
import { publicFetch } from "../../lib/publicApi"
import { useAuth } from "../../context/AuthContext"
import { PublicLabCard, PublicLabListRow } from "./PublicLabCard"
import { TodayScheduleTable } from "./TodayScheduleTable"

const REFRESH_MS = 60000
const PAGE_SIZE = 12
const SEARCH_DEBOUNCE_MS = 350

// Lazy loaders for the expandable card panel (public, no auth).
const fetchLabInventory = (labId) => publicFetch(`/public/laboratories/${labId}/inventory`)
const fetchLabIncidents = (labId) => publicFetch(`/public/laboratories/${labId}/incidents`)
const fetchLabImages = (labId) => publicFetch(`/public/laboratories/${labId}/images`)

function todayISODate(date) {
  return `${date.getFullYear()}-${String(date.getMonth() + 1).padStart(2, "0")}-${String(date.getDate()).padStart(2, "0")}`
}

function formatFullDate(date) {
  const s = date.toLocaleDateString("es-EC", { weekday: "long", day: "numeric", month: "long", year: "numeric" })
  return s.charAt(0).toUpperCase() + s.slice(1)
}

function formatClock(date) {
  return date.toLocaleTimeString("es-EC", { hour12: false })
}

function hm(date) {
  return `${String(date.getHours()).padStart(2, "0")}:${String(date.getMinutes()).padStart(2, "0")}`
}

function buildQuery(params) {
  const usp = new URLSearchParams()
  Object.entries(params).forEach(([k, v]) => {
    if (v !== undefined && v !== null && v !== "") usp.set(k, v)
  })
  const qs = usp.toString()
  return qs ? `?${qs}` : ""
}

const STATUS_FILTERS = [
  { value: "ALL", label: "Estado: Todos" },
  { value: "ACTIVE", label: "Activo" },
  { value: "UNDER_MAINTENANCE", label: "Mantenimiento" },
  { value: "CLOSED", label: "Cerrado" },
]

/* ── KPI card ─────────────────────────────────────────────────────────── */
function KpiCard({ label, value, unit, borderColor, valueColor, footnote }) {
  return (
    <div
      className="flex min-h-[112px] flex-col justify-between rounded-xl bg-surface-container-lowest p-4 shadow-sm"
      style={{ borderLeft: `4px solid ${borderColor}` }}
    >
      <span className="text-[11px] font-semibold uppercase tracking-wide text-on-surface-variant">{label}</span>
      <div className="flex items-baseline gap-2">
        <span className="text-[28px] font-bold leading-tight" style={{ color: valueColor }}>
          {value}
        </span>
        {unit && <span className="text-sm text-on-surface-variant">{unit}</span>}
      </div>
      {footnote && <div className="text-[11px] text-on-surface-variant/80">{footnote}</div>}
    </div>
  )
}

/* ── Skeleton lab card ────────────────────────────────────────────────── */
function LabCardSkeleton() {
  return (
    <div className="overflow-hidden rounded-xl bg-surface-container-lowest shadow-sm">
      <div className="aspect-[5/2] animate-pulse bg-surface-container-highest" />
      <div className="space-y-3 p-4">
        <div className="h-4 w-3/4 animate-pulse rounded bg-surface-container-highest" />
        <div className="h-3 w-1/2 animate-pulse rounded bg-surface-container-highest" />
        <div className="h-3 w-2/3 animate-pulse rounded bg-surface-container-highest" />
        <div className="h-2 w-full animate-pulse rounded bg-surface-container-highest" />
      </div>
    </div>
  )
}

export function PublicStatusPage() {
  const navigate = useNavigate()
  const { user } = useAuth()

  const [faculties, setFaculties] = useState([])
  const [programs, setPrograms] = useState([])
  const [categories, setCategories] = useState([])
  const [incidentTypes, setIncidentTypes] = useState([])
  const [allSubjects, setAllSubjects] = useState([])
  const [sessions, setSessions] = useState([])

  const [labs, setLabs] = useState([])
  const [totalElements, setTotalElements] = useState(0)
  const [visibleCount, setVisibleCount] = useState(PAGE_SIZE)
  const [kpiLabs, setKpiLabs] = useState([])

  const [facultyId, setFacultyId] = useState("")
  const [programId, setProgramId] = useState("")
  const [statusFilter, setStatusFilter] = useState("ALL")
  const [searchInput, setSearchInput] = useState("")
  const [search, setSearch] = useState("")
  const [selectedDate, setSelectedDate] = useState(() => new Date())
  const [view, setView] = useState("grid")
  const [columns, setColumns] = useState(3)
  const [showSummary, setShowSummary] = useState(true)
  const [showLabs, setShowLabs] = useState(true)
  const [showSchedule, setShowSchedule] = useState(true)
  const [mobileFiltersOpen, setMobileFiltersOpen] = useState(false)

  const [loading, setLoading] = useState(true)
  const [loadingMore, setLoadingMore] = useState(false)
  const [error, setError] = useState(false)
  const [isOffline, setIsOffline] = useState(() => typeof navigator !== "undefined" && !navigator.onLine)
  const [now, setNow] = useState(() => new Date())
  const [lastUpdated, setLastUpdated] = useState(null)
  const [secondsAgo, setSecondsAgo] = useState(0)
  const [spinning, setSpinning] = useState(false)

  const lastUpdatedRef = useRef(null)
  const hasLoadedRef = useRef(false)
  const dateStr = useMemo(() => todayISODate(selectedDate), [selectedDate])
  const isToday = dateStr === todayISODate(new Date())

  // Debounce the free-text search box before it hits the API.
  useEffect(() => {
    const t = setTimeout(() => setSearch(searchInput.trim()), SEARCH_DEBOUNCE_MS)
    return () => clearTimeout(t)
  }, [searchInput])

  // Reset pagination whenever the query scope changes.
  useEffect(() => {
    setVisibleCount(PAGE_SIZE)
  }, [facultyId, search, dateStr])

  const loadLabs = useCallback(
    async ({ silent } = {}) => {
      if (!silent) setLoading(!hasLoadedRef.current)
      setSpinning(true)
      try {
        const qs = buildQuery({ page: 0, size: visibleCount, facultyId: facultyId || undefined, search: search || undefined, date: dateStr })
        const data = await publicFetch(`/public/laboratories/status${qs}`)
        setLabs(Array.isArray(data?.content) ? data.content : [])
        setTotalElements(data?.totalElements ?? 0)
        setError(false)
        hasLoadedRef.current = true
        const stamp = new Date()
        lastUpdatedRef.current = stamp
        setLastUpdated(stamp)
        setSecondsAgo(0)
      } catch {
        setError(true)
      } finally {
        setLoading(false)
        setLoadingMore(false)
        setTimeout(() => setSpinning(false), 800)
      }
      // eslint-disable-next-line react-hooks/exhaustive-deps
    },
    [visibleCount, facultyId, search, dateStr],
  )

  useEffect(() => {
    loadLabs()
    const interval = setInterval(() => loadLabs({ silent: true }), REFRESH_MS)
    return () => clearInterval(interval)
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [loadLabs])

  // Facility-wide KPI snapshot (independent of the free-text search / pagination).
  useEffect(() => {
    let cancelled = false
    const qs = buildQuery({ page: 0, size: 500, facultyId: facultyId || undefined, date: dateStr })
    publicFetch(`/public/laboratories/status${qs}`)
      .then((data) => !cancelled && setKpiLabs(Array.isArray(data?.content) ? data.content : []))
      .catch(() => !cancelled && setKpiLabs([]))
    return () => {
      cancelled = true
    }
  }, [facultyId, dateStr])

  // Sessions for the day's schedule.
  useEffect(() => {
    publicFetch(`/public/sessions${buildQuery({ date: dateStr })}`)
      .then((d) => setSessions(Array.isArray(d) ? d : []))
      .catch(() => setSessions([]))
  }, [dateStr])

  // Filter catalogs (loaded once).
  useEffect(() => {
    publicFetch("/public/faculties").then((d) => setFaculties(Array.isArray(d) ? d : [])).catch(() => setFaculties([]))
    publicFetch("/public/subjects").then((d) => setAllSubjects(Array.isArray(d) ? d : [])).catch(() => setAllSubjects([]))
    publicFetch("/public/laboratory-categories").then((d) => setCategories(Array.isArray(d) ? d : [])).catch(() => setCategories([]))
    publicFetch("/public/incident-types").then((d) => setIncidentTypes(Array.isArray(d) ? d : [])).catch(() => setIncidentTypes([]))
  }, [])

  // Cascading academic programs when a faculty is selected.
  useEffect(() => {
    if (!facultyId) {
      setPrograms([])
      setProgramId("")
      return
    }
    publicFetch(`/public/faculties/${facultyId}/academic-programs`)
      .then((d) => setPrograms(Array.isArray(d) ? d : []))
      .catch(() => setPrograms([]))
  }, [facultyId])

  // 1s tick: live clock + "hace X seg" indicator.
  useEffect(() => {
    const tick = setInterval(() => {
      const current = new Date()
      setNow(current)
      if (lastUpdatedRef.current) {
        setSecondsAgo(Math.floor((current.getTime() - lastUpdatedRef.current.getTime()) / 1000))
      }
    }, 1000)
    return () => clearInterval(tick)
  }, [])

  useEffect(() => {
    function updateConnectionStatus() {
      setIsOffline(typeof navigator !== "undefined" && !navigator.onLine)
    }

    window.addEventListener("online", updateConnectionStatus)
    window.addEventListener("offline", updateConnectionStatus)
    updateConnectionStatus()

    return () => {
      window.removeEventListener("online", updateConnectionStatus)
      window.removeEventListener("offline", updateConnectionStatus)
    }
  }, [])

  const categoryNameFor = useMemo(() => {
    const map = new Map()
    for (const c of categories) map.set(String(c.id), c.name)
    return (id) => map.get(String(id))
  }, [categories])

  const labFacultyMap = useMemo(() => {
    const map = new Map()
    for (const lab of kpiLabs) map.set(lab.id, lab.facultyId)
    return map
  }, [kpiLabs])

  const subjectProgramMap = useMemo(() => {
    const map = new Map()
    for (const s of allSubjects) map.set(s.id, s.academicProgramId)
    return map
  }, [allSubjects])

  const filteredSessions = useMemo(() => {
    return sessions.filter((s) => {
      if (facultyId && String(labFacultyMap.get(s.laboratoryId)) !== String(facultyId)) return false
      if (programId && String(subjectProgramMap.get(s.subjectId)) !== String(programId)) return false
      return true
    })
  }, [sessions, facultyId, programId, labFacultyMap, subjectProgramMap])

  const visibleLabs = useMemo(
    () => (statusFilter === "ALL" ? labs : labs.filter((l) => l.status === statusFilter)),
    [labs, statusFilter],
  )

  // A laboratory has no direct academic-program relationship — only via its
  // sessions. When a carrera is selected, scope the KPI summary to labs that
  // have at least one session (today) for that carrera.
  const programLabIds = useMemo(() => {
    if (!programId) return null
    return new Set(filteredSessions.map((s) => String(s.laboratoryId)))
  }, [programId, filteredSessions])

  const kpis = useMemo(() => {
    const scoped = programLabIds ? kpiLabs.filter((l) => programLabIds.has(String(l.id))) : kpiLabs
    const total = scoped.length
    const available = scoped.filter((l) => l.status === "ACTIVE" && !l.currentSession).length
    const occupied = scoped.filter((l) => Boolean(l.currentSession)).length
    const maintenance = scoped.filter((l) => l.status === "UNDER_MAINTENANCE").length
    return { total, available, occupied, maintenance }
  }, [kpiLabs, programLabIds])

  const countdown = Math.max(0, Math.ceil((REFRESH_MS - secondsAgo * 1000) / 1000))
  const selectedFaculty = faculties.find((f) => String(f.id) === String(facultyId))
  const selectedProgram = programs.find((p) => String(p.id) === String(programId))
  const hasMore = labs.length < totalElements
  const labGridStyle = { "--lab-columns": columns }

  const activeChips = []
  if (selectedFaculty) activeChips.push({ key: "faculty", label: `Facultad: ${selectedFaculty.name}`, clear: () => setFacultyId("") })
  if (selectedProgram) activeChips.push({ key: "program", label: `Carrera: ${selectedProgram.name}`, clear: () => setProgramId("") })
  if (!isToday) activeChips.push({ key: "date", label: `Fecha: ${selectedDate.toLocaleDateString("es-EC")}`, clear: () => setSelectedDate(new Date()) })
  if (statusFilter !== "ALL")
    activeChips.push({
      key: "status",
      label: STATUS_FILTERS.find((s) => s.value === statusFilter)?.label,
      clear: () => setStatusFilter("ALL"),
    })
  if (search) activeChips.push({ key: "search", label: `Buscar: "${search}"`, clear: () => setSearchInput("") })

  function clearAllFilters() {
    setFacultyId("")
    setProgramId("")
    setStatusFilter("ALL")
    setSearchInput("")
    setSelectedDate(new Date())
    setMobileFiltersOpen(false)
  }

  /* Filter controls, reused on the desktop header and the mobile drawer. */
  function renderFilterControls(variant) {
    const isHeader = variant === "header"
    const fieldClass = isHeader
      ? "h-9 rounded-lg border-0 bg-surface-container-low px-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary"
      : "h-11 w-full rounded-lg border border-outline-variant bg-surface-container-low px-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary/40"
    return (
      <>
        <select
          aria-label="Filtrar por facultad"
          value={facultyId}
          onChange={(e) => {
            setFacultyId(e.target.value)
            setProgramId("")
          }}
          className={fieldClass}
        >
          <option value="">Facultad: Todas</option>
          {faculties.map((f) => (
            <option key={f.id} value={f.id}>
              {f.name}
            </option>
          ))}
        </select>
        <select
          aria-label="Filtrar por carrera"
          value={programId}
          onChange={(e) => setProgramId(e.target.value)}
          disabled={!facultyId}
          className={`${fieldClass} disabled:cursor-not-allowed disabled:opacity-50`}
        >
          <option value="">Carrera: Todas</option>
          {programs.map((p) => (
            <option key={p.id} value={p.id}>
              {p.name}
            </option>
          ))}
        </select>
        <input
          aria-label="Filtrar por fecha"
          type="date"
          value={dateStr}
          onChange={(e) => setSelectedDate(e.target.value ? new Date(`${e.target.value}T00:00:00`) : new Date())}
          className={fieldClass}
        />
        <select
          aria-label="Filtrar por estado"
          value={statusFilter}
          onChange={(e) => setStatusFilter(e.target.value)}
          className={fieldClass}
        >
          {STATUS_FILTERS.map((s) => (
            <option key={s.value} value={s.value}>
              {s.label}
            </option>
          ))}
        </select>
      </>
    )
  }

  return (
    <div className="flex min-h-full flex-col bg-surface-container font-sans">
      {isOffline && (
        <div className="sticky top-0 z-50 flex items-center justify-center gap-2 bg-error px-4 py-2 text-white shadow-md">
          <WifiOff className="h-4 w-4 shrink-0" aria-hidden="true" />
          <span className="text-[11px] font-semibold">
            SIN CONEXIÓN: Los datos mostrados corresponden a la última sincronización local.
          </span>
        </div>
      )}

      {/* Header */}
      <header className="sticky top-0 z-30 flex flex-col bg-surface-container-lowest shadow-sm">
        <div className="flex items-center justify-between gap-3 px-4 py-2.5 md:px-6">
          <div className="flex min-w-0 items-center gap-6">
            <div className="flex flex-col leading-tight">
              <span className="text-xl font-bold text-primary">Labora</span>
              <span className="-mt-1 text-[10px] font-semibold uppercase tracking-widest text-primary/70">
                Universidad Central del Ecuador
              </span>
            </div>
          </div>

          <div className="flex items-center gap-3">
            <button
              type="button"
              onClick={() => setMobileFiltersOpen(true)}
              className="relative inline-flex items-center gap-1.5 rounded-lg bg-surface-container-low px-3 py-2 text-sm font-medium text-on-surface lg:hidden"
            >
              <Filter className="h-4 w-4" aria-hidden="true" />
              <span className="hidden sm:inline">Filtros</span>
              {activeChips.length > 0 && <span className="absolute -right-1 -top-1 h-2.5 w-2.5 rounded-full bg-error" />}
            </button>

            <button
              type="button"
              onClick={() => navigate("/login")}
              className="inline-flex items-center gap-2 rounded-lg bg-primary px-4 py-2 text-sm font-semibold text-white transition-colors hover:bg-primary/90"
            >
              <LogIn className="h-4 w-4" aria-hidden="true" />
              <span className="hidden sm:inline">Ingresar</span>
            </button>
          </div>
        </div>

        {activeChips.length > 0 && (
          <div className="overflow-x-auto bg-primary px-4 py-2 shadow-sm md:px-6">
            <div className="flex min-w-max items-center gap-2">
              <span className="mr-2 text-[11px] font-semibold uppercase text-white/90">Filtros activos:</span>
              {activeChips.map((chip) => (
                <button
                  key={chip.key}
                  type="button"
                  onClick={chip.clear}
                  className="flex items-center gap-1.5 rounded-full bg-white px-3 py-1 text-[11px] font-semibold text-primary shadow-sm"
                >
                  {chip.label}
                  <X className="h-3.5 w-3.5" aria-hidden="true" />
                </button>
              ))}
              <button type="button" onClick={clearAllFilters} className="ml-2 text-[11px] font-bold text-white hover:underline">
                Limpiar todo
              </button>
            </div>
          </div>
        )}
      </header>

      {/* Mobile filter drawer */}
      {mobileFiltersOpen && (
        <div className="fixed inset-0 z-40 lg:hidden">
          <div className="absolute inset-0 bg-black/40" onClick={() => setMobileFiltersOpen(false)} aria-hidden="true" />
          <div className="absolute right-0 top-0 flex h-full w-4/5 max-w-xs flex-col gap-4 bg-surface-container-lowest p-5 shadow-xl">
            <div className="flex items-center justify-between">
              <h2 className="text-base font-semibold text-on-surface">Filtros</h2>
              <button
                type="button"
                onClick={() => setMobileFiltersOpen(false)}
                className="rounded-lg p-1.5 text-on-surface-variant hover:bg-surface-container-low"
                aria-label="Cerrar filtros"
              >
                <X className="h-5 w-5" />
              </button>
            </div>
            <div className="relative">
              <Search className="pointer-events-none absolute left-3 top-1/2 h-[18px] w-[18px] -translate-y-1/2 text-on-surface-variant" aria-hidden="true" />
              <input
                type="text"
                value={searchInput}
                onChange={(e) => setSearchInput(e.target.value)}
                placeholder="Buscar laboratorio..."
                className="h-11 w-full rounded-lg border border-outline-variant bg-surface-container-low pl-9 pr-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary/40"
              />
            </div>
            <div className="flex flex-col gap-3">{renderFilterControls("drawer")}</div>
            {activeChips.length > 0 && (
              <button
                type="button"
                onClick={clearAllFilters}
                className="mt-auto inline-flex items-center justify-center gap-1 rounded-lg border border-primary/20 px-3 py-2 text-sm font-medium text-primary hover:bg-primary/5"
              >
                <X className="h-4 w-4" aria-hidden="true" />
                Limpiar filtros
              </button>
            )}
          </div>
        </div>
      )}

      <main className="mx-auto w-full max-w-[1440px] flex-1 px-4 py-6 md:px-6 md:py-8">
        <p className="mb-4 text-sm text-on-surface-variant md:hidden">{formatFullDate(now)}</p>

        {user && (
          <div className="mb-4 flex flex-wrap items-center justify-between gap-2 rounded-lg border border-primary/20 bg-primary/5 px-4 py-3">
            <p className="text-sm text-on-surface">
              Tienes una sesión activa como <span className="font-semibold">{user.role || user.rol || "Administrador"}</span>
            </p>
            <button
              type="button"
              onClick={() => navigate("/dashboard")}
              className="inline-flex items-center gap-1 rounded-lg bg-primary px-3 py-1.5 text-sm font-semibold text-white transition-colors hover:bg-primary/90"
            >
              Ir al Dashboard <ArrowRight className="h-4 w-4" aria-hidden="true" />
            </button>
          </div>
        )}

        {error && (
          <div className="mb-4 flex items-center gap-2 rounded-lg bg-error/10 px-4 py-3 text-error">
            <AlertCircle className="h-5 w-5 shrink-0" aria-hidden="true" />
            <p className="text-sm">No se pudo conectar con el servidor. Reintentando en {countdown} segundos...</p>
          </div>
        )}

        {/* Operational summary */}
        <section className={`mb-8 grid grid-cols-1 gap-4 ${showSummary ? "xl:grid-cols-[1fr_280px]" : ""}`}>
          {showSummary && (
          <div className="rounded-xl border border-outline-variant/30 bg-surface-container-lowest p-4 shadow-sm">
            <div className="mb-3 flex flex-wrap items-center justify-between gap-2">
              <div>
                <p className="text-[11px] font-semibold uppercase tracking-wide text-on-surface-variant">
                  Resumen operativo
                </p>
                <h2 className="text-lg font-semibold text-on-surface">
                  Laboratorios {selectedFaculty ? `- ${selectedFaculty.name}` : ""}
                </h2>
              </div>
              {kpis.maintenance > 0 && (
                <span className="rounded-full bg-error/10 px-2.5 py-1 text-xs font-semibold text-error">
                  Incidencias detectadas
                </span>
              )}
              <button
                type="button"
                onClick={() => setShowSummary(false)}
                className="inline-flex h-8 items-center gap-1.5 rounded-lg border border-outline-variant px-2.5 text-xs font-semibold text-primary hover:bg-primary/5"
              >
                <EyeOff className="h-3.5 w-3.5" aria-hidden="true" />
                Ocultar
              </button>
            </div>
            <div className="grid grid-cols-2 gap-3 lg:grid-cols-4">
              <div className="rounded-lg border-l-4 border-primary bg-surface-container-low px-3 py-2">
                <p className="text-[10px] font-bold uppercase text-on-surface-variant">Total</p>
                <p className="text-2xl font-bold text-on-surface">{kpis.total}</p>
                <p className="text-xs text-on-surface-variant">Unidades</p>
              </div>
              <div className="rounded-lg border-l-4 border-green-500 bg-green-50 px-3 py-2">
                <p className="text-[10px] font-bold uppercase text-green-700">Disponibles</p>
                <p className="text-2xl font-bold text-green-700">{kpis.available}</p>
                <p className="flex items-center gap-1 text-xs font-medium text-green-700">
                  <span className="h-1.5 w-1.5 animate-pulse rounded-full bg-green-500" /> Estado óptimo
                </p>
              </div>
              <div className="rounded-lg border-l-4 border-amber-500 bg-amber-50 px-3 py-2">
                <p className="text-[10px] font-bold uppercase text-amber-700">En sesión</p>
                <p className="text-2xl font-bold text-amber-700">{kpis.occupied}</p>
                <p className="text-xs text-amber-700">Labs ocupados</p>
              </div>
              <div className="rounded-lg border-l-4 border-error bg-error/5 px-3 py-2">
                <p className="text-[10px] font-bold uppercase text-error">Mantenimiento</p>
                <p className="text-2xl font-bold text-error">{kpis.maintenance}</p>
                <p className="text-xs text-error/80">Labs afectados</p>
              </div>
            </div>
          </div>
          )}
          <div className={`rounded-xl bg-primary p-4 text-white shadow-sm ring-1 ring-primary/20 ${showSummary ? "" : "text-center"}`}>
            <div className="flex items-start justify-between gap-2">
              <p className="text-[11px] font-semibold uppercase tracking-wide text-white/70">Hora actual</p>
              {!showSummary && (
                <button
                  type="button"
                  onClick={() => setShowSummary(true)}
                  className="inline-flex h-7 items-center gap-1 rounded-md bg-white/10 px-2 text-xs font-semibold text-white hover:bg-white/20"
                >
                  <ChevronDown className="h-3.5 w-3.5" aria-hidden="true" />
                  Resumen
                </button>
              )}
            </div>
            <p className="mt-2 font-mono text-4xl font-bold leading-none tabular-nums">{formatClock(now)}</p>
            <p className="mt-3 flex items-center gap-1.5 text-sm font-medium text-white/80">
              <RefreshCw className={`h-4 w-4 ${spinning ? "animate-spin" : ""}`} aria-hidden="true" />
              {lastUpdated ? `Actualizado hace ${secondsAgo} seg.` : "Sin sincronizar"}
            </p>
          </div>
        </section>

        {/* Lab grid */}
        <section className="mb-12">
          <div className="mb-4 flex flex-wrap items-center justify-between gap-3">
            <div className="min-w-0">
              <h2 className="text-2xl font-semibold text-on-surface">
                Laboratorios {selectedFaculty ? `- ${selectedFaculty.name}` : ""}
              </h2>
            </div>
            <div className="flex flex-wrap items-center justify-end gap-2">
              <button
                type="button"
                onClick={() => setShowLabs((value) => !value)}
                className="inline-flex h-9 items-center gap-1.5 rounded-lg border border-outline-variant bg-surface-container-lowest px-3 text-sm font-semibold text-primary hover:bg-primary/5"
              >
                {showLabs ? <EyeOff className="h-4 w-4" aria-hidden="true" /> : <ChevronDown className="h-4 w-4" aria-hidden="true" />}
                {showLabs ? "Ocultar" : "Mostrar"}
              </button>
              {showLabs && (
                <>
                  <div className="flex gap-1 rounded-lg bg-surface-container-low p-1">
                    <button
                      type="button"
                      onClick={() => setView("grid")}
                      aria-pressed={view === "grid"}
                      className={`rounded-md p-2 transition-colors ${view === "grid" ? "bg-surface-container-lowest text-primary shadow-sm" : "text-on-surface-variant"}`}
                      aria-label="Vista de cuadrícula"
                    >
                      <LayoutGrid className="h-5 w-5" aria-hidden="true" />
                    </button>
                    <button
                      type="button"
                      onClick={() => setView("list")}
                      aria-pressed={view === "list"}
                      className={`rounded-md p-2 transition-colors ${view === "list" ? "bg-surface-container-lowest text-primary shadow-sm" : "text-on-surface-variant"}`}
                      aria-label="Vista de lista"
                    >
                      <List className="h-5 w-5" aria-hidden="true" />
                    </button>
                  </div>
                  {view === "grid" && (
                    <div className="flex h-9 items-center gap-2 rounded-lg bg-surface-container-low px-3">
                      <span className="text-xs font-semibold text-on-surface-variant">Columnas</span>
                      <input
                        type="range"
                        min="2"
                        max="5"
                        step="1"
                        value={columns}
                        onChange={(event) => setColumns(Number(event.target.value))}
                        className="w-24 accent-primary"
                        aria-label="Cantidad de columnas"
                      />
                      <span className="w-4 text-right text-xs font-bold text-primary">{columns}</span>
                    </div>
                  )}
                </>
              )}
            </div>
          </div>

          {showLabs && (
            <div className="mb-4 rounded-xl border border-outline-variant/30 bg-surface-container-lowest p-3 shadow-sm">
              <div className="grid gap-3 lg:grid-cols-[minmax(180px,260px)_repeat(4,minmax(0,1fr))]">
                <div className="relative">
                  <Search className="pointer-events-none absolute left-3 top-1/2 h-[18px] w-[18px] -translate-y-1/2 text-on-surface-variant" aria-hidden="true" />
                  <input
                    type="text"
                    value={searchInput}
                    onChange={(e) => setSearchInput(e.target.value)}
                    placeholder="Buscar laboratorio..."
                    className="h-9 w-full rounded-lg border-0 bg-surface-container-low pl-9 pr-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary"
                  />
                </div>
                {renderFilterControls("header")}
              </div>
            </div>
          )}

          {showLabs && (
            loading ? (
              <div className="grid grid-cols-1 gap-4 md:grid-cols-2 lg:[grid-template-columns:repeat(var(--lab-columns),minmax(0,1fr))]" style={labGridStyle}>
                {Array.from({ length: 6 }).map((_, i) => (
                  <LabCardSkeleton key={i} />
                ))}
              </div>
            ) : visibleLabs.length === 0 ? (
              <div className="flex flex-col items-center justify-center gap-3 rounded-xl bg-surface-container-lowest py-16 text-center shadow-sm">
                <Monitor className="h-12 w-12 text-on-surface-variant" aria-hidden="true" />
                <p className="text-on-surface-variant">
                  {activeChips.length > 0
                    ? "No hay laboratorios que coincidan con los filtros seleccionados."
                    : "No hay laboratorios registrados en el sistema."}
                </p>
              </div>
            ) : view === "grid" ? (
              <div className="grid grid-cols-1 gap-4 md:grid-cols-2 lg:[grid-template-columns:repeat(var(--lab-columns),minmax(0,1fr))]" style={labGridStyle}>
                {visibleLabs.map((lab) => (
                  <PublicLabCard
                    key={lab.id}
                    lab={lab}
                    categoryName={categoryNameFor(lab.categoryId)}
                    selectedDate={selectedDate}
                    sessions={filteredSessions.filter((session) => String(session.laboratoryId) === String(lab.id))}
                    incidentTypes={incidentTypes}
                    fetchInventory={fetchLabInventory}
                    fetchIncidents={fetchLabIncidents}
                    fetchImages={fetchLabImages}
                  />
                ))}
              </div>
            ) : (
              <div className="flex flex-col gap-3">
                {visibleLabs.map((lab) => (
                  <PublicLabListRow key={lab.id} lab={lab} categoryName={categoryNameFor(lab.categoryId)} onOpen={() => setView("grid")} />
                ))}
              </div>
            )
          )}

          {showLabs && !loading && hasMore && (
            <div className="mt-10 flex justify-center">
              <button
                type="button"
                onClick={() => {
                  setLoadingMore(true)
                  setVisibleCount((c) => c + PAGE_SIZE)
                }}
                disabled={loadingMore}
                className="flex items-center gap-2 rounded-xl bg-surface-container-high px-8 py-3 text-sm font-bold text-primary transition-colors hover:bg-outline-variant/30 disabled:opacity-60"
              >
                {loadingMore ? "Cargando..." : `Cargar más laboratorios (${labs.length} de ${totalElements})`}
              </button>
            </div>
          )}
        </section>

        {/* Today's schedule */}
        <section className="rounded-xl bg-surface-container-lowest p-4 shadow-sm md:p-6">
          <div className="mb-4 flex flex-wrap items-center justify-between gap-3">
            <div>
              <h2 className="text-xl font-semibold text-on-surface">
                Cronograma del día {selectedFaculty ? `— ${selectedFaculty.name}` : ""}
              </h2>
              <p className="text-sm text-on-surface-variant">{formatFullDate(selectedDate)}</p>
            </div>
            <button
              type="button"
              onClick={() => setShowSchedule((value) => !value)}
              className="inline-flex h-9 items-center gap-1.5 rounded-lg border border-outline-variant bg-surface-container-lowest px-3 text-sm font-semibold text-primary hover:bg-primary/5"
            >
              {showSchedule ? <EyeOff className="h-4 w-4" aria-hidden="true" /> : <ChevronDown className="h-4 w-4" aria-hidden="true" />}
              {showSchedule ? "Ocultar" : "Mostrar"}
            </button>
          </div>
          {showSchedule && (
            loading ? (
              <div className="h-40 animate-pulse rounded-xl bg-surface-container-highest" />
            ) : (
              <TodayScheduleTable sessions={filteredSessions} nowHM={hm(now)} />
            )
          )}
        </section>
      </main>

      {/* Footer */}
      <footer className="border-t border-outline-variant bg-surface-container-high">
        <div className="mx-auto flex max-w-[1440px] flex-col items-center justify-between gap-3 px-4 py-6 text-sm text-on-surface-variant md:flex-row md:px-6">
          <div className="flex items-center gap-3">
            <span className="flex h-8 w-8 items-center justify-center rounded bg-primary text-[13px] font-bold text-white">UCE</span>
            <p>© 2026 Universidad Central del Ecuador — Sistema de gestión de laboratorios Labora</p>
          </div>
        </div>
      </footer>
    </div>
  )
}
