import { useEffect, useMemo, useState } from "react"
import { Monitor, Package, AlertTriangle, Plus, X, ChevronDown, Grid2X2, Cpu, Pencil } from "lucide-react"
import { api } from "../../lib/api"
import { useAsync, asList } from "../../lib/useAsync"
import { useToast } from "../../context/ToastContext"
import { PageHeader } from "../../components/PageHeader"
import { Card, CardHeader, CardBody } from "../../components/Card"
import { Button } from "../../components/Button"
import { Badge } from "../../components/Badge"
import { Field, Select, Input } from "../../components/Field"
import { DataTable } from "../../components/DataTable"
import { Modal } from "../../components/Modal"
import { WorkstationGrid, WorkstationLegend } from "../../components/WorkstationGrid"
import { IncidentFormModal } from "../incidents/IncidentFormModal"
import { wsStatusMeta, EQUIPMENT_STATUS_LABEL, hasEquipment } from "../../lib/labUi"

const WS_STATUSES = [
  { value: "ACTIVE", label: "Activa" },
  { value: "UNDER_MAINTENANCE", label: "En mantenimiento" },
  { value: "INACTIVE", label: "Inactiva" },
]

const EQUIP_STATUSES = [
  { value: "ACTIVE", label: "Activo" },
  { value: "UNDER_MAINTENANCE", label: "En mantenimiento" },
  { value: "DAMAGED", label: "Dañado" },
  { value: "INACTIVE", label: "Inactivo" },
]

const EQUIPMENT_CATEGORY_TYPES = [
  { value: "COMPUTER", label: "Computo" },
  { value: "NETWORK_DEVICE", label: "Dispositivo de red" },
  { value: "PERIPHERAL", label: "Periferico" },
  { value: "INDUSTRIAL_MACHINERY", label: "Maquinaria industrial" },
  { value: "MEDICAL_DEVICE", label: "Equipo medico" },
  { value: "OTHER", label: "Otro" },
]

function WsStatusBadge({ status }) {
  const meta = wsStatusMeta(status)
  return (
    <span
      className="inline-flex items-center gap-1.5 rounded-full px-2.5 py-0.5 text-xs font-medium"
      style={{ backgroundColor: meta.bg, color: meta.dot }}
    >
      <span className="h-1.5 w-1.5 rounded-full" style={{ backgroundColor: meta.dot }} aria-hidden="true" />
      {meta.label}
    </span>
  )
}

export function InventoryPage() {
  const toast = useToast()
  const { data: labsData, loading: labsLoading } = useAsync(() => api.get("/laboratories"), [])
  const labs = asList(labsData)

  const { data: labCatsData } = useAsync(() => api.get("/laboratory-categories"), [])
  const labCategories = asList(labCatsData)
  const categoryName = (id) => labCategories.find((c) => c.id === id)?.name || "—"

  const { data: equipCatsData } = useAsync(() => api.get("/equipment-categories"), [])
  const [equipCategoriesOverride, setEquipCategoriesOverride] = useState(null)
  const equipCategories = equipCategoriesOverride || asList(equipCatsData)
  const equipCategoryName = (id) => equipCategories.find((c) => c.id === id)?.name || "—"
  const supportsInstalledSoftware = (eq) => {
    const category = equipCategories.find((c) => c.id === eq.categoryId)
    return Boolean(category?.supportsSoftware ?? category?.type === "COMPUTER")
  }

  const { data: facultiesData } = useAsync(() => api.get("/faculties"), [])
  const faculties = asList(facultiesData)

  const [labId, setLabId] = useState("")
  const [facultyFilter, setFacultyFilter] = useState("")
  const [wsStatusFilter, setWsStatusFilter] = useState("")
  const [workstationSearch, setWorkstationSearch] = useState("")
  const [equipmentSearch, setEquipmentSearch] = useState("")
  const [equipmentCategoryFilter, setEquipmentCategoryFilter] = useState("")
  const [equipmentStatusFilter, setEquipmentStatusFilter] = useState("")
  const [equipmentAssignmentFilter, setEquipmentAssignmentFilter] = useState("")
  const [workstations, setWorkstations] = useState([])
  const [equipment, setEquipment] = useState([])
  const [loading, setLoading] = useState(false)
  const [activeView, setActiveView] = useState("map")

  const [detail, setDetail] = useState(null) // workstation being viewed
  const [detailSoftware, setDetailSoftware] = useState([])
  const [editing, setEditing] = useState(null) // workstation being edited
  const [wsCode, setWsCode] = useState("")
  const [wsRowNumber, setWsRowNumber] = useState("")
  const [wsColumnNumber, setWsColumnNumber] = useState("")
  const [wsStatus, setWsStatus] = useState("")
  const [saving, setSaving] = useState(false)
  const [incidentInitial, setIncidentInitial] = useState(null)

  const [newWsCode, setNewWsCode] = useState("")
  const [newWsRowNumber, setNewWsRowNumber] = useState("")
  const [newWsColumnNumber, setNewWsColumnNumber] = useState("")
  const [creatingWs, setCreatingWs] = useState(false)

  // New-equipment form state (inside the edit modal).
  const [newEqCode, setNewEqCode] = useState("")
  const [newEqName, setNewEqName] = useState("")
  const [newEqCategory, setNewEqCategory] = useState("")
  const [newEqStatus, setNewEqStatus] = useState("ACTIVE")
  const [newEqWorkstationId, setNewEqWorkstationId] = useState("")
  const [equipmentModalOpen, setEquipmentModalOpen] = useState(false)
  const [equipmentEditing, setEquipmentEditing] = useState(null)
  const [addingEq, setAddingEq] = useState(false)
  const [busyEqId, setBusyEqId] = useState(null)

  // Installed-software management state (inside the edit modal).
  const [softwareByEqId, setSoftwareByEqId] = useState({})
  const [expandedEqId, setExpandedEqId] = useState(null)
  const [newSoftwareName, setNewSoftwareName] = useState("")
  const [newSoftwareVersion, setNewSoftwareVersion] = useState("")
  const [softwareEditing, setSoftwareEditing] = useState(null)
  const [softwareEditName, setSoftwareEditName] = useState("")
  const [softwareEditVersion, setSoftwareEditVersion] = useState("")
  const [savingSoftware, setSavingSoftware] = useState(false)
  const [busySoftwareId, setBusySoftwareId] = useState(null)

  const [categoryModalOpen, setCategoryModalOpen] = useState(false)
  const [categoryEditing, setCategoryEditing] = useState(null)
  const [categoryFormName, setCategoryFormName] = useState("")
  const [categoryFormDescription, setCategoryFormDescription] = useState("")
  const [categoryFormType, setCategoryFormType] = useState("OTHER")
  const [categoryFormSupportsSoftware, setCategoryFormSupportsSoftware] = useState(false)
  const [savingCategory, setSavingCategory] = useState(false)
  const [busyCategoryId, setBusyCategoryId] = useState(null)

  const selectedLab = labs.find((l) => String(l.id) === String(labId))

  const filteredLabs = useMemo(
    () => (facultyFilter ? labs.filter((l) => String(l.facultyId) === String(facultyFilter)) : labs),
    [labs, facultyFilter],
  )

  // Default to the first lab that actually has workstations once (filtered) labs load.
  useEffect(() => {
    if (labId || !filteredLabs.length) return
    const firstEquipped = filteredLabs.find((l) => hasEquipment(categoryName(l.categoryId))) || filteredLabs[0]
    if (firstEquipped) setLabId(firstEquipped.id)
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [filteredLabs, labCategories])

  async function loadInventory(id) {
    if (!id) {
      setWorkstations([])
      setEquipment([])
      return
    }
    setLoading(true)
    try {
      const [ws, eq] = await Promise.all([
        api.get(`/laboratories/${id}/workstations`).catch(() => []),
        api.get(`/laboratories/${id}/equipment`).catch(() => []),
      ])
      setWorkstations(asList(ws))
      setEquipment(asList(eq))
    } finally {
      setLoading(false)
    }
  }

  useEffect(() => {
    loadInventory(labId)
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [labId])

  // Fetch installed software for the primary equipment that supports software.
  useEffect(() => {
    const wsEquip = detail ? equipment.filter((e) => String(e.workstationId) === String(detail.id)) : []
    const primary = wsEquip.find((e) => supportsInstalledSoftware(e))
    if (!primary) {
      setDetailSoftware([])
      return
    }
    let active = true
    api
      .get(`/equipment/${primary.id}/installed-software`)
      .then((d) => active && setDetailSoftware(asList(d)))
      .catch(() => active && setDetailSoftware([]))
    return () => {
      active = false
    }
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [detail])

  // Map<workstationId, equipment[]> — a workstation can hold multiple items.
  const equipmentByWs = useMemo(() => {
    const map = new Map()
    for (const eq of equipment) {
      if (!eq.workstationId) continue
      const key = String(eq.workstationId)
      const resolvedCat = eq.categoryId ? equipCategoryName(eq.categoryId) : eq.categoryName || "—"
      const item = { ...eq, categoryName: resolvedCat }
      const arr = map.get(key)
      if (arr) arr.push(item)
      else map.set(key, [item])
    }
    return map
    // eslint-disable-next-line react-hooks/exhaustive-deps
  }, [equipment, equipCategories])

  const devices = useMemo(() => equipment.filter((e) => e.workstationId == null), [equipment])

  // Workstations with their equipment attached (for the grid tooltips).
  const wsWithEquipment = useMemo(
    () => workstations.map((w) => ({ ...w, equipment: equipmentByWs.get(String(w.id)) || [] })),
    [workstations, equipmentByWs],
  )

  const filteredWsWithEquipment = useMemo(() => {
    const search = workstationSearch.trim().toLowerCase()
    return wsWithEquipment.filter((w) => {
      const matchesStatus = !wsStatusFilter || w.status === wsStatusFilter
      const matchesSearch =
        !search ||
        [w.code, w.rowNumber, w.columnNumber, ...(w.equipment || []).map((eq) => eq.name)]
          .filter(Boolean)
          .some((value) => String(value).toLowerCase().includes(search))
      return matchesStatus && matchesSearch
    })
  }, [wsWithEquipment, wsStatusFilter, workstationSearch])

  function resetNewEqForm() {
    setEquipmentEditing(null)
    setNewEqCode("")
    setNewEqName("")
    setNewEqCategory("")
    setNewEqStatus("ACTIVE")
    setNewEqWorkstationId("")
  }

  function openEdit(ws) {
    setEditing(ws)
    setWsCode(ws.code)
    setWsRowNumber(String(ws.rowNumber))
    setWsColumnNumber(String(ws.columnNumber))
    setWsStatus(ws.status)
    resetNewEqForm()
    setDetail(null)
    setExpandedEqId(null)
    setNewSoftwareName("")
    setNewSoftwareVersion("")
  }

  function openEquipmentModal(workstationId = "") {
    resetNewEqForm()
    setNewEqWorkstationId(workstationId || "")
    setEquipmentModalOpen(true)
  }

  function openEditEquipmentModal(eq) {
    setEquipmentEditing(eq)
    setNewEqCode(eq.code || "")
    setNewEqName(eq.name || "")
    setNewEqCategory(eq.categoryId || "")
    setNewEqStatus(eq.status || "ACTIVE")
    setNewEqWorkstationId(eq.workstationId || "")
    setEquipmentModalOpen(true)
  }

  async function toggleSoftwarePanel(eq) {
    const opening = expandedEqId !== eq.id
    setExpandedEqId(opening ? eq.id : null)
    setNewSoftwareName("")
    setNewSoftwareVersion("")
    if (opening && softwareByEqId[eq.id] === undefined) {
      try {
        const list = await api.get(`/equipment/${eq.id}/installed-software`)
        setSoftwareByEqId((prev) => ({ ...prev, [eq.id]: asList(list) }))
      } catch {
        setSoftwareByEqId((prev) => ({ ...prev, [eq.id]: [] }))
      }
    }
  }

  async function handleAddSoftware(eq) {
    if (!newSoftwareName.trim() || !newSoftwareVersion.trim()) return
    setSavingSoftware(true)
    try {
      const created = await api.post("/installed-software", {
        equipmentId: eq.id,
        name: newSoftwareName.trim(),
        version: newSoftwareVersion.trim(),
      })
      setSoftwareByEqId((prev) => ({ ...prev, [eq.id]: [...(prev[eq.id] || []), created] }))
      setNewSoftwareName("")
      setNewSoftwareVersion("")
      toast.success("Software agregado correctamente.")
    } catch (err) {
      toast.error(err.message)
    } finally {
      setSavingSoftware(false)
    }
  }

  async function handleDeleteSoftware(eq, sw) {
    setBusySoftwareId(sw.id)
    try {
      await api.del(`/installed-software/${sw.id}`)
      setSoftwareByEqId((prev) => ({ ...prev, [eq.id]: (prev[eq.id] || []).filter((s) => s.id !== sw.id) }))
      toast.success("Software eliminado correctamente.")
    } catch (err) {
      toast.error(err.message)
    } finally {
      setBusySoftwareId(null)
    }
  }

  function startEditSoftware(sw) {
    setSoftwareEditing(sw)
    setSoftwareEditName(sw.name || "")
    setSoftwareEditVersion(sw.version || "")
  }

  async function handleUpdateSoftware(eq) {
    if (!softwareEditing || !softwareEditName.trim() || !softwareEditVersion.trim()) return
    setSavingSoftware(true)
    try {
      const updated = await api.put(`/installed-software/${softwareEditing.id}`, {
        equipmentId: eq.id,
        name: softwareEditName.trim(),
        version: softwareEditVersion.trim(),
      })
      setSoftwareByEqId((prev) => ({
        ...prev,
        [eq.id]: (prev[eq.id] || []).map((item) => (item.id === updated.id ? updated : item)),
      }))
      setSoftwareEditing(null)
      setSoftwareEditName("")
      setSoftwareEditVersion("")
      toast.success("Software actualizado correctamente.")
    } catch (err) {
      toast.error(err.message)
    } finally {
      setSavingSoftware(false)
    }
  }

  async function handleSaveEdit(e) {
    e.preventDefault()
    if (!editing) return
    setSaving(true)
    try {
      await api.put(`/workstations/${editing.id}`, {
        laboratoryId: labId,
        code: wsCode.trim(),
        rowNumber: Number(wsRowNumber),
        columnNumber: Number(wsColumnNumber),
      })
      if (wsStatus !== editing.status) {
        await api.patch(`/workstations/${editing.id}/status`, { status: wsStatus })
      }
      toast.success("Puesto actualizado correctamente.")
      setEditing(null)
      await loadInventory(labId)
    } catch (err) {
      toast.error(err.message)
    } finally {
      setSaving(false)
    }
  }

  async function handleCreateWorkstation(e) {
    e.preventDefault()
    if (!labId || !newWsCode.trim() || !newWsRowNumber || !newWsColumnNumber) return
    setCreatingWs(true)
    try {
      await api.post("/workstations", {
        laboratoryId: labId,
        code: newWsCode.trim(),
        rowNumber: Number(newWsRowNumber),
        columnNumber: Number(newWsColumnNumber),
      })
      setNewWsCode("")
      setNewWsRowNumber("")
      setNewWsColumnNumber("")
      toast.success("Puesto de trabajo creado correctamente.")
      await loadInventory(labId)
    } catch (err) {
      toast.error(err.message)
    } finally {
      setCreatingWs(false)
    }
  }

  async function handleDeleteWorkstation(ws) {
    setSaving(true)
    try {
      await api.del(`/workstations/${ws.id}`)
      setEditing(null)
      toast.success("Puesto de trabajo eliminado correctamente.")
      await loadInventory(labId)
    } catch (err) {
      toast.error(err.message)
    } finally {
      setSaving(false)
    }
  }

  async function handleAddEquipment(workstationId = null) {
    if (!labId || !newEqCode.trim() || !newEqName.trim() || !newEqCategory) return
    setAddingEq(true)
    try {
      const payload = {
        laboratoryId: labId,
        workstationId: workstationId || newEqWorkstationId || null,
        categoryId: newEqCategory,
        code: newEqCode.trim(),
        name: newEqName.trim(),
      }
      const saved = equipmentEditing
        ? await api.put(`/equipment/${equipmentEditing.id}`, payload)
        : await api.post("/equipment", payload)
      if (newEqStatus !== saved.status) {
        await api.patch(`/equipment/${saved.id}/status`, { status: newEqStatus })
      }
      toast.success(equipmentEditing ? "Equipo actualizado correctamente." : "Equipo agregado correctamente.")
      resetNewEqForm()
      setEquipmentModalOpen(false)
      await loadInventory(labId)
    } catch (err) {
      toast.error(err.message)
    } finally {
      setAddingEq(false)
    }
  }

  async function handleChangeEquipmentStatus(eq, status) {
    setBusyEqId(eq.id)
    try {
      await api.patch(`/equipment/${eq.id}/status`, { status })
      await loadInventory(labId)
    } catch (err) {
      toast.error(err.message)
    } finally {
      setBusyEqId(null)
    }
  }

  async function handleDeleteEquipment(eq) {
    setBusyEqId(eq.id)
    try {
      await api.del(`/equipment/${eq.id}`)
      toast.success("Equipo eliminado correctamente.")
      await loadInventory(labId)
    } catch (err) {
      toast.error(err.message)
    } finally {
      setBusyEqId(null)
    }
  }

  function openCategoryModal(category = null) {
    setCategoryEditing(category)
    setCategoryFormName(category?.name || "")
    setCategoryFormDescription(category?.description || "")
    setCategoryFormType(category?.type || "OTHER")
    setCategoryFormSupportsSoftware(Boolean(category?.supportsSoftware))
    setCategoryModalOpen(true)
  }

  async function handleSaveCategory() {
    if (!categoryFormName.trim() || !categoryFormDescription.trim() || !categoryFormType) return
    setSavingCategory(true)
    try {
      const payload = {
        name: categoryFormName.trim(),
        description: categoryFormDescription.trim(),
        type: categoryFormType,
        supportsSoftware: categoryFormSupportsSoftware,
      }
      if (categoryEditing) {
        const updated = await api.put(`/equipment-categories/${categoryEditing.id}`, payload)
        setEquipCategoriesOverride((prev) =>
          (prev || equipCategories).map((category) => (category.id === updated.id ? updated : category)),
        )
        toast.success("Categoria actualizada correctamente.")
      } else {
        const created = await api.post("/equipment-categories", payload)
        setEquipCategoriesOverride((prev) => [...(prev || equipCategories), created])
        toast.success("Categoria creada correctamente.")
      }
      setCategoryModalOpen(false)
    } catch (err) {
      toast.error(err.message)
    } finally {
      setSavingCategory(false)
    }
  }

  async function handleDeleteCategory(category) {
    setBusyCategoryId(category.id)
    try {
      await api.del(`/equipment-categories/${category.id}`)
      setEquipCategoriesOverride((prev) => (prev || equipCategories).filter((item) => item.id !== category.id))
      toast.success("Categoria eliminada correctamente.")
    } catch (err) {
      toast.error(err.message)
    } finally {
      setBusyCategoryId(null)
    }
  }

  function reportFromEdit() {
    const list = editing ? equipmentByWs.get(String(editing.id)) : null
    setIncidentInitial({
      laboratoryId: labId,
      workstationId: editing?.id || "",
      equipmentId: list?.[0]?.id || "",
    })
    setEditing(null)
  }

  const columns = [
    {
      key: "code",
      header: "Estación",
      render: (r) => <span className="font-mono text-xs font-semibold">{r.code}</span>,
    },
    { key: "rowNumber", header: "Fila", align: "center", render: (r) => r.rowNumber },
    { key: "columnNumber", header: "Columna", align: "center", render: (r) => r.columnNumber },
    { key: "status", header: "Estado", render: (r) => <WsStatusBadge status={r.status} /> },
    {
      key: "equipment",
      header: "Equipos asignados",
      render: (r) => {
        const list = equipmentByWs.get(String(r.id)) || []
        return list.length ? (
          <button
            type="button"
            onClick={() => setDetail(r)}
            className="text-left text-sm text-foreground underline decoration-dotted underline-offset-2 hover:text-primary"
          >
            {list.map((e) => e.name).join(", ")}{" "}
            <span className="text-xs text-muted-foreground">({list.length})</span>
          </button>
        ) : (
          <span className="text-sm text-muted-foreground">Sin equipos</span>
        )
      },
    },
    {
      key: "actions",
      header: "",
      align: "right",
      render: (r) => (
        <Button variant="secondary" size="sm" onClick={() => openEdit(r)}>
          Editar estado
        </Button>
      ),
    },
  ]

  const editingEquipment = (editing ? equipmentByWs.get(String(editing.id)) : null) || []
  const detailEquipment = (detail ? equipmentByWs.get(String(detail.id)) : null) || []
  const normalizedEquipmentSearch = equipmentSearch.trim().toLowerCase()
  const filteredEquipment = equipment.filter((eq) => {
    const category = equipCategoryName(eq.categoryId)
    const workstationCode = workstations.find((w) => String(w.id) === String(eq.workstationId))?.code || ""
    const matchesSearch =
      !normalizedEquipmentSearch ||
      [eq.code, eq.name, category, workstationCode]
        .filter(Boolean)
        .some((value) => String(value).toLowerCase().includes(normalizedEquipmentSearch))
    const matchesCategory = !equipmentCategoryFilter || String(eq.categoryId) === String(equipmentCategoryFilter)
    const matchesStatus = !equipmentStatusFilter || eq.status === equipmentStatusFilter
    const matchesAssignment =
      !equipmentAssignmentFilter ||
      (equipmentAssignmentFilter === "ASSIGNED" && Boolean(eq.workstationId)) ||
      (equipmentAssignmentFilter === "UNASSIGNED" && !eq.workstationId)
    return matchesSearch && matchesCategory && matchesStatus && matchesAssignment
  })
  const softwareCapableEquipment = filteredEquipment.filter((eq) => supportsInstalledSoftware(eq))
  const occupiedWorkstationIds = new Set(equipment.filter((eq) => eq.workstationId).map((eq) => String(eq.workstationId)))
  const canAddEquipment = Boolean(newEqCode.trim() && newEqName.trim() && newEqCategory)
  const inventoryTabs = [
    { value: "map", label: "Mapa", icon: Grid2X2 },
    { value: "workstations", label: "Puestos", icon: Monitor },
    { value: "equipment", label: "Equipos", icon: Cpu },
    { value: "software", label: "Software", icon: Package },
    { value: "categories", label: "Categorias", icon: Package },
  ]

  function renderSoftwareItem(eq, sw) {
    const editingThis = softwareEditing?.id === sw.id
    if (editingThis) {
      return (
        <div key={sw.id} className="flex flex-wrap items-center gap-2 rounded-md bg-muted px-2 py-1 text-xs">
          <Input
            className="h-8 w-36"
            value={softwareEditName}
            onChange={(e) => setSoftwareEditName(e.target.value)}
            aria-label="Nombre del software"
          />
          <Input
            className="h-8 w-24"
            value={softwareEditVersion}
            onChange={(e) => setSoftwareEditVersion(e.target.value)}
            aria-label="Version del software"
          />
          <Button size="sm" variant="secondary" onClick={() => handleUpdateSoftware(eq)} loading={savingSoftware}>
            Guardar
          </Button>
          <Button size="sm" variant="ghost" onClick={() => setSoftwareEditing(null)}>
            Cancelar
          </Button>
        </div>
      )
    }

    return (
      <span key={sw.id} className="inline-flex items-center gap-1 rounded-md bg-muted px-2 py-1 text-xs text-foreground">
        {sw.name} {sw.version}
        <button type="button" onClick={() => startEditSoftware(sw)} className="rounded p-0.5 text-muted-foreground hover:bg-card hover:text-foreground">
          <Pencil className="h-3 w-3" />
        </button>
        <button
          type="button"
          onClick={() => handleDeleteSoftware(eq, sw)}
          disabled={busySoftwareId === sw.id}
          className="rounded p-0.5 text-danger hover:bg-danger/10 disabled:opacity-50"
          aria-label={`Eliminar ${sw.name}`}
        >
          <X className="h-3 w-3" />
        </button>
      </span>
    )
  }

  return (
    <div>
      <PageHeader
        title="Inventario"
        description="Gestiona las estaciones de trabajo y los equipos de cada laboratorio."
      />

      <Card className="mb-4">
        <CardBody className="flex flex-col gap-3 sm:flex-row sm:flex-wrap sm:items-end">
          <div className="sm:w-56">
            <Field label="Facultad">
              <Select
                value={facultyFilter}
                onChange={(e) => {
                  const value = e.target.value
                  setFacultyFilter(value)
                  if (value && labId) {
                    const lab = labs.find((l) => String(l.id) === String(labId))
                    if (!lab || String(lab.facultyId) !== String(value)) setLabId("")
                  }
                }}
                aria-label="Filtrar por facultad"
              >
                <option value="">Todas las facultades</option>
                {faculties.map((f) => (
                  <option key={f.id} value={f.id}>
                    {f.name}
                  </option>
                ))}
              </Select>
            </Field>
          </div>
          <div className="sm:w-96">
            <Field label="Laboratorio">
              <Select
                value={labId}
                onChange={(e) => setLabId(e.target.value)}
                disabled={labsLoading}
                aria-label="Seleccionar laboratorio"
              >
                <option value="">Selecciona un laboratorio…</option>
                {filteredLabs.map((l) => (
                  <option key={l.id} value={l.id}>
                    {l.code} — {l.name}
                  </option>
                ))}
              </Select>
            </Field>
          </div>
          {selectedLab && (
            <Button
              variant="secondary"
              className="sm:ml-auto"
              onClick={() => {
                setIncidentInitial({ laboratoryId: labId, workstationId: "", equipmentId: "" })
              }}
            >
              <AlertTriangle className="h-4 w-4" />
              Reportar incidencia
            </Button>
          )}
        </CardBody>
      </Card>

      {selectedLab && (
        <div className="mb-4 grid grid-cols-1 gap-3 md:grid-cols-4">
          <Card>
            <CardBody className="flex items-center gap-3 py-4">
              <Monitor className="h-5 w-5 text-primary" />
              <div>
                <p className="text-xs text-muted-foreground">Puestos</p>
                <p className="text-xl font-semibold text-foreground">{workstations.length}</p>
              </div>
            </CardBody>
          </Card>
          <Card>
            <CardBody className="flex items-center gap-3 py-4">
              <Cpu className="h-5 w-5 text-primary" />
              <div>
                <p className="text-xs text-muted-foreground">Equipos</p>
                <p className="text-xl font-semibold text-foreground">{equipment.length}</p>
              </div>
            </CardBody>
          </Card>
          <Card>
            <CardBody className="flex items-center gap-3 py-4">
              <Package className="h-5 w-5 text-primary" />
              <div>
                <p className="text-xs text-muted-foreground">Soportan software</p>
                <p className="text-xl font-semibold text-foreground">{softwareCapableEquipment.length}</p>
              </div>
            </CardBody>
          </Card>
          <Card>
            <CardBody className="flex items-center gap-3 py-4">
              <AlertTriangle className="h-5 w-5 text-primary" />
              <div>
                <p className="text-xs text-muted-foreground">Equipos sin puesto</p>
                <p className="text-xl font-semibold text-foreground">{devices.length}</p>
              </div>
            </CardBody>
          </Card>
        </div>
      )}

      {selectedLab && (
        <div className="mb-4 flex flex-wrap gap-2">
          {inventoryTabs.map(({ value, label, icon: Icon }) => (
            <Button
              key={value}
              type="button"
              variant={activeView === value ? "primary" : "secondary"}
              size="sm"
              onClick={() => setActiveView(value)}
            >
              <Icon className="h-4 w-4" />
              {label}
            </Button>
          ))}
          <Button type="button" size="sm" className="ml-auto" onClick={() => openEquipmentModal()}>
            <Plus className="h-4 w-4" />
            Agregar equipo
          </Button>
        </div>
      )}

      {selectedLab && (activeView === "map" || activeView === "workstations") && (
        <Card className="mb-4">
          <CardBody className="grid grid-cols-1 gap-3 md:grid-cols-3">
            <Field label="Buscar puesto">
              <Input
                placeholder="Codigo, fila, columna o equipo"
                value={workstationSearch}
                onChange={(e) => setWorkstationSearch(e.target.value)}
              />
            </Field>
            <Field label="Estado del puesto">
              <Select value={wsStatusFilter} onChange={(e) => setWsStatusFilter(e.target.value)}>
                <option value="">Todos los estados</option>
                {WS_STATUSES.map((s) => (
                  <option key={s.value} value={s.value}>
                    {s.label}
                  </option>
                ))}
              </Select>
            </Field>
            <div className="flex items-end">
              <Button
                type="button"
                variant="secondary"
                className="w-full"
                onClick={() => {
                  setWorkstationSearch("")
                  setWsStatusFilter("")
                }}
              >
                Limpiar filtros
              </Button>
            </div>
          </CardBody>
        </Card>
      )}

      {selectedLab && (activeView === "equipment" || activeView === "software") && (
        <Card className="mb-4">
          <CardBody className="grid grid-cols-1 gap-3 md:grid-cols-5">
            <Field label="Buscar">
              <Input
                placeholder="Codigo, nombre o puesto"
                value={equipmentSearch}
                onChange={(e) => setEquipmentSearch(e.target.value)}
              />
            </Field>
            <Field label="Categoria">
              <Select value={equipmentCategoryFilter} onChange={(e) => setEquipmentCategoryFilter(e.target.value)}>
                <option value="">Todas</option>
                {equipCategories.map((category) => (
                  <option key={category.id} value={category.id}>
                    {category.name}
                  </option>
                ))}
              </Select>
            </Field>
            <Field label="Estado">
              <Select value={equipmentStatusFilter} onChange={(e) => setEquipmentStatusFilter(e.target.value)}>
                <option value="">Todos</option>
                {EQUIP_STATUSES.map((status) => (
                  <option key={status.value} value={status.value}>
                    {status.label}
                  </option>
                ))}
              </Select>
            </Field>
            <Field label="Asignacion">
              <Select value={equipmentAssignmentFilter} onChange={(e) => setEquipmentAssignmentFilter(e.target.value)}>
                <option value="">Todos</option>
                <option value="ASSIGNED">Con puesto</option>
                <option value="UNASSIGNED">Sin puesto</option>
              </Select>
            </Field>
            <div className="flex items-end">
              <Button
                type="button"
                variant="secondary"
                className="w-full"
                onClick={() => {
                  setEquipmentSearch("")
                  setEquipmentCategoryFilter("")
                  setEquipmentStatusFilter("")
                  setEquipmentAssignmentFilter("")
                }}
              >
                Limpiar filtros
              </Button>
            </div>
          </CardBody>
        </Card>
      )}

      {!labId ? (
        <Card>
          <CardBody className="py-12 text-center text-sm text-muted-foreground">
            Selecciona un laboratorio para ver su inventario.
          </CardBody>
        </Card>
      ) : (
        <div className="space-y-4">
          {activeView === "map" && (
          <Card>
            <CardHeader
              title="Mapa de estaciones"
              subtitle={selectedLab ? `${selectedLab.code} · ${workstations.length} estaciones` : ""}
            />
            <CardBody className="space-y-4">
              {loading ? (
                <div className="flex flex-wrap gap-1.5">
                  {Array.from({ length: 20 }).map((_, i) => (
                    <div key={i} className="h-7 w-7 animate-pulse rounded-md bg-muted" />
                  ))}
                </div>
              ) : (
                <>
                  <WorkstationGrid workstations={filteredWsWithEquipment} onSelect={(ws) => setDetail(ws)} />
                  <WorkstationLegend />
                  {devices.length > 0 && (
                    <div className="border-t border-border pt-3">
                      <p className="mb-1.5 text-xs font-semibold text-foreground">Equipos de red / otros</p>
                      <ul className="space-y-1.5">
                        {devices.map((d) => (
                          <li key={d.id} className="flex flex-wrap items-center gap-2 text-sm text-muted-foreground">
                            <span className="font-mono text-xs text-foreground">{d.code}</span>
                            <span className="font-medium text-foreground">{d.name}</span>
                            <span>· {equipCategoryName(d.categoryId)}</span>
                            <span>· {EQUIPMENT_STATUS_LABEL[d.status] || d.status}</span>
                          </li>
                        ))}
                      </ul>
                    </div>
                  )}
                </>
              )}
            </CardBody>
          </Card>
          )}

          {activeView === "workstations" && (
          <Card>
            <CardHeader
              title="Puestos de trabajo"
              action={
                <form onSubmit={handleCreateWorkstation} className="flex flex-wrap items-end gap-2">
                  <Input
                    className="w-28"
                    placeholder="Codigo"
                    value={newWsCode}
                    onChange={(e) => setNewWsCode(e.target.value)}
                    aria-label="Codigo del puesto"
                  />
                  <Input
                    className="w-20"
                    type="number"
                    min="1"
                    placeholder="Fila"
                    value={newWsRowNumber}
                    onChange={(e) => setNewWsRowNumber(e.target.value)}
                    aria-label="Fila del puesto"
                  />
                  <Input
                    className="w-24"
                    type="number"
                    min="1"
                    placeholder="Columna"
                    value={newWsColumnNumber}
                    onChange={(e) => setNewWsColumnNumber(e.target.value)}
                    aria-label="Columna del puesto"
                  />
                  <Button
                    type="submit"
                    size="sm"
                    loading={creatingWs}
                    disabled={!newWsCode.trim() || !newWsRowNumber || !newWsColumnNumber}
                  >
                    <Plus className="h-4 w-4" />
                    Crear
                  </Button>
                </form>
              }
            />
            <CardBody className="p-0">
              <DataTable
                columns={columns}
                data={filteredWsWithEquipment}
                loading={loading}
                emptyMessage="No hay estaciones registradas."
              />
            </CardBody>
          </Card>
          )}

          {activeView === "equipment" && (
          <Card>
            <CardHeader
              title="Equipos del laboratorio"
              subtitle={`${filteredEquipment.length} de ${equipment.length} equipos visibles.`}
              action={
                <Button type="button" size="sm" onClick={() => openEquipmentModal()}>
                  <Plus className="h-4 w-4" />
                  Agregar equipo
                </Button>
              }
            />
            <CardBody className="p-0">
              <DataTable
                data={filteredEquipment.map((eq) => ({
                  ...eq,
                  categoryName: equipCategoryName(eq.categoryId),
                  workstationCode: workstations.find((w) => String(w.id) === String(eq.workstationId))?.code || "Sin puesto",
                }))}
                loading={loading}
                emptyMessage="No hay equipos registrados."
                columns={[
                  {
                    key: "code",
                    header: "Codigo",
                    render: (r) => <span className="font-mono text-xs font-semibold">{r.code}</span>,
                  },
                  { key: "name", header: "Equipo" },
                  { key: "categoryName", header: "Categoria" },
                  { key: "workstationCode", header: "Puesto" },
                  { key: "status", header: "Estado", render: (r) => EQUIPMENT_STATUS_LABEL[r.status] || r.status },
                  {
                    key: "actions",
                    header: "",
                    align: "right",
                    render: (r) => (
                      <div className="flex justify-end gap-2">
                        <Button size="sm" variant="secondary" onClick={() => openEditEquipmentModal(r)}>
                          <Pencil className="h-3.5 w-3.5" />
                          Editar
                        </Button>
                        {supportsInstalledSoftware(r) && (
                          <Button
                            size="sm"
                            variant="secondary"
                            onClick={() => {
                              setActiveView("software")
                              toggleSoftwarePanel(r)
                            }}
                          >
                            Software
                          </Button>
                        )}
                        <Button size="sm" variant="danger" onClick={() => handleDeleteEquipment(r)} disabled={busyEqId === r.id}>
                          Eliminar
                        </Button>
                      </div>
                    ),
                  },
                ]}
              />
            </CardBody>
          </Card>
          )}

          {activeView === "software" && (
          <Card>
            <CardHeader
              title="Software instalado"
              subtitle={`${softwareCapableEquipment.length} equipos visibles con soporte de software.`}
            />
            <CardBody className="space-y-3">
              {softwareCapableEquipment.length === 0 ? (
                <p className="text-sm text-muted-foreground">
                  Este laboratorio no tiene equipos que soporten software instalado.
                </p>
              ) : (
                softwareCapableEquipment.map((eq) => (
                  <div key={eq.id} className="rounded-lg border border-border p-3">
                    <div className="flex flex-wrap items-center justify-between gap-2">
                      <div>
                        <p className="text-sm font-semibold text-foreground">{eq.name}</p>
                        <p className="font-mono text-xs text-muted-foreground">
                          {eq.code} · {equipCategoryName(eq.categoryId)}
                        </p>
                      </div>
                      <Button type="button" size="sm" variant="secondary" onClick={() => toggleSoftwarePanel(eq)}>
                        {expandedEqId === eq.id ? "Ocultar software" : "Gestionar software"}
                      </Button>
                    </div>
                    {expandedEqId === eq.id && (
                      <div className="mt-3 space-y-2 border-t border-border pt-3">
                        {(softwareByEqId[eq.id] || []).length === 0 ? (
                          <p className="text-xs text-muted-foreground">Sin software registrado.</p>
                        ) : (
                          <div className="flex flex-wrap gap-1.5">
                            {softwareByEqId[eq.id].map((sw) => renderSoftwareItem(eq, sw))}
                          </div>
                        )}
                        <div className="flex flex-wrap items-end gap-2">
                          <Input className="w-40" placeholder="Nombre" value={newSoftwareName} onChange={(e) => setNewSoftwareName(e.target.value)} />
                          <Input className="w-28" placeholder="Version" value={newSoftwareVersion} onChange={(e) => setNewSoftwareVersion(e.target.value)} />
                          <Button size="sm" variant="secondary" onClick={() => handleAddSoftware(eq)} disabled={!newSoftwareName.trim() || !newSoftwareVersion.trim()} loading={savingSoftware}>
                            <Plus className="h-4 w-4" />
                            Agregar
                          </Button>
                        </div>
                      </div>
                    )}
                  </div>
                ))
              )}
            </CardBody>
          </Card>
          )}

          {activeView === "categories" && (
          <Card>
            <CardHeader
              title="Categorias de equipo"
              subtitle="Define que tipos de equipos puede administrar el inventario y si soportan software instalado."
              action={
                <Button type="button" size="sm" onClick={() => openCategoryModal()}>
                  <Plus className="h-4 w-4" />
                  Nueva categoria
                </Button>
              }
            />
            <CardBody className="p-0">
              <DataTable
                data={equipCategories}
                loading={false}
                emptyMessage="No hay categorias registradas."
                columns={[
                  { key: "name", header: "Categoria" },
                  { key: "description", header: "Descripcion" },
                  {
                    key: "type",
                    header: "Tipo",
                    render: (r) => EQUIPMENT_CATEGORY_TYPES.find((type) => type.value === r.type)?.label || r.type,
                  },
                  {
                    key: "supportsSoftware",
                    header: "Software",
                    render: (r) => (r.supportsSoftware ? "Si" : "No"),
                  },
                  {
                    key: "actions",
                    header: "",
                    align: "right",
                    render: (r) => (
                      <div className="flex justify-end gap-2">
                        <Button size="sm" variant="secondary" onClick={() => openCategoryModal(r)}>
                          Editar
                        </Button>
                        <Button
                          size="sm"
                          variant="danger"
                          disabled={busyCategoryId === r.id}
                          onClick={() => handleDeleteCategory(r)}
                        >
                          Eliminar
                        </Button>
                      </div>
                    ),
                  },
                ]}
              />
            </CardBody>
          </Card>
          )}
        </div>
      )}

      {/* Workstation detail modal */}
      <Modal
        open={Boolean(detail)}
        onClose={() => setDetail(null)}
        title={detail ? `Estación ${detail.code}` : ""}
        footer={
          <>
            <Button variant="secondary" onClick={() => setDetail(null)}>
              Cerrar
            </Button>
            {detail && (
              <Button onClick={() => openEdit(detail)}>Editar estado</Button>
            )}
          </>
        }
      >
        {detail && (
          <div className="space-y-4">
            <div>
              <span className="text-xs font-medium text-muted-foreground">Estado de la estación</span>
              <div className="mt-1">
                <WsStatusBadge status={detail.status} />
              </div>
            </div>
            {detailEquipment.length ? (
              <div className="space-y-2">
                <p className="text-xs font-medium text-muted-foreground">
                  Equipos asignados ({detailEquipment.length})
                </p>
                {detailEquipment.map((eq) => (
                  <div key={eq.id} className="rounded-lg border border-border bg-muted/30 p-3">
                    <div className="flex items-start justify-between gap-2">
                      <div className="min-w-0">
                        <p className="text-sm font-semibold text-foreground">{eq.name}</p>
                        <p className="font-mono text-xs text-muted-foreground">{eq.code}</p>
                      </div>
                      <Badge tone="neutral">{EQUIPMENT_STATUS_LABEL[eq.status] || eq.status}</Badge>
                    </div>
                    <div className="mt-2 flex items-center gap-2 text-sm">
                      <Package className="h-4 w-4 text-muted-foreground" aria-hidden="true" />
                      <span className="text-muted-foreground">{eq.categoryName}</span>
                    </div>
                  </div>
                ))}
                {detailSoftware.length > 0 && (
                  <div className="rounded-lg border border-border bg-muted/30 p-3">
                    <p className="mb-1.5 text-xs font-medium text-muted-foreground">Software instalado</p>
                    <div className="flex flex-wrap gap-1.5">
                      {detailSoftware.map((s) => (
                        <span
                          key={s.id}
                          className="rounded-md bg-card px-2 py-0.5 text-xs text-foreground shadow-sm"
                        >
                          {s.name} {s.version}
                        </span>
                      ))}
                    </div>
                  </div>
                )}
              </div>
            ) : (
              <p className="text-sm text-muted-foreground">Esta estación no tiene equipos asignados.</p>
            )}
          </div>
        )}
      </Modal>

      {/* Edit status modal */}
      <Modal
        open={Boolean(editing)}
        onClose={() => setEditing(null)}
        title={editing ? `Editar estación ${editing.code}` : ""}
        footer={
          <>
            <Button variant="secondary" onClick={reportFromEdit} disabled={saving}>
              <AlertTriangle className="h-4 w-4" />
              Reportar incidencia
            </Button>
            <Button variant="danger" onClick={() => handleDeleteWorkstation(editing)} disabled={saving}>
              Eliminar puesto
            </Button>
            <Button type="submit" form="ws-edit-form" loading={saving}>
              Guardar cambios
            </Button>
          </>
        }
      >
        {editing && (
          <>
            <form id="ws-edit-form" onSubmit={handleSaveEdit} className="space-y-4">
              <div className="grid grid-cols-1 gap-3 sm:grid-cols-3">
                <Field label="Codigo" required>
                  <Input value={wsCode} onChange={(e) => setWsCode(e.target.value)} />
                </Field>
                <Field label="Fila" required>
                  <Input type="number" min="1" value={wsRowNumber} onChange={(e) => setWsRowNumber(e.target.value)} />
                </Field>
                <Field label="Columna" required>
                  <Input type="number" min="1" value={wsColumnNumber} onChange={(e) => setWsColumnNumber(e.target.value)} />
                </Field>
              </div>
              <Field label="Estado de la estación" required>
                <Select value={wsStatus} onChange={(e) => setWsStatus(e.target.value)}>
                  {WS_STATUSES.map((s) => (
                    <option key={s.value} value={s.value}>
                      {s.label}
                    </option>
                  ))}
                </Select>
              </Field>
            </form>

            <div className="mt-5 border-t border-border pt-4">
              <h4 className="mb-2 text-xs font-semibold uppercase tracking-wide text-muted-foreground">
                Equipos asignados
              </h4>

              {editingEquipment.length === 0 ? (
                <p className="text-sm text-muted-foreground">Esta estación no tiene equipos asignados.</p>
              ) : (
                <ul className="space-y-2">
                  {editingEquipment.map((eq) => (
                    <li key={eq.id} className="rounded-lg border border-border bg-muted/30 p-2.5">
                      <div className="flex items-center gap-2">
                        <div className="min-w-0 flex-1">
                          <p className="truncate text-sm font-medium text-foreground">{eq.name}</p>
                          <p className="truncate text-xs text-muted-foreground">
                            <span className="font-mono">{eq.code}</span> · {eq.categoryName}
                          </p>
                        </div>
                        {supportsInstalledSoftware(eq) && (
                          <button
                            type="button"
                            onClick={() => toggleSoftwarePanel(eq)}
                            className="flex shrink-0 items-center gap-1 rounded-md px-1.5 py-1 text-xs font-medium text-muted-foreground transition-colors hover:bg-muted hover:text-foreground"
                          >
                            Software
                            <ChevronDown
                              className={`h-3.5 w-3.5 transition-transform ${expandedEqId === eq.id ? "rotate-180" : ""}`}
                              aria-hidden="true"
                            />
                          </button>
                        )}
                        <Select
                          value={eq.status}
                          disabled={busyEqId === eq.id}
                          onChange={(e) => handleChangeEquipmentStatus(eq, e.target.value)}
                          className="w-40"
                          aria-label={`Estado de ${eq.name}`}
                        >
                          {EQUIP_STATUSES.map((s) => (
                            <option key={s.value} value={s.value}>
                              {s.label}
                            </option>
                          ))}
                        </Select>
                        <button
                          type="button"
                          onClick={() => handleDeleteEquipment(eq)}
                          disabled={busyEqId === eq.id}
                          className="rounded-md p-1.5 text-danger transition-colors hover:bg-danger/10 disabled:opacity-50"
                          aria-label={`Eliminar ${eq.name}`}
                        >
                          <X className="h-4 w-4" />
                        </button>
                      </div>

                      {supportsInstalledSoftware(eq) && expandedEqId === eq.id && (
                        <div className="mt-2.5 space-y-2 border-t border-border pt-2.5">
                          {softwareByEqId[eq.id] === undefined ? (
                            <p className="text-xs text-muted-foreground">Cargando software…</p>
                          ) : softwareByEqId[eq.id].length === 0 ? (
                            <p className="text-xs text-muted-foreground">Sin software registrado.</p>
                          ) : (
                            <ul className="flex flex-wrap gap-1.5">
                              {softwareByEqId[eq.id].map((sw) => (
                                <li key={sw.id}>{renderSoftwareItem(eq, sw)}</li>
                              ))}
                            </ul>
                          )}
                          <div className="flex flex-wrap items-end gap-2">
                            <Input
                              placeholder="Nombre"
                              value={newSoftwareName}
                              onChange={(e) => setNewSoftwareName(e.target.value)}
                              aria-label="Nombre del software"
                              className="w-32"
                            />
                            <Input
                              placeholder="Versión"
                              value={newSoftwareVersion}
                              onChange={(e) => setNewSoftwareVersion(e.target.value)}
                              aria-label="Versión del software"
                              className="w-24"
                            />
                            <Button
                              type="button"
                              size="sm"
                              variant="secondary"
                              onClick={() => handleAddSoftware(eq)}
                              disabled={!newSoftwareName.trim() || !newSoftwareVersion.trim()}
                              loading={savingSoftware}
                            >
                              <Plus className="h-3.5 w-3.5" />
                              Agregar
                            </Button>
                          </div>
                        </div>
                      )}
                    </li>
                  ))}
                </ul>
              )}

              {editingEquipment.length === 0 && (
              <div className="mt-4 space-y-3 rounded-lg border border-dashed border-border p-3">
                <p className="text-xs font-semibold text-foreground">Agregar equipo</p>
                <div className="grid grid-cols-1 gap-3 sm:grid-cols-2">
                  <Field label="Codigo" required>
                    <Input
                      placeholder="Ej. EQ-SI-101-01"
                      value={newEqCode}
                      onChange={(e) => setNewEqCode(e.target.value)}
                    />
                  </Field>
                  <Field label="Nombre del equipo" required>
                    <Input
                      placeholder='Ej. Teclado HP, Mouse Logitech, Monitor Dell 22"'
                      value={newEqName}
                      onChange={(e) => setNewEqName(e.target.value)}
                    />
                  </Field>
                </div>
                <div className="grid grid-cols-1 gap-3 sm:grid-cols-2">
                  <Field label="Categoría">
                    <Select value={newEqCategory} onChange={(e) => setNewEqCategory(e.target.value)}>
                      <option value="">Selecciona una categoria...</option>
                      {equipCategories.map((c) => (
                        <option key={c.id} value={c.id}>
                          {c.name}
                        </option>
                      ))}
                    </Select>
                  </Field>
                  <Field label="Estado inicial">
                    <Select value={newEqStatus} onChange={(e) => setNewEqStatus(e.target.value)}>
                      {EQUIP_STATUSES.map((s) => (
                        <option key={s.value} value={s.value}>
                          {s.label}
                        </option>
                      ))}
                    </Select>
                  </Field>
                </div>
                <div className="flex justify-end">
                  <Button onClick={() => handleAddEquipment(editing.id)} disabled={!canAddEquipment} loading={addingEq}>
                    <Plus className="h-4 w-4" />
                    Agregar
                  </Button>
                </div>
              </div>
              )}
            </div>
          </>
        )}
      </Modal>

      <Modal
        open={equipmentModalOpen}
        onClose={() => setEquipmentModalOpen(false)}
        title={equipmentEditing ? "Editar equipo" : "Agregar equipo"}
        footer={
          <>
            <Button variant="secondary" onClick={() => setEquipmentModalOpen(false)}>
              Cancelar
            </Button>
            <Button onClick={() => handleAddEquipment()} disabled={!canAddEquipment} loading={addingEq}>
              {equipmentEditing ? "Actualizar equipo" : "Guardar equipo"}
            </Button>
          </>
        }
      >
        <div className="space-y-4">
          <div className="grid grid-cols-1 gap-3 sm:grid-cols-2">
            <Field label="Codigo" required>
              <Input
                placeholder="Ej. EQ-LAB-001"
                value={newEqCode}
                onChange={(e) => setNewEqCode(e.target.value)}
              />
            </Field>
            <Field label="Nombre" required>
              <Input
                placeholder="Ej. Router Cisco, PC Dell, banco de pruebas"
                value={newEqName}
                onChange={(e) => setNewEqName(e.target.value)}
              />
            </Field>
          </div>
          <div className="grid grid-cols-1 gap-3 sm:grid-cols-2">
            <Field label="Categoria" required>
              <Select value={newEqCategory} onChange={(e) => setNewEqCategory(e.target.value)}>
                <option value="">Selecciona una categoria...</option>
                {equipCategories.map((c) => (
                  <option key={c.id} value={c.id}>
                    {c.name}{c.supportsSoftware ? " · software" : ""}
                  </option>
                ))}
              </Select>
            </Field>
            <Field label="Puesto de trabajo">
              <Select value={newEqWorkstationId} onChange={(e) => setNewEqWorkstationId(e.target.value)}>
                <option value="">Sin puesto asignado</option>
                {workstations.map((ws) => (
                  <option
                    key={ws.id}
                    value={ws.id}
                    disabled={
                      occupiedWorkstationIds.has(String(ws.id)) &&
                      String(equipmentEditing?.workstationId || "") !== String(ws.id)
                    }
                  >
                    {ws.code} · fila {ws.rowNumber}, columna {ws.columnNumber}
                    {occupiedWorkstationIds.has(String(ws.id)) &&
                    String(equipmentEditing?.workstationId || "") !== String(ws.id)
                      ? " · ocupado"
                      : ""}
                  </option>
                ))}
              </Select>
            </Field>
          </div>
          <Field label="Estado inicial">
            <Select value={newEqStatus} onChange={(e) => setNewEqStatus(e.target.value)}>
              {EQUIP_STATUSES.map((s) => (
                <option key={s.value} value={s.value}>
                  {s.label}
                </option>
              ))}
            </Select>
          </Field>
        </div>
      </Modal>

      <Modal
        open={categoryModalOpen}
        onClose={() => setCategoryModalOpen(false)}
        title={categoryEditing ? "Editar categoria de equipo" : "Nueva categoria de equipo"}
        footer={
          <>
            <Button variant="secondary" onClick={() => setCategoryModalOpen(false)}>
              Cancelar
            </Button>
            <Button
              onClick={handleSaveCategory}
              loading={savingCategory}
              disabled={!categoryFormName.trim() || !categoryFormDescription.trim()}
            >
              {categoryEditing ? "Actualizar categoria" : "Crear categoria"}
            </Button>
          </>
        }
      >
        <div className="space-y-4">
          <Field label="Nombre" required>
            <Input value={categoryFormName} onChange={(e) => setCategoryFormName(e.target.value)} />
          </Field>
          <Field label="Descripcion" required>
            <Input value={categoryFormDescription} onChange={(e) => setCategoryFormDescription(e.target.value)} />
          </Field>
          <Field label="Tipo" required>
            <Select value={categoryFormType} onChange={(e) => setCategoryFormType(e.target.value)}>
              {EQUIPMENT_CATEGORY_TYPES.map((type) => (
                <option key={type.value} value={type.value}>
                  {type.label}
                </option>
              ))}
            </Select>
          </Field>
          <label className="flex items-center gap-2 rounded-lg border border-border p-3 text-sm text-foreground">
            <input
              type="checkbox"
              checked={categoryFormSupportsSoftware}
              onChange={(e) => setCategoryFormSupportsSoftware(e.target.checked)}
              className="h-4 w-4"
            />
            Permite administrar software instalado
          </label>
        </div>
      </Modal>

      {/* Report incident (prefilled from inventory) */}
      <IncidentFormModal
        open={Boolean(incidentInitial)}
        onClose={() => setIncidentInitial(null)}
        onCreated={() => loadInventory(labId)}
        labs={labs}
        initial={incidentInitial || {}}
      />
    </div>
  )
}
