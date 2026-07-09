import { BrowserRouter, Routes, Route, Navigate } from "react-router-dom"
import { ProtectedRoute } from "./ProtectedRoute"
import { ErrorBoundary } from "../components/ErrorBoundary"
import { AppLayout } from "../components/AppLayout"
import { LoginPage } from "../pages/auth/LoginPage"
import { DashboardPage } from "../pages/dashboard/DashboardPage"
import { AcademicPage } from "../pages/academic/AcademicPage"
import { LaboratoriesPage } from "../pages/laboratories/LaboratoriesPage"
import { InventoryPage } from "../pages/inventory/InventoryPage"
import { IncidentsPage } from "../pages/incidents/IncidentsPage"
import { BaseSchedulesPage } from "../pages/scheduling/BaseSchedulesPage"
import { SessionsPage } from "../pages/sessions/SessionsPage"
import { PublicStatusPage } from "../pages/public/PublicStatusPage"

export function AppRouter() {
  return (
    <BrowserRouter>
      <Routes>
        <Route path="/" element={<ErrorBoundary><PublicStatusPage /></ErrorBoundary>} />
        <Route path="/login" element={<ErrorBoundary><LoginPage /></ErrorBoundary>} />
        <Route
          element={
            <ProtectedRoute>
              <ErrorBoundary><AppLayout /></ErrorBoundary>
            </ProtectedRoute>
          }
        >
          <Route path="/dashboard" element={<ErrorBoundary><DashboardPage /></ErrorBoundary>} />
          <Route path="/academic" element={<ErrorBoundary><AcademicPage /></ErrorBoundary>} />
          <Route path="/laboratories" element={<ErrorBoundary><LaboratoriesPage /></ErrorBoundary>} />
          <Route path="/admin/inventory" element={<ErrorBoundary><InventoryPage /></ErrorBoundary>} />
          <Route path="/admin/incidents" element={<ErrorBoundary><IncidentsPage /></ErrorBoundary>} />
          <Route path="/scheduling/base-schedules" element={<ErrorBoundary><BaseSchedulesPage /></ErrorBoundary>} />
          <Route path="/sessions" element={<ErrorBoundary><SessionsPage /></ErrorBoundary>} />
        </Route>
        <Route path="*" element={<Navigate to="/" replace />} />
      </Routes>
    </BrowserRouter>
  )
}
