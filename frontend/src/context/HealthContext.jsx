import { createContext, useContext, useEffect, useState, useCallback } from "react"

const HealthContext = createContext(null)

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || "/api/v1"
const USE_MOCK = import.meta.env.VITE_USE_MOCK ? import.meta.env.VITE_USE_MOCK !== "false" : true
const POLL_MS = 30000

export function HealthProvider({ children }) {
  const [backendDown, setBackendDown] = useState(false)
  const [lastCheck, setLastCheck] = useState(null)

  const check = useCallback(async () => {
    if (USE_MOCK) {
      setBackendDown(false)
      setLastCheck(new Date())
      return
    }
    try {
      // Use the standalone actuator health endpoint (no /api/v1 prefix)
      const base = API_BASE_URL === "/api/v1" ? "" : API_BASE_URL.replace(/\/api\/v1$/, "")
      const res = await fetch(`${base}/actuator/health`, { signal: AbortSignal.timeout(5000) })
      setBackendDown(!res.ok)
    } catch {
      setBackendDown(true)
    }
    setLastCheck(new Date())
  }, [])

  useEffect(() => {
    check()
    const interval = setInterval(check, POLL_MS)
    return () => clearInterval(interval)
  }, [check])

  return (
    <HealthContext.Provider value={{ backendDown, lastCheck, check }}>
      {children}
    </HealthContext.Provider>
  )
}

export function useHealth() {
  const ctx = useContext(HealthContext)
  if (!ctx) throw new Error("useHealth debe usarse dentro de HealthProvider")
  return ctx
}
