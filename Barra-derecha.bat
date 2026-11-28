@echo off
setlocal
cd /d "%~dp0"
powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0Barra-derecha.ps1"
set "RESULT=%ERRORLEVEL%"
echo.
if "%RESULT%"=="0" (echo Operacion terminada.) else (echo Operacion detenida. Revisa el mensaje anterior.)
pause
exit /b %RESULT%
