# SmartIsland - barra de estado opcional para Motorola (requiere depuracion USB).
# Solo modifica los iconos VISUALES de notificaciones. No borra ni silencia notificaciones.
# Esta herramienta no se ejecuta automaticamente durante Actualizar-y-probar.bat.
$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot

try {
    $sdk = $null
    if (Test-Path -LiteralPath 'local.properties') {
        $line = Get-Content -LiteralPath 'local.properties' | Where-Object { $_ -match '^\s*sdk\.dir\s*=' } | Select-Object -First 1
        if ($line) {
            $sdk = ($line -replace '^\s*sdk\.dir\s*=\s*','').Trim()
            $sdk = $sdk.Replace('\:',':').Replace('\\','\').Replace('\ ',' ')
        }
    }

    $adb = $null
    $candidates = @($sdk, $env:ANDROID_HOME, $env:ANDROID_SDK_ROOT, (Join-Path $env:LOCALAPPDATA 'Android\Sdk'))
    foreach ($candidate in $candidates) {
        if ($candidate) {
            $exe = Join-Path $candidate 'platform-tools\adb.exe'
            if (Test-Path -LiteralPath $exe) { $adb = $exe; break }
        }
    }
    if (!$adb) {
        $command = Get-Command adb.exe -ErrorAction SilentlyContinue
        if ($command) { $adb = $command.Source }
    }
    if (!$adb) { throw 'No se encontro ADB. Instala Android SDK Platform-Tools.' }

    $state = & $adb -d get-state 2>&1
    if ($LASTEXITCODE -ne 0 -or "$state".Trim() -ne 'device') {
        & $adb devices -l
        throw 'Conecta el Edge 40 Pro por USB y autoriza la depuracion.'
    }

    $helpText = & $adb -d shell cmd statusbar help 2>&1
    if ($LASTEXITCODE -ne 0 -or ($helpText -join "`n") -notmatch 'notification-icons') {
        throw 'El comando de iconos de notificaciones no figura como compatible con este Android. No se modifico nada.'
    }

    Write-Host ''
    Write-Host 'SMARTISLAND - BARRA DE ESTADO LIMPIA' -ForegroundColor Cyan
    Write-Host '----------------------------------------'
    Write-Host '1. Ocultar TODOS los iconos de notificaciones de la barra superior'
    Write-Host '2. Restaurar los iconos originales de la barra superior'
    Write-Host '3. Salir sin cambiar nada'
    Write-Host ''
    Write-Host 'El reloj, la senal, el Wi-Fi y la bateria no se ocultan.'
    Write-Host 'Las notificaciones siguen en el panel desplegable.'
    Write-Host 'ATENCION: esta funcion no ofrece un icono + tres puntos como Xiaomi.'
    Write-Host 'Al reiniciar o actualizar Android, puede ser necesario repetir la opcion 1.'
    Write-Host ''

    $choice = (Read-Host 'Elegir 1, 2 o 3').Trim()
    switch ($choice) {
        '1' { $flag = 'notification-icons' }
        '2' { $flag = 'none' }
        '3' { Write-Host 'Sin cambios.'; exit 0 }
        default { throw 'Opcion no valida; no se modifico nada.' }
    }

    & $adb -d shell cmd statusbar send-disable-flag $flag
    if ($LASTEXITCODE -ne 0) {
        throw 'Motorola/Android rechazo la orden. No se puede garantizar este cambio en el firmware actual.'
    }

    if ($flag -eq 'notification-icons') {
        Write-Host 'Se solicito ocultar los iconos de notificaciones. Comprueba visualmente el telefono.' -ForegroundColor Green
        Write-Host 'Para deshacerlo, vuelve a ejecutar Barra-limpia.bat y selecciona 2.'
    } else {
        Write-Host 'Se solicito restaurar los iconos de notificaciones.' -ForegroundColor Green
    }
    Write-Host 'Si no notas cambios, el firmware de Motorola podria ignorar este ajuste.'
    exit 0
} catch {
    Write-Host $_.Exception.Message -ForegroundColor Red
    exit 1
}
