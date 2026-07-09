import { useState } from "react"
import { Outlet } from "react-router-dom"
import { Sidebar } from "./Sidebar"
import { Topbar } from "./Topbar"
import { PeriodProvider } from "../context/PeriodContext"
import { useHealth } from "../context/HealthContext"
import { AlertCircle } from "lucide-react"

export function AppLayout() {
  const [sidebarOpen, setSidebarOpen] = useState(false)
  const { backendDown } = useHealth()

  return (
    <PeriodProvider>
      <div className="min-h-screen bg-background">
        {backendDown && (
          <div className="sticky top-0 z-50 flex items-center justify-center gap-2 bg-red-600 px-4 py-2 text-sm font-medium text-white">
            <AlertCircle className="h-4 w-4" />
            El servidor backend no está disponible. Algunas funciones pueden fallar.
          </div>
        )}
        <Sidebar open={sidebarOpen} onNavigate={() => setSidebarOpen(false)} />
        <div className="lg:pl-64">
          <Topbar onMenuClick={() => setSidebarOpen(true)} />
          <main className="mx-auto max-w-7xl px-4 py-6 sm:px-6 lg:px-8">
            <Outlet />
          </main>
        </div>
      </div>
    </PeriodProvider>
  )
}
