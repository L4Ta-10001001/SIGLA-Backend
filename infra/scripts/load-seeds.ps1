param(
    [string]$ContainerName = "sigla-postgres",
    [string]$SeedDirectory = "database/seed",
    [string]$EnvFile = "infra/docker/.env.example",
    [string]$DatabaseName,
    [string]$DatabaseUser
)

$ErrorActionPreference = "Stop"

function Resolve-RepoRoot {
    $scriptPath = Split-Path -Parent $PSCommandPath
    return Resolve-Path (Join-Path $scriptPath "../..")
}

function Read-EnvFile {
    param([string]$Path)

    $values = @{}

    if (-not (Test-Path $Path)) {
        return $values
    }

    Get-Content $Path | ForEach-Object {
        $line = $_.Trim()

        if ($line -eq "" -or $line.StartsWith("#")) {
            return
        }

        $parts = $line.Split("=", 2)
        if ($parts.Count -eq 2) {
            $values[$parts[0].Trim()] = $parts[1].Trim()
        }
    }

    return $values
}

$repoRoot = Resolve-RepoRoot
$envPath = Join-Path $repoRoot $EnvFile
$envValues = Read-EnvFile -Path $envPath

if (-not $DatabaseName) {
    $DatabaseName = $envValues["DB_NAME"]
}

if (-not $DatabaseUser) {
    $DatabaseUser = $envValues["DB_USERNAME"]
}

if (-not $DatabaseName) {
    throw "El nombre de la base de datos es obligatorio. Usa -DatabaseName o define DB_NAME en $EnvFile."
}

if (-not $DatabaseUser) {
    throw "El usuario de la base de datos es obligatorio. Usa -DatabaseUser o define DB_USERNAME en $EnvFile."
}

$seedPath = Join-Path $repoRoot $SeedDirectory

if (-not (Test-Path $seedPath)) {
    throw "No existe la carpeta de semillas: $seedPath"
}

$seedFiles = Get-ChildItem -Path $seedPath -Filter "*.sql" | Sort-Object Name

if ($seedFiles.Count -eq 0) {
    Write-Host "No se encontraron archivos .sql en $seedPath"
    exit 0
}

Write-Host "Cargando semillas en la base '$DatabaseName' usando el contenedor '$ContainerName'..."

foreach ($seedFile in $seedFiles) {
    Write-Host "Ejecutando $($seedFile.Name)..."
    Get-Content -Raw $seedFile.FullName | docker exec -i $ContainerName psql -U $DatabaseUser -d $DatabaseName
}

Write-Host "Carga de semillas finalizada."
