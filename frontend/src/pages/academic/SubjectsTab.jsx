import { useState } from "react"
import { api } from "../../lib/api"
import { useAsync, asList } from "../../lib/useAsync"
import { Field, Select } from "../../components/Field"
import { CrudTab } from "./CrudTab"

export function SubjectsTab() {
  const { data } = useAsync(() => api.get("/academic-programs"), [])
  const programs = asList(data)
  const programName = (id) => programs.find((c) => c.id === id)?.name || "—"

  const { data: facultiesData } = useAsync(() => api.get("/faculties"), [])
  const faculties = asList(facultiesData)

  const [facultyFilter, setFacultyFilter] = useState("")
  const [programFilter, setProgramFilter] = useState("")

  const filteredPrograms = facultyFilter
    ? programs.filter((p) => String(p.facultyId) === String(facultyFilter))
    : programs

  return (
    <CrudTab
      title="Materias"
      entityLabel="Materia"
      endpoint="/subjects"
      emptyForm={{ name: "", academicProgramId: "", semester: 1 }}
      toForm={(r) => ({
        name: r.name || "",
        academicProgramId: r.academicProgramId || "",
        semester: r.semester ?? 1,
      })}
      toPayload={(f) => ({ ...f, semester: Number(f.semester) || 1 })}
      getName={(r) => r.name}
      filterFn={(r) => {
        if (programFilter) return String(r.academicProgramId) === String(programFilter)
        if (facultyFilter) {
          const program = programs.find((p) => String(p.id) === String(r.academicProgramId))
          return program && String(program.facultyId) === String(facultyFilter)
        }
        return true
      }}
      filters={
        <>
          <div className="sm:w-56">
            <Field label="Facultad">
              <Select
                value={facultyFilter}
                onChange={(e) => {
                  const value = e.target.value
                  setFacultyFilter(value)
                  if (value && programFilter) {
                    const program = programs.find((p) => String(p.id) === String(programFilter))
                    if (!program || String(program.facultyId) !== String(value)) setProgramFilter("")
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
          <div className="sm:w-56">
            <Field label="Carrera">
              <Select
                value={programFilter}
                onChange={(e) => setProgramFilter(e.target.value)}
                aria-label="Filtrar por carrera"
              >
                <option value="">Todas las carreras</option>
                {filteredPrograms.map((p) => (
                  <option key={p.id} value={p.id}>
                    {p.name}
                  </option>
                ))}
              </Select>
            </Field>
          </div>
        </>
      }
      fields={[
        { name: "name", label: "Nombre", required: true, placeholder: "Ej. Programación I" },
        {
          name: "academicProgramId",
          label: "Carrera",
          type: "select",
          required: true,
          options: programs.map((c) => ({ value: c.id, label: c.name })),
        },
        {
          name: "semester",
          label: "Semestre",
          type: "number",
          required: true,
          min: 1,
          max: 10,
          placeholder: "1",
        },
      ]}
      columns={[
        { key: "name", header: "Nombre", render: (r) => <span className="font-medium">{r.name}</span> },
        { key: "semester", header: "Semestre", align: "center", render: (r) => r.semester ?? "—" },
        { key: "program", header: "Carrera", render: (r) => programName(r.academicProgramId) },
      ]}
    />
  )
}
