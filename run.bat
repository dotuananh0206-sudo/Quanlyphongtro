@echo off
title TroManager - Quan ly phong tro
cd /d "%~dp0"
echo ========================================================
echo   TroManager - Phan mem quan ly phong tro (JavaFX)
echo   Dang khoi dong ung dung...
echo ========================================================
call mvnw.cmd javafx:run
if %ERRORLEVEL% NEQ 0 (
    echo.
    echo Co loi khi khoi chay ung dung! Nhan phim bat ky de thoat...
    pause >nul
)