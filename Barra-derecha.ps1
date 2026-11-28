# SmartIsland - limpiar solo los iconos secundarios del LADO DERECHO.
# No modifica alarmas, VoLTE, conectividad, bateria ni notificaciones reales.
# No se ejecuta automaticamente en Actualizar-y-probar.bat.
$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot

function Read-Blacklist {
    $response = & $adb -d shell settings get secure icon_blacklist 2>&1
    if ($LASTEXITCODE -ne 0) {
        throw "Android no permitio leer la configuracion de los iconos: $response"
    }
    return ($response | Out-String).Trim()
}

try {
    # Buscar el mismo ADB que usa el instalador SmartIsland.
    $sdk = $null
    if (Test-Path -LiteralPath 'local.properties') {
        $line = Get-Content -LiteralPath 'local.properties' |
            Where-Object { $_ -match '^\s*sdk\.dir\s*=' } | Select-Object -First 1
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

    $state = (& $adb -d get-state 2>&1 | Out-String).Trim()
    if ($LASTEXITCODE -ne 0 -or $state -ne 'device') {
        & $adb devices -l
        throw 'Conecta solamente el Motorola Edge 40 Pro por USB y acepta la depuracion.'
    }
    $serial = (& $adb -d get-serialno 2>&1 | Out-String).Trim()
    if ($LASTEXITCODE -ne 0 -or !$serial -or $serial -eq 'unknown') {
        throw 'No se pudo identificar el telefono. No se aplico ningun cambio.'
    }
    $safeSerial = $serial -replace '[^a-zA-Z0-9_.-]', '_'
    $backupDir = Join-Path $env:LOCALAPPDATA 'SmartIsland'
    $backupPath = Join-Path $backupDir ("icon_blacklist_original_" + $safeSerial + ".txt")

    Write-Host ''
    Write-Host 'SMARTISLAND - LIMPIAR ICONOS DE LA DERECHA' -ForegroundColor Cyan
    Write-Host '------------------------------------------'
    Write-Host '1. Ocultar solo indicadores de alarma y VoLTE'
    Write-Host '2. Restaurar los iconos de la derecha como estaban'
    Write-Host '3. Salir sin modificar nada'
    Write-Host '4. Ocultar SOLO el icono adicional VoLTE (mantener alarma)'
    Write-Host ''
    Write-Host 'Se conservan reloj, Wi-Fi, senal, bateria y porcentaje.'
    Write-Host 'Los iconos de NOTIFICACIONES de la IZQUIERDA no se tocan.'
    Write-Host 'Las alarmas y llamadas 4G siguen funcionando normalmente.'
    Write-Host 'La compatibilidad depende del firmware de Motorola.'
    Write-Host ''

    $choice = (Read-Host 'Elegir 1, 2, 3 o 4').Trim()
    switch ($choice) {
        { $_ -eq '1' -or $_ -eq '4' } {
            $original = Read-Blacklist
            if (!(Test-Path -LiteralPath $backupPath)) {
                New-Item -Path $backupDir -ItemType Directory -Force | Out-Null
                # Copia por dispositivo: se escribe antes de aplicar cambios y no se sobrescribe.
                Set-Content -LiteralPath $backupPath -Value $original -Encoding UTF8 -NoNewline
            }
            $entries = New-Object 'System.Collections.Generic.List[string]'
            if ($original -and $original -ne 'null') {
                foreach ($entry in ($original -split ',')) {
                    $clean = $entry.Trim()
                    if ($clean -and !$entries.Contains($clean)) { $entries.Add($clean) }
                }
            }
            # 'alarm_clock' es estandar; las variantes IMS/VoLTE dependen del fabricante.
            # NO incluir slots de wifi, mobile, battery, battery_percentage ni clock.
            $voLteSlots = @('volte','ims_volte','ims_volte2','ims_indicator','ims')
            $slotsToHide = if ($choice -eq '1') { @('alarm_clock') + $voLteSlots } else { $voLteSlots }
            foreach ($slot in $slotsToHide) {
                if (!$entries.Contains($slot)) { $entries.Add($slot) }
            }
            $desired = $entries -join ','
            & $adb -d shell settings put secure icon_blacklist $desired
            if ($LASTEXITCODE -ne 0) {
                throw 'Android rechazo el cambio. El respaldo original sigue guardado.'
            }
            $confirmed = Read-Blacklist
            if ($confirmed -ne $desired) {
                Write-Warning 'Android no guardo exactamente la configuracion solicitada.'
            }
            if ($choice -eq '4') {
                Write-Host 'Se solicito ocultar SOLO VoLTE, sin cambiar el icono de alarma.' -ForegroundColor Green
            } else {
                Write-Host 'Se solicito ocultar alarma y VoLTE.' -ForegroundColor Green
            }
            Write-Host 'Si algun icono persiste, tu firmware no permite ocultarlo con ese identificador.'
            Write-Host 'Para revertir, vuelve a ejecutar Barra-derecha.bat y elegi 2.'
        }
        '2' {
            if (!(Test-Path -LiteralPath $backupPath)) {
                Write-Host 'No hay una configuracion anterior guardada para este telefono. No se modifico nada.'
                exit 0
            }
            $original = (Get-Content -LiteralPath $backupPath -Raw).Trim()
            if (!$original -or $original -eq 'null') {
                & $adb -d shell settings delete secure icon_blacklist
            } else {
                & $adb -d shell settings put secure icon_blacklist $original
            }
            if ($LASTEXITCODE -ne 0) { throw 'No se pudo restaurar la configuracion guardada.' }
            $confirmed = Read-Blacklist
            $expected = if (!$original) { 'null' } else { $original }
            if ($confirmed -ne $expected) {
                Write-Warning 'Android no devolvio el valor esperado. Conservar el respaldo para revisarlo.'
                exit 1
            }
            Remove-Item -LiteralPath $backupPath
            Write-Host 'Restaurada la configuracion original de la derecha.' -ForegroundColor Green
        }
        '3' {
            Write-Host 'Sin cambios.'
        }
        default {
            throw 'Opcion no valida. No se modifico nada.'
        }
    }
    exit 0
} catch {
    Write-Host $_.Exception.Message -ForegroundColor Red
    exit 1
}
