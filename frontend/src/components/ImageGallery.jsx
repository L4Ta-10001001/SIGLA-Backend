import { useRef, useState } from "react"
import { ImagePlus, Loader2, Trash2, ImageOff, Star } from "lucide-react"

/**
 * Reusable image gallery: shows existing images with a delete button and an
 * "add" control (disabled once `max` is reached). Fully delegates network
 * calls to props so it works against both the authenticated admin API and
 * the unauthenticated public API.
 *
 * props:
 *  - images: [{ id, publicUrl?, url?, fileName?, isCover? }]
 *  - onUpload(file): Promise<image> — called for each selected file
 *  - onDelete(imageId): Promise<void>
 *  - onSetCover?(imageId): Promise<void> — when provided, shows a "usar como
 *    portada" action; the first/cover image is what public cards show as
 *    their background.
 *  - max?: number (default 3)
 *  - disabled?: boolean — hide upload/delete controls (e.g. before the parent entity exists yet)
 */
export function ImageGallery({ images = [], onUpload, onDelete, onSetCover, max = 3, disabled = false }) {
  const inputRef = useRef(null)
  const [uploading, setUploading] = useState(false)
  const [deletingId, setDeletingId] = useState(null)
  const [settingCoverId, setSettingCoverId] = useState(null)
  const [error, setError] = useState("")

  const atMax = images.length >= max

  async function handleFileChange(e) {
    const file = e.target.files?.[0]
    e.target.value = ""
    if (!file) return
    setError("")
    setUploading(true)
    try {
      await onUpload(file)
    } catch (err) {
      setError(err.message || "No se pudo cargar la imagen.")
    } finally {
      setUploading(false)
    }
  }

  async function handleDelete(imageId) {
    setError("")
    setDeletingId(imageId)
    try {
      await onDelete(imageId)
    } catch (err) {
      setError(err.message || "No se pudo eliminar la imagen.")
    } finally {
      setDeletingId(null)
    }
  }

  async function handleSetCover(imageId) {
    setError("")
    setSettingCoverId(imageId)
    try {
      await onSetCover(imageId)
    } catch (err) {
      setError(err.message || "No se pudo cambiar la portada.")
    } finally {
      setSettingCoverId(null)
    }
  }

  return (
    <div className="space-y-2">
      {images.length === 0 ? (
        <div className="flex items-center gap-2 rounded-lg border border-dashed border-border px-3 py-4 text-sm text-muted-foreground">
          <ImageOff className="h-4 w-4 shrink-0" aria-hidden="true" />
          Sin fotos cargadas.
        </div>
      ) : (
        <div className="grid grid-cols-3 gap-2 sm:grid-cols-4">
          {images.map((img) => (
            <div key={img.id} className="group relative aspect-square overflow-hidden rounded-lg border border-border">
              <img
                src={img.publicUrl || img.url}
                alt={img.fileName || "Imagen"}
                className="h-full w-full object-cover"
              />
              {img.isCover && (
                <span className="absolute bottom-1 left-1 flex items-center gap-1 rounded-full bg-black/60 px-1.5 py-0.5 text-[10px] font-semibold text-white">
                  <Star className="h-2.5 w-2.5 fill-current" aria-hidden="true" />
                  Portada
                </span>
              )}
              {!disabled && (
                <div className="absolute right-1 top-1 flex flex-col items-end gap-1 opacity-0 transition-opacity focus-within:opacity-100 group-hover:opacity-100">
                  <button
                    type="button"
                    onClick={() => handleDelete(img.id)}
                    disabled={deletingId === img.id}
                    className="flex h-6 w-6 items-center justify-center rounded-full bg-black/60 text-white hover:bg-danger disabled:opacity-100"
                    aria-label="Eliminar imagen"
                  >
                    {deletingId === img.id ? (
                      <Loader2 className="h-3.5 w-3.5 animate-spin" aria-hidden="true" />
                    ) : (
                      <Trash2 className="h-3.5 w-3.5" aria-hidden="true" />
                    )}
                  </button>
                  {onSetCover && !img.isCover && (
                    <button
                      type="button"
                      onClick={() => handleSetCover(img.id)}
                      disabled={settingCoverId === img.id}
                      className="flex h-6 w-6 items-center justify-center rounded-full bg-black/60 text-white hover:bg-primary disabled:opacity-100"
                      aria-label="Usar como portada"
                      title="Usar como portada"
                    >
                      {settingCoverId === img.id ? (
                        <Loader2 className="h-3.5 w-3.5 animate-spin" aria-hidden="true" />
                      ) : (
                        <Star className="h-3.5 w-3.5" aria-hidden="true" />
                      )}
                    </button>
                  )}
                </div>
              )}
            </div>
          ))}
        </div>
      )}

      {!disabled && (
        <div className="flex items-center gap-3">
          <button
            type="button"
            onClick={() => inputRef.current?.click()}
            disabled={atMax || uploading}
            className="inline-flex items-center gap-1.5 rounded-lg border border-border bg-card px-3 py-1.5 text-xs font-medium text-foreground transition-colors hover:bg-muted disabled:cursor-not-allowed disabled:opacity-50"
          >
            {uploading ? (
              <Loader2 className="h-3.5 w-3.5 animate-spin" aria-hidden="true" />
            ) : (
              <ImagePlus className="h-3.5 w-3.5" aria-hidden="true" />
            )}
            {uploading ? "Cargando..." : "Agregar foto"}
          </button>
          <span className="text-xs text-muted-foreground">
            {atMax ? `Máximo de ${max} fotos alcanzado` : `${images.length}/${max} fotos · JPG, PNG o WEBP, máx. 5 MB`}
          </span>
          <input
            ref={inputRef}
            type="file"
            accept="image/jpeg,image/png,image/webp"
            onChange={handleFileChange}
            className="hidden"
          />
        </div>
      )}

      {error && <p className="text-xs font-medium text-danger">{error}</p>}
    </div>
  )
}
