import { mockApiFetch } from "./mockApi"

/**
 * PUBLIC API CLIENT
 * ─────────────────
 * For the public real-time status screen. These endpoints do NOT require
 * authentication, so we use a plain `fetch` with NO Authorization header.
 *
 * In demo mode (VITE_USE_MOCK !== "false") the in-memory mock backend answers
 * so the screen is fully functional without a running server.
 */

const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || "/api/v1"

const USE_MOCK = import.meta.env.VITE_USE_MOCK ? import.meta.env.VITE_USE_MOCK !== "false" : true

/**
 * Request a public resource. No JWT is attached.
 * @param {string} path e.g. "/public/laboratories/status"
 * @param {{ method?: string, body?: unknown, headers?: Record<string, string> }} options
 */
export async function publicRequest(path, options = {}) {
  const method = options.method || "GET"
  const isFormData = typeof FormData !== "undefined" && options.body instanceof FormData
  const body = isFormData || !options.body || typeof options.body === "string"
    ? options.body
    : JSON.stringify(options.body)

  if (USE_MOCK) {
    return mockApiFetch(path, { ...options, method, body })
  }

  let response
  try {
    response = await fetch(`${API_BASE_URL}${path}`, {
      method,
      headers: {
        Accept: "application/json",
        ...(options.body && !isFormData ? { "Content-Type": "application/json" } : {}),
        ...(options.headers || {}),
      },
      body,
    })
  } catch (networkError) {
    const err = new Error("No se pudo conectar con el servidor.")
    err.cause = networkError
    err.status = 0
    throw err
  }

  if (!response.ok) {
    let payload = null
    const text = await response.text()
    if (text) {
      try { payload = JSON.parse(text) } catch { payload = text }
    }
    const message =
      (payload && payload.message) ||
      (typeof payload === "string" ? payload : null) ||
      `Error ${response.status}`
    const err = new Error(message)
    err.status = response.status
    err.payload = payload
    throw err
  }

  if (response.status === 204) return null
  const text = await response.text()
  return text ? JSON.parse(text) : null
}

/**
 * Fetch a public resource. No JWT is attached.
 * @param {string} path e.g. "/public/laboratories/status"
 */
export async function publicFetch(path) {
  return publicRequest(path, { method: "GET" })
}
