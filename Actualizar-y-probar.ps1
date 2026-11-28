# Smart Island - herramienta local de desarrollo.
# No usa GitHub Actions ni borra datos del dispositivo.
$ErrorActionPreference = 'Stop'
Set-Location -LiteralPath $PSScriptRoot

function Invoke-Checked {
    param([string]$Program, [string[]]$Arguments)
    & $Program @Arguments
    if ($LASTEXITCODE -ne 0) { throw "$Program termino con codigo $LASTEXITCODE" }
}

try {
    Write-Host '[1/5] Comprobando el repositorio...'
    if (!(Test-Path -LiteralPath 'gradlew.bat')) { throw 'Este archivo debe estar en la carpeta raiz del proyecto.' }
    $gitCommand = Get-Command git.exe -ErrorAction SilentlyContinue
    $gitExe = if ($gitCommand) { $gitCommand.Source } else { Join-Path $env:ProgramFiles 'Git\cmd\git.exe' }
    if (!(Test-Path -LiteralPath $gitExe)) { throw 'No se encontro Git para Windows.' }
    $branch = & $gitExe branch --show-current
    if ($LASTEXITCODE -ne 0 -or $branch -ne 'main') { throw 'Abre la rama main antes de actualizar.' }
    $changes = & $gitExe status --porcelain
    if ($LASTEXITCODE -ne 0) { throw 'No se pudo consultar Git.' }
    if ($changes) { throw 'Hay cambios locales sin guardar. No se sobrescribieron archivos. Revisa Git en Android Studio.' }

    Write-Host '[2/5] Descargando cambios...'
    Invoke-Checked $gitExe @('pull','--ff-only','origin','main')
    Invoke-Checked $gitExe @('log','-1','--oneline')

    if (!$env:JAVA_HOME -or !(Test-Path (Join-Path $env:JAVA_HOME 'bin\java.exe'))) {
        $jbr = Join-Path $env:ProgramFiles 'Android\Android Studio\jbr'
        if (Test-Path (Join-Path $jbr 'bin\java.exe')) { $env:JAVA_HOME = $jbr }
        elseif (!(Get-Command java -ErrorAction SilentlyContinue)) {
            throw 'No se encontro Java. Configura JAVA_HOME con el JDK utilizado en Android Studio.'
        }
    }
    $sdk = $null
    if (Test-Path 'local.properties') {
        $line = Get-Content -LiteralPath 'local.properties' | Where-Object { $_ -match '^\s*sdk\.dir\s*=' } | Select-Object -First 1
        if ($line) {
            $sdk = ($line -replace '^\s*sdk\.dir\s*=\s*','').Trim()
            $sdk = $sdk.Replace('\:',':').Replace('\\','\').Replace('\ ',' ')
        }
    }
    $adb = $null
    $sdkCandidates = @($sdk, $env:ANDROID_HOME, $env:ANDROID_SDK_ROOT, (Join-Path $env:LOCALAPPDATA 'Android\Sdk'))
    foreach ($candidate in $sdkCandidates) {
        if ($candidate) {
            $exe = Join-Path $candidate 'platform-tools\adb.exe'
            if (Test-Path -LiteralPath $exe) { $adb = $exe; break }
        }
    }
    if (!$adb) {
        $cmd = Get-Command adb.exe -ErrorAction SilentlyContinue
        if ($cmd) { $adb = $cmd.Source }
    }
    if (!$adb) { throw 'No se encontro ADB. Instala Android SDK Platform-Tools desde el SDK Manager.' }
    $state = & $adb -d get-state
    if ($LASTEXITCODE -ne 0 -or $state -ne 'device') {
        & $adb devices -l
        throw 'Conecta un solo telefono por USB y acepta la depuracion USB.'
    }

    Write-Host '[3/5] Compilando el APK de pruebas (Gradle incremental)...'
    Invoke-Checked (Join-Path $PSScriptRoot 'gradlew.bat') @(':app:assembleDebug')
    $out = Join-Path $PSScriptRoot 'app\build\outputs\apk\debug'
    $metaPath = Join-Path $out 'output-metadata.json'
    if (!(Test-Path $metaPath)) { throw 'No se encontro la informacion del APK generado.' }
    $meta = Get-Content -LiteralPath $metaPath -Raw | ConvertFrom-Json
    if (@($meta.elements).Count -ne 1) { throw 'Se esperaba un unico APK de depuracion.' }
    $apk = Join-Path $out $meta.elements[0].outputFile
    if (!(Test-Path -LiteralPath $apk)) { throw 'No se encontro el APK generado.' }
    $appId = $meta.applicationId
    if ($appId -ne 'com.agupta07505.smartisland.dev') { throw 'Identificador inesperado. No se instalara sobre la aplicacion original.' }

    Write-Host '[4/5] Instalando en el telefono por USB...'
    Invoke-Checked $adb @('-d','install','-r',$apk)

    Write-Host '[5/5] Abriendo Smart Island de pruebas...'
    Invoke-Checked $adb @('-d','shell','am','start','-n',"$appId/com.agupta07505.smartisland.MainActivity")
    Write-Host "Listo. APK actual: $apk" -ForegroundColor Green
    exit 0
} catch {
    Write-Host $_.Exception.Message -ForegroundColor Red
    exit 1
}
