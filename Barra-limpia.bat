@echo off
setlocal
cd /d "%~dp0"
powershell.exe -NoProfile -ExecutionPolicy Bypass -File "%~dp0Barra-limpia.ps1"
set "RESULT=%ERRORLEVEL%"
echo.
if "%RESULT%"=="0" (echo Listo.) else (echo No se pudo completar. Revisa el mensaje anterior.)
pause
exit /b %RESULT%
