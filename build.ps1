# Script de build local para ZynPlay
# Uso: .\build.ps1

param(
    [string]$BuildType = "debug",
    [switch]$Clean = $false
)

$ErrorActionPreference = "Stop"

Write-Host "=== ZynPlay Build Script ===" -ForegroundColor Cyan
Write-Host ""

# Verificar se gradlew existe
if (-not (Test-Path ".\gradlew.bat")) {
    Write-Host "ERRO: gradlew.bat não encontrado. Execute este script na pasta raiz do projeto." -ForegroundColor Red
    exit 1
}

# Limpar build anterior se solicitado
if ($Clean) {
    Write-Host "Limpando build anterior..." -ForegroundColor Yellow
    & .\gradlew.bat clean
    if ($LASTEXITCODE -ne 0) {
        Write-Host "ERRO na limpeza." -ForegroundColor Red
        exit 1
    }
}

# Compilar
Write-Host "Compilando APK ($BuildType)..." -ForegroundColor Yellow
$task = if ($BuildType -eq "release") { "assembleRelease" } else { "assembleDebug" }
& .\gradlew.bat $task

if ($LASTEXITCODE -ne 0) {
    Write-Host "ERRO na compilação." -ForegroundColor Red
    exit 1
}

# Localizar APK gerado
$apkPath = if ($BuildType -eq "release") {
    "app\build\outputs\apk\release\app-release-unsigned.apk"
} else {
    "app\build\outputs\apk\debug\app-debug.apk"
}

if (Test-Path $apkPath) {
    Write-Host ""
    Write-Host "=== BUILD SUCESSO ===" -ForegroundColor Green
    Write-Host "APK gerado em: $apkPath" -ForegroundColor Green
    Write-Host ""
    Write-Host "Para instalar no dispositivo:" -ForegroundColor Cyan
    Write-Host "  adb install $apkPath" -ForegroundColor White
} else {
    Write-Host "AVISO: APK não encontrado em $apkPath" -ForegroundColor Yellow
    Write-Host "Verifique a pasta app\build\outputs\apk\" -ForegroundColor Yellow
}
