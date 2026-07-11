import { useEffect, useState } from "react"
import {
  Wrench,
  Lock,
  CheckCircle,
  ChevronDown,
  Monitor,
  AlertTriangle,
  FileText,
  Mail,
  MapPin,
  Router,
  ImageOff,
  ImagePlus,
  ArrowRight,
  CalendarDays,
  Clock,
  Users,
  X,
} from "lucide-react"
import { publicRequest } from "../../lib/publicApi"
import {
  typeMeta,
  hasEquipment,
  getInitials,
  getAvatarColor,
  priorityMeta,
  severityMeta,
  INCIDENT_STATUS_LABEL,
  EQUIPMENT_STATUS_LABEL,
  shortDate,
  isOvercapacity,
  formatLocation,
  teacherAttendanceMeta,
} from "../../lib/labUi"
import { WorkstationGrid, WorkstationLegend } from "../../components/WorkstationGrid"

const TABS = [
  { key: "fotos", label: "Fotos" },
  { key: "ubicacion", label: "Ubicación" },
  { key: "puestos", label: "Puestos" },
  { key: "equipos", label: "Equipos" },
  { key: "incidencias", label: "Incidentes" },
]

const INCIDENT_STATUS_FILTERS = [
  { value: "ALL", label: "Todos" },
  { value: "OPEN", label: "Abiertos" },
  { value: "IN_PROGRESS", label: "En proceso" },
  { value: "RESOLVED", label: "Resueltos" },
  { value: "CLOSED", label: "Cerrados" },
]

const INCIDENTS_PAGE_SIZE = 3

function occupancyColor(pct, overcapacity) {
  if (overcapacity) return "#BA1A1A"
  if (pct > 85) return "#DC2626"
  if (pct >= 60) return "#D97706"
  return "#16A34A"
}

function formatLongDate(date) {
  if (!date) return "Fecha seleccionada"
  const value = date instanceof Date ? date : new Date(date)
  if (Number.isNaN(value.getTime())) return "Fecha seleccionada"
  const label = value.toLocaleDateString("es-EC", {
    weekday: "long",
    day: "numeric",
    month: "long",
    year: "numeric",
  })
  return label.charAt(0).toUpperCase() + label.slice(1)
}

function sessionStatusMeta(session, nowHM) {
  if (session.status === "IN_PROGRESS") {
    return {
      label: "En curso",
      container: "border-primary bg-primary/5",
      badge: "bg-primary text-white",
      muted: false,
    }
  }
  if (session.status === "CANCELLED") {
    return {
      label: "Cancelada",
      container: "border-error/30 bg-error/5 opacity-55",
      badge: "bg-error/10 text-error",
      muted: true,
    }
  }
  if (session.status === "FINISHED" || (session.endTime && session.endTime < nowHM)) {
    return {
      label: "Finalizada",
      container: "border-outline-variant bg-surface-container-low opacity-55",
      badge: "bg-surface-container-highest text-on-surface-variant",
      muted: true,
    }
  }
  return {
    label: "Programada",
    container: "border-outline-variant/40 bg-surface-container-lowest",
    badge: "bg-secondary-container/50 text-primary",
    muted: false,
  }
}

/** Status pill shown over the cover image: label + tone. */
function statusPill(lab) {
  if (lab.status === "UNDER_MAINTENANCE") return { label: "MANTENIMIENTO", className: "bg-error/90" }
  if (lab.status === "CLOSED") return { label: "CERRADA", className: "bg-on-surface-variant/90" }
  if (lab.currentSession) return { label: "OCUPADO", className: "bg-amber-600/90" }
  return { label: "DISPONIBLE", className: "bg-green-600/90" }
}

function LabScheduleModal({ lab, sessions, selectedDate, nowHM, onClose }) {
  const location = formatLocation(lab)
  const sortedSessions = [...(sessions || [])].sort((a, b) => String(a.startTime).localeCompare(String(b.startTime)))

  return (
    <div className="fixed inset-0 z-50 flex items-end justify-center bg-black/40 p-4 backdrop-blur-sm sm:items-center" onClick={onClose}>
      <div
        className="max-h-[90vh] w-full max-w-2xl overflow-hidden rounded-xl bg-surface-container-lowest shadow-xl"
        onClick={(event) => event.stopPropagation()}
      >
        <div className="flex items-start justify-between gap-4 border-b border-outline-variant/30 px-5 py-4">
          <div className="min-w-0">
            <p className="font-mono text-xs text-on-surface-variant">{lab.code}</p>
            <h3 className="truncate text-lg font-semibold text-on-surface">{lab.name}</h3>
            <p className="text-sm text-on-surface-variant">
              {location || "Ubicacion no registrada"} - Capacidad {lab.capacity}
            </p>
          </div>
          <button
            type="button"
            onClick={onClose}
            className="rounded-lg p-2 text-on-surface-variant hover:bg-surface-container-low"
            aria-label="Cerrar horario"
          >
            <X className="h-5 w-5" aria-hidden="true" />
          </button>
        </div>

        <div className="border-b border-outline-variant/20 bg-surface-container-low px-5 py-3">
          <div className="flex items-center gap-2 text-sm font-semibold text-primary">
            <CalendarDays className="h-4 w-4" aria-hidden="true" />
            {formatLongDate(selectedDate)}
          </div>
          <p className="mt-1 text-xs text-on-surface-variant">
            Vista publica del horario del laboratorio para la fecha seleccionada.
          </p>
        </div>

        <div className="max-h-[56vh] overflow-y-auto p-5">
          {sortedSessions.length === 0 ? (
            <div className="flex flex-col items-center justify-center gap-2 rounded-xl border border-dashed border-outline-variant/60 py-10 text-center">
              <CalendarDays className="h-9 w-9 text-on-surface-variant/60" aria-hidden="true" />
              <p className="text-sm font-medium text-on-surface">Sin sesiones para esta fecha</p>
              <p className="max-w-sm text-xs text-on-surface-variant">
                Este laboratorio no tiene clases registradas en el dia seleccionado.
              </p>
            </div>
          ) : (
            <div className="space-y-3">
              {sortedSessions.map((session) => {
                const meta = sessionStatusMeta(session, nowHM)
                return (
                  <div key={session.id} className={`rounded-xl border px-4 py-3 ${meta.container}`}>
                    <div className="flex flex-col gap-3 sm:flex-row sm:items-start sm:justify-between">
                      <div className="min-w-0">
                        <div className="mb-1 flex flex-wrap items-center gap-2">
                          <span className="font-mono text-sm font-semibold text-primary">
                            {session.startTime} - {session.endTime}
                          </span>
                          <span className={`rounded-full px-2 py-0.5 text-[11px] font-bold ${meta.badge}`}>
                            {meta.label}
                          </span>
                        </div>
                        <p className={`text-sm font-semibold ${meta.muted ? "text-on-surface-variant" : "text-on-surface"}`}>
                          {session.subject || "Materia no registrada"}
                        </p>
                        <p className="mt-1 text-xs text-on-surface-variant">
                          {session.teacher || "Docente no registrado"}
                        </p>
                      </div>
                      <div className="flex shrink-0 flex-wrap gap-2 text-xs text-on-surface-variant">
                        <span className="inline-flex items-center gap-1 rounded-lg bg-surface-container-low px-2 py-1">
                          <Clock className="h-3.5 w-3.5" aria-hidden="true" />
                          {session.status}
                        </span>
                        <span className="inline-flex items-center gap-1 rounded-lg bg-surface-container-low px-2 py-1">
                          <Users className="h-3.5 w-3.5" aria-hidden="true" />
                          {session.totalStudents ?? session.registeredStudentCount ?? 0}
                        </span>
                      </div>
                    </div>
                  </div>
                )
              })}
            </div>
          )}
        </div>
      </div>
    </div>
  )
}

const MAX_REPORT_PHOTOS = 3

function IncidentReportModal({ lab, inventory, incidentTypes, onClose, onCreated }) {
  const [reportMode, setReportMode] = useState("INCIDENT")
  const [form, setForm] = useState({
    institutionalEmail: "",
    workstationId: "",
    equipmentId: "",
    description: "",
    severity: "MINOR",
    priority: "MEDIUM",
  })
  const [photos, setPhotos] = useState([]) // [{ file, previewUrl }]
  const [submitting, setSubmitting] = useState(false)
  const [message, setMessage] = useState("")
  const isRequest = reportMode === "REQUEST"
  const expectedTypeName = isRequest ? "Solicitud" : "Incidencia"
  const selectedIncidentType =
    incidentTypes.find((type) => String(type.name || "").toLowerCase() === expectedTypeName.toLowerCase()) ||
    incidentTypes.find((type) => String(type.name || "").toLowerCase().includes(expectedTypeName.toLowerCase())) ||
    incidentTypes[0]

  function updateField(field, value) {
    setForm((current) => ({
      ...current,
      [field]: value,
      ...(field === "workstationId" ? { equipmentId: "" } : {}),
    }))
    setMessage("")
  }

  // Revoke the object URLs used for local previews once the modal unmounts.
  useEffect(() => {
    return () => {
      photos.forEach((p) => URL.revokeObjectURL(p.previewUrl))
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [])

  function addPhotos(event) {
    const files = Array.from(event.target.files || [])
    event.target.value = ""
    if (!files.length) return
    setPhotos((prev) =>
      [...prev, ...files.map((file) => ({ file, previewUrl: URL.createObjectURL(file) }))].slice(0, MAX_REPORT_PHOTOS),
    )
  }

  function removePhoto(index) {
    setPhotos((prev) => {
      const removed = prev[index]
      if (removed) URL.revokeObjectURL(removed.previewUrl)
      return prev.filter((_, i) => i !== index)
    })
  }

  async function submit(event) {
    event.preventDefault()
    const email = form.institutionalEmail.trim()
    if (!email) {
      setMessage("El correo institucional es obligatorio.")
      return
    }
    if (!form.description.trim()) {
      setMessage(isRequest ? "La descripción de la solicitud es obligatoria." : "La descripción de la incidencia es obligatoria.")
      return
    }

    setSubmitting(true)
    try {
      const created = await publicRequest("/public/incidents", {
        method: "POST",
        body: {
          laboratoryId: lab.id,
          equipmentId: form.equipmentId || null,
          workstationId: form.workstationId || null,
          typeId: selectedIncidentType?.id,
          description: form.description.trim(),
          severity: form.severity,
          priority: form.priority,
          institutionalEmail: email,
          reportKind: reportMode,
        },
      })

      if (photos.length > 0 && created?.id) {
        for (const { file } of photos) {
          try {
            const fd = new FormData()
            fd.append("file", file)
            await publicRequest(`/public/incidents/${created.id}/images`, { method: "POST", body: fd })
          } catch {
            // Best-effort: the report itself was already registered successfully.
          }
        }
      }

      onCreated(created)
      setMessage(isRequest ? "Solicitud registrada correctamente." : "Incidencia registrada correctamente.")
      setTimeout(onClose, 700)
    } catch (error) {
      setMessage(error.message || (isRequest ? "No se pudo registrar la solicitud." : "No se pudo registrar la incidencia."))
    } finally {
      setSubmitting(false)
    }
  }

  return (
    <div className="fixed inset-0 z-50 flex items-end justify-center bg-black/45 p-4 backdrop-blur-sm sm:items-center" onClick={onClose}>
      <form
        className="max-h-[90vh] w-full max-w-lg overflow-y-auto rounded-xl bg-surface-container-lowest p-4 shadow-xl"
        onClick={(event) => event.stopPropagation()}
        onSubmit={submit}
      >
        <div className="mb-4 flex items-start justify-between gap-3">
          <div>
            <p className="text-[11px] font-bold uppercase tracking-wide text-error">Reporte público</p>
            <h3 className="text-lg font-semibold text-on-surface">
              {isRequest ? "Registrar solicitud" : "Registrar incidencia"}
            </h3>
            <p className="text-xs text-on-surface-variant">{lab.code} - {lab.name}</p>
          </div>
          <button type="button" onClick={onClose} className="rounded-lg p-2 text-on-surface-variant hover:bg-surface-container-low" aria-label="Cerrar formulario">
            <X className="h-5 w-5" aria-hidden="true" />
          </button>
        </div>

        <div className="space-y-3">
          <div className="grid grid-cols-2 gap-2">
            <button
              type="button"
              onClick={() => {
                setReportMode("INCIDENT")
                setMessage("")
              }}
              className={`rounded-xl border px-3 py-3 text-left transition ${
                !isRequest
                  ? "border-primary bg-primary/10 text-primary"
                  : "border-outline-variant bg-surface-container-low text-on-surface-variant hover:bg-surface-container-high"
              }`}
            >
              <span className="block text-sm font-bold">Incidencia</span>
              <span className="mt-1 block text-[11px]">Falla, daño o problema operativo.</span>
            </button>
            <button
              type="button"
              onClick={() => {
                setReportMode("REQUEST")
                setMessage("")
              }}
              className={`rounded-xl border px-3 py-3 text-left transition ${
                isRequest
                  ? "border-primary bg-primary/10 text-primary"
                  : "border-outline-variant bg-surface-container-low text-on-surface-variant hover:bg-surface-container-high"
              }`}
            >
              <span className="block text-sm font-bold">Solicitud</span>
              <span className="mt-1 block text-[11px]">Pedido de apoyo, revisión o mantenimiento.</span>
            </button>
          </div>

          <label className="block">
            <span className="mb-1 flex items-center gap-1.5 text-xs font-semibold text-on-surface-variant">
              <Mail className="h-3.5 w-3.5" aria-hidden="true" />
              Correo institucional
            </span>
            <input
              type="email"
              value={form.institutionalEmail}
              onChange={(event) => updateField("institutionalEmail", event.target.value)}
              placeholder="nombre.apellido@uce.edu.ec"
              className="h-10 w-full rounded-lg border border-outline-variant bg-surface-container-low px-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary"
              required
            />
          </label>

          <div className="grid gap-3 sm:grid-cols-3">
            <label className="block">
              <span className="mb-1 block text-xs font-semibold text-on-surface-variant">Tipo</span>
              <input
                type="text"
                value={selectedIncidentType?.name || expectedTypeName}
                readOnly
                className="h-10 w-full rounded-lg border border-outline-variant bg-surface-container-high px-3 text-sm font-semibold text-on-surface-variant outline-none"
              />
            </label>
            <label className="block">
              <span className="mb-1 block text-xs font-semibold text-on-surface-variant">Severidad</span>
              <select
                value={form.severity}
                onChange={(event) => updateField("severity", event.target.value)}
                className="h-10 w-full rounded-lg border border-outline-variant bg-surface-container-low px-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary"
              >
                <option value="MINOR">Menor</option>
                <option value="MAJOR">Mayor</option>
                <option value="CRITICAL">Crítica</option>
              </select>
            </label>
            <label className="block">
              <span className="mb-1 block text-xs font-semibold text-on-surface-variant">Prioridad</span>
              <select
                value={form.priority}
                onChange={(event) => updateField("priority", event.target.value)}
                className="h-10 w-full rounded-lg border border-outline-variant bg-surface-container-low px-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary"
              >
                <option value="LOW">Baja</option>
                <option value="MEDIUM">Media</option>
                <option value="HIGH">Alta</option>
                <option value="CRITICAL">Crítica</option>
              </select>
            </label>
          </div>

          <div className="grid gap-3 sm:grid-cols-2">
            <label className="block">
              <span className="mb-1 block text-xs font-semibold text-on-surface-variant">Puesto</span>
              <select
                value={form.workstationId}
                onChange={(event) => updateField("workstationId", event.target.value)}
                className="h-10 w-full rounded-lg border border-outline-variant bg-surface-container-low px-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary"
              >
                <option value="">Sin puesto específico</option>
                {(inventory?.workstations || []).map((workstation) => (
                  <option key={workstation.id} value={workstation.id}>
                    {workstation.code} - Fila {workstation.rowNumber}, columna {workstation.columnNumber}
                  </option>
                ))}
              </select>
            </label>
            <label className="block">
              <span className="mb-1 block text-xs font-semibold text-on-surface-variant">Equipo</span>
              <select
                value={form.equipmentId}
                onChange={(event) => updateField("equipmentId", event.target.value)}
                className="h-10 w-full rounded-lg border border-outline-variant bg-surface-container-low px-3 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary"
              >
                <option value="">Sin equipo específico</option>
                {(inventory?.devices || [])
                  .filter((device) => !form.workstationId || String(device.workstationId) === String(form.workstationId))
                  .map((device) => (
                    <option key={device.id} value={device.id}>
                      {device.code} - {device.name}
                    </option>
                  ))}
              </select>
            </label>
          </div>

          <label className="block">
            <span className="mb-1 flex items-center gap-1.5 text-xs font-semibold text-on-surface-variant">
              <FileText className="h-3.5 w-3.5" aria-hidden="true" />
              {isRequest ? "Detalle de la solicitud" : "Descripción"}
            </span>
            <textarea
              value={form.description}
              onChange={(event) => updateField("description", event.target.value)}
              rows={4}
              placeholder={
                isRequest
                  ? "Describe qué necesitas solicitar, ubicación aproximada y cualquier detalle útil."
                  : "Describe lo ocurrido, ubicación aproximada y cualquier detalle útil."
              }
              className="w-full resize-none rounded-lg border border-outline-variant bg-surface-container-low px-3 py-2 text-sm text-on-surface outline-none focus:ring-2 focus:ring-primary"
              required
            />
          </label>

          <div className="block">
            <span className="mb-1 flex items-center gap-1.5 text-xs font-semibold text-on-surface-variant">
              <ImagePlus className="h-3.5 w-3.5" aria-hidden="true" />
              Fotos (opcional, máx. {MAX_REPORT_PHOTOS})
            </span>
            {photos.length > 0 && (
              <div className="mb-2 grid grid-cols-3 gap-2">
                {photos.map((p, index) => (
                  <div key={p.previewUrl} className="group relative aspect-square overflow-hidden rounded-lg border border-outline-variant">
                    <img src={p.previewUrl} alt={p.file.name} className="h-full w-full object-cover" />
                    <button
                      type="button"
                      onClick={() => removePhoto(index)}
                      className="absolute right-1 top-1 flex h-5 w-5 items-center justify-center rounded-full bg-black/60 text-white opacity-0 transition-opacity group-hover:opacity-100"
                      aria-label="Quitar foto"
                    >
                      <X className="h-3 w-3" aria-hidden="true" />
                    </button>
                  </div>
                ))}
              </div>
            )}
            {photos.length < MAX_REPORT_PHOTOS && (
              <label className="flex h-10 w-full cursor-pointer items-center justify-center gap-1.5 rounded-lg border border-dashed border-outline-variant bg-surface-container-low text-xs font-semibold text-on-surface-variant hover:bg-surface-container-high">
                <ImagePlus className="h-3.5 w-3.5" aria-hidden="true" />
                Agregar foto
                <input type="file" accept="image/jpeg,image/png,image/webp" multiple className="hidden" onChange={addPhotos} />
              </label>
            )}
          </div>

          {message && (
            <p className={`rounded-lg px-3 py-2 text-xs font-semibold ${message.includes("correctamente") ? "bg-green-50 text-green-700" : "bg-error/10 text-error"}`}>
              {message}
            </p>
          )}
        </div>

        <div className="mt-4 flex justify-end gap-2">
          <button type="button" onClick={onClose} className="h-9 rounded-lg px-3 text-sm font-semibold text-on-surface-variant hover:bg-surface-container-low">
            Cancelar
          </button>
          <button type="submit" disabled={submitting} className="h-9 rounded-lg bg-error px-4 text-sm font-bold text-white hover:bg-error/90 disabled:opacity-60">
            {submitting ? "Enviando..." : isRequest ? "Registrar solicitud" : "Registrar incidencia"}
          </button>
        </div>
      </form>
    </div>
  )
}

function IncidentHistoryModal({ incident, onClose }) {
  if (!incident) return null
  const steps = [
    {
      title: "Incidencia registrada",
      detail: incident.description,
      date: incident.createdAt || incident.date,
    },
    {
      title: `Estado actual: ${INCIDENT_STATUS_LABEL[incident.status] || incident.status}`,
      detail: incident.solution || "Sin solucion registrada todavia.",
      date: incident.updatedAt || incident.createdAt || incident.date,
    },
  ]

  return (
    <div className="fixed inset-0 z-50 flex items-end justify-center bg-black/45 p-4 backdrop-blur-sm sm:items-center" onClick={onClose}>
      <div className="w-full max-w-md rounded-xl bg-surface-container-lowest p-4 shadow-xl" onClick={(event) => event.stopPropagation()}>
        <div className="mb-4 flex items-start justify-between gap-3">
          <div>
            <p className="text-[11px] font-bold uppercase tracking-wide text-primary">{incident.code}</p>
            <h3 className="text-lg font-semibold text-on-surface">Evolución de incidencia</h3>
          </div>
          <button type="button" onClick={onClose} className="rounded-lg p-2 text-on-surface-variant hover:bg-surface-container-low" aria-label="Cerrar historial">
            <X className="h-5 w-5" aria-hidden="true" />
          </button>
        </div>
        <div className="space-y-3">
          {steps.map((step, index) => (
            <div key={`${step.title}-${index}`} className="relative border-l-2 border-primary/30 pl-4">
              <span className="absolute -left-[5px] top-1.5 h-2 w-2 rounded-full bg-primary" />
              <p className="text-sm font-bold text-on-surface">{step.title}</p>
              <p className="mt-1 text-sm text-on-surface-variant">{step.detail}</p>
              <p className="mt-1 text-[11px] font-medium text-on-surface-variant">{shortDate(step.date)}</p>
            </div>
          ))}
        </div>
        <p className="mt-4 rounded-lg bg-surface-container-low px-3 py-2 text-xs text-on-surface-variant">
          El contrato actual expone el estado vigente. Cuando el backend publique historial de transiciones, esta vista mostrara cada cambio registrado.
        </p>
      </div>
    </div>
  )
}

/**
 * Public kiosk laboratory card — "Corporate Modern" redesign (DESIGN.md / code.html).
 * Mobile-first: single column by default, the parent grid widens it on md/lg.
 *
 * props:
 *  - lab: laboratory status object (see /public/laboratories/status)
 *  - categoryName: resolved laboratory category name
 *  - fetchInventory(labId), fetchIncidents(labId), fetchImages(labId): lazy loaders
 */
export function PublicLabCard({ lab, categoryName, selectedDate, sessions = [], incidentTypes = [], fetchInventory, fetchIncidents, fetchImages }) {
  const [expanded, setExpanded] = useState(false)
  const [tab, setTab] = useState("fotos")
  const [inv, setInv] = useState(null)
  const [incidents, setIncidents] = useState(null)
  const [images, setImages] = useState(null)
  const [loadingInv, setLoadingInv] = useState(false)
  const [loadingInc, setLoadingInc] = useState(false)
  const [loadingImg, setLoadingImg] = useState(false)
  const [selectedWs, setSelectedWs] = useState(null)
  const [scheduleOpen, setScheduleOpen] = useState(false)
  const [incidentFormOpen, setIncidentFormOpen] = useState(false)
  const [selectedIncident, setSelectedIncident] = useState(null)
  const [lightboxImage, setLightboxImage] = useState(null)
  const [incidentStatusFilter, setIncidentStatusFilter] = useState("ALL")
  const [incidentPage, setIncidentPage] = useState(1)

  const t = typeMeta(categoryName)
  const TypeIcon = t.Icon
  const session = lab.currentSession
  const next = lab.nextSession
  const canEquip = hasEquipment(categoryName)
  const overcapacity = isOvercapacity(lab)
  const location = formatLocation(lab)
  const pill = statusPill(lab)

  const invSummary = lab.inventorySummary
  const incSummary = lab.incidentSummary
  const activeIncidents = incSummary ? incSummary.openIncidents + incSummary.inProgressIncidents : 0
  const hasCritical = incSummary ? incSummary.criticalIncidents > 0 : false

  const pct =
    session && lab.capacity ? Math.min(999, Math.round((session.attendedStudentCount / lab.capacity) * 100)) : 0
  const barPct = Math.min(100, pct)
  // "Disponibles" counts actual usable puestos (ACTIVE workstations), not
  // the raw room capacity — a seat under maintenance or inactive was never
  // really available, even when nobody is using the lab right now.
  const workingWorkstations = invSummary ? invSummary.availableWorkstations : lab.capacity
  const availableSeats = session ? Math.max(0, workingWorkstations - session.attendedStudentCount) : null

  async function loadTab(which) {
    if (which === "fotos" && images == null && fetchImages) {
      setLoadingImg(true)
      try {
        setImages(await fetchImages(lab.id))
      } catch {
        setImages([])
      } finally {
        setLoadingImg(false)
      }
    }
    if (which === "puestos" && canEquip && inv == null && fetchInventory) {
      setLoadingInv(true)
      try {
        setInv(await fetchInventory(lab.id))
      } catch {
        setInv({ workstations: [], devices: [] })
      } finally {
        setLoadingInv(false)
      }
    }
    if (which === "equipos" && inv == null && fetchInventory) {
      setLoadingInv(true)
      try {
        setInv(await fetchInventory(lab.id))
      } catch {
        setInv({ workstations: [], devices: [] })
      } finally {
        setLoadingInv(false)
      }
    }
    if (which === "incidencias" && incidents == null && fetchIncidents) {
      setLoadingInc(true)
      try {
        setIncidents(await fetchIncidents(lab.id))
      } catch {
        setIncidents([])
      } finally {
        setLoadingInc(false)
      }
    }
  }

  function toggle() {
    const willOpen = !expanded
    setExpanded(willOpen)
    if (willOpen) {
      setTab("fotos")
      loadTab("fotos")
    }
  }

  function switchTab(which) {
    setTab(which)
    loadTab(which)
  }

  async function openIncidentForm() {
    setIncidentFormOpen(true)
    if (inv == null && fetchInventory) {
      setLoadingInv(true)
      try {
        setInv(await fetchInventory(lab.id))
      } catch {
        setInv({ workstations: [], devices: [] })
      } finally {
        setLoadingInv(false)
      }
    }
  }

  // Eager: comes straight from the bulk status response, so the cover photo
  // shows immediately without waiting for the "Fotos" tab to be expanded.
  // Falls back to the lazily-fetched gallery if that field isn't present yet.
  const coverImageUrl = lab.coverImageUrl || (Array.isArray(images) && images.length > 0 ? (images[0].publicUrl || images[0].url) : null)
  const nowHM = new Date().toLocaleTimeString("es-EC", { hour: "2-digit", minute: "2-digit", hour12: false })
  const visibleIncidents = Array.isArray(incidents)
    ? incidents.filter((incident) => incidentStatusFilter === "ALL" || incident.status === incidentStatusFilter)
    : []
  const incidentPageCount = Math.max(1, Math.ceil(visibleIncidents.length / INCIDENTS_PAGE_SIZE))
  const currentIncidentPage = Math.min(incidentPage, incidentPageCount)
  const paginatedIncidents = visibleIncidents.slice(
    (currentIncidentPage - 1) * INCIDENTS_PAGE_SIZE,
    currentIncidentPage * INCIDENTS_PAGE_SIZE,
  )

  return (
    <article className="flex flex-col rounded-xl border border-outline-variant/30 bg-surface-container-lowest shadow-sm transition-shadow hover:shadow-md">
      {/* ── Cover ─────────────────────────────────────────────────────── */}
      {/* Rounds/clips its own top corners instead of relying on the article's
          overflow, which would otherwise clip the workstation tooltips below. */}
      <div className="relative aspect-[5/2] overflow-hidden rounded-t-xl" style={!coverImageUrl ? { backgroundColor: t.bg } : undefined}>
        {coverImageUrl ? (
          <img
            src={coverImageUrl}
            alt={lab.name}
            className="h-full w-full object-cover"
          />
        ) : (
          <div className="flex h-full w-full items-center justify-center">
            <TypeIcon className="h-16 w-16" style={{ color: t.fg, opacity: 0.35 }} aria-hidden="true" />
          </div>
        )}
        <div className="absolute right-3 top-3 flex flex-col items-end gap-1.5">
          <span className={`rounded px-2 py-1 text-[11px] font-bold uppercase text-white backdrop-blur-sm ${pill.className}`}>
            {pill.label}
          </span>
          {overcapacity && (
            <span className="animate-pulse rounded bg-error px-2 py-1 text-[10px] font-bold text-white">
              ¡SOBREAFORO!
            </span>
          )}
        </div>
      </div>

      {/* ── Identity ──────────────────────────────────────────────────── */}
      <div className="border-b border-outline-variant/10 p-4">
        <span className="font-mono text-[13px] tracking-wider text-on-surface-variant">{lab.code}</span>
        <h3 className="text-[20px] font-semibold leading-7 text-on-surface">{lab.name}</h3>
        {location && (
          <div className="mt-1 flex items-center gap-1.5 text-sm text-on-surface-variant">
            <MapPin className="h-[18px] w-[18px] text-primary" aria-hidden="true" />
            <span>{location}</span>
          </div>
        )}
        <div className="mt-1 flex items-center gap-1.5 text-sm text-on-surface-variant">
          <Users className="h-[18px] w-[18px] text-primary" aria-hidden="true" />
          <span>Capacidad: {lab.capacity} {lab.capacity === 1 ? "puesto" : "puestos"}</span>
        </div>
      </div>

      {/* ── Session ───────────────────────────────────────────────────── */}
      <div className="flex flex-1 flex-col bg-surface-container-low/30 p-4">
        {lab.status === "UNDER_MAINTENANCE" ? (
          <div className="flex flex-1 flex-col items-center justify-center gap-2 py-4 text-center">
            <Wrench className="h-9 w-9 text-amber-600" aria-hidden="true" />
            <p className="text-base font-semibold text-amber-600">En mantenimiento</p>
            {hasCritical && (
              <span className="mt-1 inline-flex items-center gap-1 rounded-full bg-error/10 px-2.5 py-0.5 text-xs font-semibold text-error">
                <AlertTriangle className="h-3.5 w-3.5" aria-hidden="true" />
                Incidencia crítica activa
              </span>
            )}
          </div>
        ) : lab.status === "CLOSED" ? (
          <div className="flex flex-1 flex-col items-center justify-center gap-2 py-4 text-center">
            <Lock className="h-9 w-9 text-on-surface-variant" aria-hidden="true" />
            <p className="text-base font-semibold text-on-surface-variant">Aula cerrada</p>
          </div>
        ) : session ? (
          <>
            <div className="mb-3 flex items-center justify-between gap-2">
              <div className="flex items-center gap-2">
                {session.teacherImageUrl ? (
                  <img
                    src={session.teacherImageUrl}
                    alt={session.teacher}
                    className="h-10 w-10 shrink-0 rounded-full border border-outline-variant object-cover"
                  />
                ) : (
                  <span
                    className="flex h-10 w-10 shrink-0 items-center justify-center rounded-full text-[14px] font-bold text-white"
                    style={{ backgroundColor: getAvatarColor(session.teacher) }}
                    aria-hidden="true"
                  >
                    {getInitials(session.teacher)}
                  </span>
                )}
                <div className="min-w-0 leading-tight">
                  <p className="truncate text-sm font-semibold text-on-surface">{session.teacher}</p>
                  <p className="truncate text-[11px] text-on-surface-variant">Docente</p>
                </div>
              </div>
              {(() => {
                const m = teacherAttendanceMeta(session.teacherAttendance)
                return (
                  <span
                    className="shrink-0 rounded-full border px-2 py-0.5 text-[10px] font-bold"
                    style={{ backgroundColor: m.bg, color: m.fg, borderColor: m.border }}
                  >
                    {m.label}
                  </span>
                )
              })()}
            </div>

            <div>
              <div className="mb-1 flex justify-between text-[11px] font-semibold">
                <span className="text-primary">{session.subject}</span>
                <span className="text-on-surface-variant">
                  {session.startTime} - {session.endTime}
                </span>
              </div>
              <div className="flex items-center gap-3">
                <div className="h-2 flex-1 overflow-hidden rounded-full bg-surface-container-highest">
                  <div
                    className="h-full rounded-full transition-all"
                    style={{ width: `${barPct}%`, backgroundColor: occupancyColor(pct, overcapacity) }}
                    role="progressbar"
                    aria-valuenow={barPct}
                    aria-valuemin={0}
                    aria-valuemax={100}
                  />
                </div>
                <span
                  className="shrink-0 whitespace-nowrap text-[11px] font-bold"
                  style={{ color: occupancyColor(pct, overcapacity) }}
                >
                  {session.attendedStudentCount} / {lab.capacity}
                </span>
              </div>
              <p className="mt-1.5 text-[11px] font-medium text-on-surface-variant">
                {overcapacity ? "0 puestos disponibles" : `${availableSeats} puestos disponibles`}
              </p>
            </div>
          </>
        ) : (
          <div className="flex flex-1 flex-col items-center justify-center py-2 text-center">
            <CheckCircle className="mb-2 h-8 w-8 text-green-600" aria-hidden="true" />
            <span className="text-base font-bold text-green-800">Libre actualmente</span>
            <p className="mt-1 text-[11px] font-medium text-on-surface-variant">
              {workingWorkstations} {workingWorkstations === 1 ? "puesto disponible" : "puestos disponibles"}
            </p>
            {next ? (
              <p className="mt-2 text-xs text-on-surface-variant">
                Próxima clase: <span className="font-bold">{next.subject}</span> ({next.startTime})
              </p>
            ) : (
              <p className="mt-2 text-xs text-on-surface-variant">No hay más clases programadas hoy.</p>
            )}
          </div>
        )}
      </div>

      {/* ── Footer ────────────────────────────────────────────────────── */}
      <div className="mt-auto flex flex-wrap items-center justify-between gap-2 border-t border-outline-variant/10 p-4">
        <div className="flex items-center gap-4 text-on-surface-variant">
          {invSummary && (
            <span className="flex items-center gap-1">
              <Monitor className="h-[18px] w-[18px]" aria-hidden="true" />
              <span className="text-[13px] font-medium">
                {invSummary.availableWorkstations}/{invSummary.totalWorkstations} libres
              </span>
            </span>
          )}
          {activeIncidents > 0 && (
            <span className="flex items-center gap-1" style={{ color: hasCritical ? "#BA1A1A" : "#D97706" }}>
              <AlertTriangle className="h-[18px] w-[18px]" aria-hidden="true" />
              <span className="text-[13px] font-medium">{activeIncidents}</span>
            </span>
          )}
        </div>
        <div className="ml-auto grid w-full grid-cols-1 gap-1.5 sm:w-auto sm:grid-cols-3">
          <button
            type="button"
            onClick={openIncidentForm}
            className="inline-flex h-8 items-center justify-center gap-1 rounded-md px-2.5 text-[13px] font-bold text-primary hover:bg-primary/5"
          >
            <AlertTriangle className="h-4 w-4" aria-hidden="true" />
            Reportar
          </button>
          <button
            type="button"
            onClick={() => setScheduleOpen(true)}
            className="inline-flex h-8 items-center justify-center gap-1 rounded-md px-2.5 text-[13px] font-bold text-primary hover:bg-primary/5"
          >
            <CalendarDays className="h-4 w-4" aria-hidden="true" />
            Horario
          </button>
          <button
            type="button"
            onClick={toggle}
            aria-expanded={expanded}
            className="inline-flex h-8 items-center justify-center gap-1 rounded-md px-2.5 text-[13px] font-bold text-primary hover:bg-primary/5"
          >
            Ver más detalles
            <ChevronDown className={`h-4 w-4 transition-transform ${expanded ? "rotate-180" : ""}`} aria-hidden="true" />
          </button>
        </div>
      </div>

      {/* ── Expandable tabs ───────────────────────────────────────────── */}
      {expanded && (
        <div className="border-t border-outline-variant/20 bg-surface-container-lowest">
          <div className="flex overflow-x-auto border-b border-outline-variant/10 bg-surface-container-low/20">
            {TABS.map((tb) => (
              <button
                key={tb.key}
                type="button"
                onClick={() => switchTab(tb.key)}
                className={`flex-1 whitespace-nowrap px-2 py-3 text-[10px] font-bold uppercase tracking-wider transition-colors ${
                  tab === tb.key ? "border-b-2 border-primary text-primary" : "text-on-surface-variant"
                }`}
              >
                {tb.label}
              </button>
            ))}
          </div>

          <div className="min-h-[140px] p-4">
            {tab === "fotos" &&
              (loadingImg || images == null ? (
                <div className="grid grid-cols-2 gap-2">
                  {Array.from({ length: 2 }).map((_, i) => (
                    <div key={i} className="h-32 animate-pulse rounded-lg bg-surface-container-highest" />
                  ))}
                </div>
              ) : images.length === 0 ? (
                <div className="flex flex-col items-center justify-center gap-2 py-6 text-center text-on-surface-variant">
                  <ImageOff className="h-8 w-8 opacity-40" aria-hidden="true" />
                  <p className="text-sm">Sin fotos disponibles.</p>
                </div>
              ) : (
                <div className="grid grid-cols-2 gap-2">
                  {images.map((img) => (
                    <button
                      key={img.id}
                      type="button"
                      onClick={() => setLightboxImage(img)}
                      className="block overflow-hidden rounded-lg shadow-sm focus:outline-none focus-visible:ring-2 focus-visible:ring-primary"
                    >
                      <img
                        src={img.publicUrl || img.url}
                        alt={img.fileName || lab.name}
                        className="h-32 w-full object-cover transition-transform hover:scale-105"
                      />
                    </button>
                  ))}
                </div>
              ))}

            {tab === "ubicacion" && (
              <p className="text-sm leading-relaxed text-on-surface-variant">
                {lab.locationDescription || location || "Ubicación no registrada."}
              </p>
            )}

            {tab === "puestos" &&
              (canEquip ? (
                loadingInv || !inv ? (
                  <div className="flex flex-wrap gap-1.5">
                    {Array.from({ length: 12 }).map((_, i) => (
                      <div key={i} className="h-7 w-7 animate-pulse rounded-md bg-surface-container-highest" />
                    ))}
                  </div>
                ) : (
                  <>
                    <WorkstationGrid workstations={inv.workstations} onSelect={(ws) => setSelectedWs(ws)} />
                    <div className="mt-3">
                      <WorkstationLegend />
                    </div>
                  </>
                )
              ) : (
                <p className="py-4 text-center text-sm text-on-surface-variant">
                  Esta aula no tiene puestos registrados.
                </p>
              ))}

            {tab === "equipos" &&
              (loadingInv || !inv ? (
                <div className="space-y-2">
                  {Array.from({ length: 3 }).map((_, i) => (
                    <div key={i} className="h-6 animate-pulse rounded bg-surface-container-highest" />
                  ))}
                </div>
              ) : (
                (() => {
                  // All equipment in the lab: both standalone devices (routers,
                  // projectors, ...) and equipment mounted on a workstation
                  // (computers) — previously only the former was shown here.
                  const workstationEquipment = (inv.workstations || []).flatMap((w) => {
                    const wsItems = Array.isArray(w.equipment) ? w.equipment : w.equipment ? [w.equipment] : []
                    return wsItems.map((eq) => ({ ...eq, workstationCode: w.code }))
                  })
                  const allEquipment = [...workstationEquipment, ...(inv.devices || [])]

                  if (allEquipment.length === 0) {
                    return (
                      <p className="py-4 text-center text-sm text-on-surface-variant">
                        Esta aula no tiene equipos registrados.
                      </p>
                    )
                  }

                  const groups = allEquipment.reduce((acc, eq) => {
                    const key = eq.categoryName || "Otros equipos"
                    ;(acc[key] ||= []).push(eq)
                    return acc
                  }, {})

                  return (
                    <div className="space-y-4">
                      {Object.entries(groups).map(([categoryName, items]) => (
                        <div key={categoryName}>
                          <p className="mb-1.5 flex items-center gap-2 text-[10px] font-bold uppercase tracking-wide text-on-surface-variant">
                            <span className="h-px flex-1 bg-outline-variant/30" aria-hidden="true" />
                            {categoryName} ({items.length})
                            <span className="h-px flex-1 bg-outline-variant/30" aria-hidden="true" />
                          </p>
                          <ul className="space-y-2">
                            {items.map((eq) => {
                              const software = Array.isArray(eq.installedSoftware) ? eq.installedSoftware : []
                              return (
                                <li key={eq.id} className="rounded-lg border border-outline-variant/20 px-2.5 py-2">
                                  <div className="flex flex-wrap items-center gap-2 text-xs text-on-surface-variant">
                                    <Router className="h-3.5 w-3.5 shrink-0 text-primary" aria-hidden="true" />
                                    <span className="font-mono text-on-surface">{eq.code}</span>
                                    <span className="font-medium">{eq.name}</span>
                                    {eq.workstationCode && <span>· Puesto {eq.workstationCode}</span>}
                                    <span>· {EQUIPMENT_STATUS_LABEL[eq.status] || eq.status}</span>
                                  </div>
                                  {software.length > 0 && (
                                    <details className="mt-1.5 rounded-md bg-surface-container-low px-2 py-1.5">
                                      <summary className="cursor-pointer text-xs font-semibold text-primary">
                                        Software instalado ({software.length})
                                      </summary>
                                      <ul className="mt-1.5 max-h-32 space-y-1 overflow-y-auto">
                                        {software.map((sw, i) => (
                                          <li key={`${sw.name}-${i}`} className="text-xs text-on-surface-variant">
                                            {sw.name} <span className="text-on-surface-variant/70">{sw.version}</span>
                                          </li>
                                        ))}
                                      </ul>
                                    </details>
                                  )}
                                </li>
                              )
                            })}
                          </ul>
                        </div>
                      ))}
                    </div>
                  )
                })()
              ))}

            {tab === "incidencias" &&
              (loadingInc || incidents == null ? (
                <div className="space-y-2">
                  {Array.from({ length: 2 }).map((_, i) => (
                    <div key={i} className="h-16 animate-pulse rounded-lg bg-surface-container-highest" />
                  ))}
                </div>
              ) : incidents.length === 0 ? (
                <p className="flex items-center gap-1.5 py-3 text-sm text-green-700">
                  <CheckCircle className="h-4 w-4" aria-hidden="true" />
                  Sin incidencias activas registradas.
                </p>
              ) : (
                <div className="space-y-3">
                  <div className="flex flex-wrap gap-1.5">
                    {INCIDENT_STATUS_FILTERS.map((filter) => (
                      <button
                        key={filter.value}
                        type="button"
                        onClick={() => {
                          setIncidentStatusFilter(filter.value)
                          setIncidentPage(1)
                        }}
                        className={`rounded-full px-2.5 py-1 text-[11px] font-bold ${
                          incidentStatusFilter === filter.value
                            ? "bg-primary text-white"
                            : "bg-surface-container-low text-on-surface-variant hover:bg-surface-container-high"
                        }`}
                      >
                        {filter.label}
                      </button>
                    ))}
                  </div>
                  {visibleIncidents.length === 0 && (
                    <p className="py-3 text-sm text-on-surface-variant">
                      No hay incidencias con el estado seleccionado.
                    </p>
                  )}
                  {paginatedIncidents.map((inc) => {
                    const pm = priorityMeta(inc.priority)
                    return (
                      <div
                        key={inc.id}
                        role="button"
                        tabIndex={0}
                        onClick={() => setSelectedIncident(inc)}
                        onKeyDown={(event) => {
                          if (event.key === "Enter" || event.key === " ") {
                            event.preventDefault()
                            setSelectedIncident(inc)
                          }
                        }}
                        className="cursor-pointer rounded-r border-l-4 p-3 transition hover:-translate-y-0.5 hover:shadow-sm"
                        style={{ backgroundColor: `${pm.fg}0d`, borderColor: pm.fg }}
                      >
                        <div className="flex items-start justify-between">
                          <span className="text-[11px] font-bold uppercase" style={{ color: pm.fg }}>
                            {severityMeta(inc.severity).label}
                          </span>
                          <span
                            className="rounded px-1.5 text-[10px] font-bold text-white"
                            style={{ backgroundColor: pm.fg }}
                          >
                            {pm.label}
                          </span>
                        </div>
                        <p className="mt-1 text-sm font-medium text-on-surface">{inc.description}</p>
                        <p className="text-[11px] text-on-surface-variant">
                          {INCIDENT_STATUS_LABEL[inc.status] || inc.status} · {shortDate(inc.createdAt)}
                        </p>
                      </div>
                    )
                  })}
                  {visibleIncidents.length > INCIDENTS_PAGE_SIZE && (
                    <div className="flex items-center justify-between gap-2 border-t border-outline-variant/20 pt-3">
                      <button
                        type="button"
                        onClick={() => setIncidentPage((page) => Math.max(1, page - 1))}
                        disabled={currentIncidentPage === 1}
                        className="rounded-md px-2.5 py-1 text-xs font-bold text-primary hover:bg-primary/5 disabled:text-on-surface-variant/40 disabled:hover:bg-transparent"
                      >
                        Anterior
                      </button>
                      <span className="text-[11px] font-semibold text-on-surface-variant">
                        Pagina {currentIncidentPage} de {incidentPageCount}
                      </span>
                      <button
                        type="button"
                        onClick={() => setIncidentPage((page) => Math.min(incidentPageCount, page + 1))}
                        disabled={currentIncidentPage === incidentPageCount}
                        className="rounded-md px-2.5 py-1 text-xs font-bold text-primary hover:bg-primary/5 disabled:text-on-surface-variant/40 disabled:hover:bg-transparent"
                      >
                        Siguiente
                      </button>
                    </div>
                  )}
                </div>
              ))}
          </div>
        </div>
      )}

      {/* Station detail popover (lightweight, no modal dependency) */}
      {selectedWs && (
        <div
          className="fixed inset-0 z-50 flex items-end justify-center bg-black/40 p-4 sm:items-center"
          onClick={() => setSelectedWs(null)}
        >
          <div
            className="w-full max-w-sm rounded-xl bg-surface-container-lowest p-4 shadow-lg"
            onClick={(e) => e.stopPropagation()}
          >
            <div className="mb-3 flex items-center justify-between">
              <h4 className="text-base font-semibold text-on-surface">Puesto {selectedWs.code}</h4>
              <button
                type="button"
                onClick={() => setSelectedWs(null)}
                className="rounded-lg px-2 py-1 text-sm text-on-surface-variant hover:bg-surface-container-low"
              >
                Cerrar
              </button>
            </div>
            <p className="text-xs text-on-surface-variant">
              Fila {selectedWs.rowNumber} · Columna {selectedWs.columnNumber}
            </p>
            <div className="mt-3 space-y-2">
              {(() => {
                const equipmentList = Array.isArray(selectedWs.equipment)
                  ? selectedWs.equipment
                  : selectedWs.equipment
                  ? [selectedWs.equipment]
                  : []
                if (equipmentList.length === 0) {
                  return <p className="text-sm text-on-surface-variant">Sin equipos asignados.</p>
                }
                return equipmentList.map((eq) => {
                  const software = Array.isArray(eq.installedSoftware) ? eq.installedSoftware : []
                  return (
                    <div key={eq.id} className="rounded-lg border border-outline-variant/30 px-3 py-2">
                      <p className="text-sm font-medium text-on-surface">{eq.name}</p>
                      <p className="text-xs text-on-surface-variant">
                        {eq.code}
                        {eq.categoryName ? ` · ${eq.categoryName}` : ""} · {EQUIPMENT_STATUS_LABEL[eq.status] || eq.status}
                      </p>
                      {software.length > 0 && (
                        <details className="mt-2 rounded-md bg-surface-container-low px-2 py-1.5">
                          <summary className="cursor-pointer text-xs font-semibold text-primary">
                            Software instalado ({software.length})
                          </summary>
                          <ul className="mt-1.5 max-h-32 space-y-1 overflow-y-auto">
                            {software.map((sw, i) => (
                              <li key={`${sw.name}-${i}`} className="text-xs text-on-surface-variant">
                                {sw.name} <span className="text-on-surface-variant/70">{sw.version}</span>
                              </li>
                            ))}
                          </ul>
                        </details>
                      )}
                    </div>
                  )
                })
              })()}
            </div>
          </div>
        </div>
      )}
      {scheduleOpen && (
        <LabScheduleModal
          lab={lab}
          sessions={sessions}
          selectedDate={selectedDate}
          nowHM={nowHM}
          onClose={() => setScheduleOpen(false)}
        />
      )}
      {incidentFormOpen && (
        <IncidentReportModal
          lab={lab}
          inventory={inv}
          incidentTypes={incidentTypes}
          onClose={() => setIncidentFormOpen(false)}
          onCreated={(created) => {
            setIncidents((current) => [created, ...(Array.isArray(current) ? current : [])])
            setExpanded(true)
            setTab("incidencias")
            setIncidentStatusFilter("ALL")
          }}
        />
      )}
      {selectedIncident && (
        <IncidentHistoryModal incident={selectedIncident} onClose={() => setSelectedIncident(null)} />
      )}
      {lightboxImage && (
        <div
          className="fixed inset-0 z-50 flex items-center justify-center bg-black/70 p-4 backdrop-blur-sm"
          onClick={() => setLightboxImage(null)}
        >
          <button
            type="button"
            onClick={() => setLightboxImage(null)}
            className="absolute right-4 top-4 rounded-full bg-white/10 p-2 text-white hover:bg-white/20"
            aria-label="Cerrar foto"
          >
            <X className="h-5 w-5" aria-hidden="true" />
          </button>
          <img
            src={lightboxImage.publicUrl || lightboxImage.url}
            alt={lightboxImage.fileName || lab.name}
            className="max-h-[85vh] w-full max-w-3xl rounded-xl object-contain shadow-2xl"
            onClick={(e) => e.stopPropagation()}
          />
        </div>
      )}
    </article>
  )
}

/** Compact horizontal row for the list-view toggle. */
export function PublicLabListRow({ lab, categoryName, onOpen }) {
  const t = typeMeta(categoryName)
  const TypeIcon = t.Icon
  const session = lab.currentSession
  const pill = statusPill(lab)
  const location = formatLocation(lab)

  return (
    <div className="flex items-center gap-4 rounded-xl border border-outline-variant/30 bg-surface-container-lowest p-3 transition-shadow hover:shadow-sm sm:gap-6 sm:p-4">
      <div
        className="flex aspect-video w-16 shrink-0 items-center justify-center rounded-lg sm:w-24"
        style={{ backgroundColor: t.bg }}
      >
        <TypeIcon className="h-5 w-5" style={{ color: t.fg }} aria-hidden="true" />
      </div>
      <div className="min-w-0 flex-1">
        <span className="font-mono text-[11px] text-on-surface-variant">{lab.code}</span>
        <h4 className="truncate font-bold text-on-surface">{lab.name}</h4>
        {location && (
          <div className="flex items-center gap-1 text-[12px] text-on-surface-variant">
            <MapPin className="h-3.5 w-3.5" aria-hidden="true" /> {location}
          </div>
        )}
      </div>
      {session && (
        <div className="hidden text-right sm:block">
          <p className="text-[12px] font-bold text-primary">{session.subject}</p>
          <p className="text-[11px] text-on-surface-variant">
            {session.teacher} · {session.startTime}-{session.endTime}
          </p>
        </div>
      )}
      <div className="hidden flex-col items-end gap-1 border-l border-outline-variant/20 px-4 sm:flex md:px-6">
        <span className={`rounded px-2 py-0.5 text-[11px] font-bold text-white ${pill.className}`}>
          {pill.label}
        </span>
        {session && (
          <span className="text-[13px] font-medium text-on-surface-variant">
            {session.attendedStudentCount}/{lab.capacity}
          </span>
        )}
      </div>
      <button
        type="button"
        onClick={onOpen}
        className="shrink-0 rounded-full p-2 text-primary hover:bg-primary/10"
        aria-label={`Ver detalles de ${lab.name}`}
      >
        <ArrowRight className="h-5 w-5" aria-hidden="true" />
      </button>
    </div>
  )
}
