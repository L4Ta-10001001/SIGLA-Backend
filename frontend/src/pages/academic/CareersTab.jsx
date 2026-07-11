import { useState } from "react"
import { api } from "../../lib/api"
import { useAsync, asList } from "../../lib/useAsync"
import { Field, Select } from "../../components/Field"
import { CrudTab } from "./CrudTab"

export function CareersTab() {
  const { data } = useAsync(() => api.get("/faculties"), [])
  const faculties = asList(data)
  const facultyName = (id) => faculties.find((f) => f.id === id)?.name || "—"

  const [facultyFilter, setFacultyFilter] = useState("")

  return (
    <CrudTab
      title="Carreras"
      entityLabel="Carrera"
      endpoint="/academic-programs"
      emptyForm={{ name: "", facultyId: "" }}
      toForm={(r) => ({ name: r.name || "", facultyId: r.facultyId || "" })}
      getName={(r) => r.name}
      filterFn={(r) => !facultyFilter || String(r.facultyId) === String(facultyFilter)}
      filters={
        <div className="sm:w-56">
          <Field label="Facultad">
            <Select
              value={facultyFilter}
              onChange={(e) => setFacultyFilter(e.target.value)}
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
      }
      fields={[
        { name: "name", label: "Nombre", required: true, placeholder: "Ej. Ingeniería en Sistemas" },
        {
          name: "facultyId",
          label: "Facultad",
          type: "select",
          required: true,
          options: faculties.map((f) => ({ value: f.id, label: f.name })),
        },
      ]}
      columns={[
        { key: "name", header: "Nombre", render: (r) => <span className="font-medium">{r.name}</span> },
        { key: "faculty", header: "Facultad", render: (r) => facultyName(r.facultyId) },
      ]}
    />
  )
}
