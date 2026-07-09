import { AuthProvider } from "./context/AuthContext"
import { ToastProvider } from "./context/ToastContext"
import { HealthProvider } from "./context/HealthContext"
import { AppRouter } from "./routes/AppRouter"

export default function App() {
  return (
    <ToastProvider>
      <HealthProvider>
        <AuthProvider>
          <AppRouter />
        </AuthProvider>
      </HealthProvider>
    </ToastProvider>
  )
}
