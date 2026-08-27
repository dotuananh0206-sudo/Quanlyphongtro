@echo off
setlocal EnableExtensions EnableDelayedExpansion
cd /d "%~dp0"

title TroManager ModernUI - Build and Run
set "JAR=QuanLyPhongTro_ModernUI.jar"
set "BUILD=.build"

echo [1/4] Closing the running ModernUI application...
powershell -NoProfile -ExecutionPolicy Bypass -Command "$jar = [IO.Path]::GetFullPath('%JAR%'); $ids = @(Get-WmiObject Win32_Process | Where-Object { $_.CommandLine -like ('*' + $jar + '*') } | ForEach-Object { $_.ProcessId }); $ids | ForEach-Object { Stop-Process -Id $_ -Force -ErrorAction SilentlyContinue }; $ids | ForEach-Object { Wait-Process -Id $_ -Timeout 10 -ErrorAction SilentlyContinue }"

if not exist "%JAR%" (
    echo ERROR: %JAR% was not found.
    pause
    exit /b 1
)

if exist "%BUILD%" rmdir /s /q "%BUILD%"
mkdir "%BUILD%"

set "SOURCES="
for /r "src" %%F in (*.java) do set "SOURCES=!SOURCES! "%%F""

if not defined SOURCES (
    echo ERROR: No Java source files were found in src.
    pause
    exit /b 1
)

echo [2/4] Compiling Java source files...
javac -encoding UTF-8 -cp "%JAR%" -d "%BUILD%" %SOURCES%
if errorlevel 1 (
    echo ERROR: Compilation failed. The old JAR was not replaced.
    rmdir /s /q "%BUILD%"
    pause
    exit /b 1
)

echo [3/4] Updating %JAR%...
jar uf "%JAR%" -C "%BUILD%" .
if errorlevel 1 (
    echo ERROR: Could not update the JAR.
    rmdir /s /q "%BUILD%"
    pause
    exit /b 1
)

rmdir /s /q "%BUILD%"
echo [4/4] Starting TroManager...
start "TroManager ModernUI" javaw -jar "%CD%\%JAR%"
exit /b 0
