@echo off
echo ========================================
echo Clinic Management System - Build Script
echo ========================================
echo.

echo [1/3] Cleaning previous build...
if exist bin rmdir /s /q bin
mkdir bin

echo [2/3] Compiling Java files...
javac -d bin -sourcepath src src/ClinicManagementSystem.java

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Compilation failed!
    pause
    exit /b %errorlevel%
)

echo [3/3] Running application...
echo.
java -cp bin ClinicManagementSystem

echo.
echo Application closed.
pause

