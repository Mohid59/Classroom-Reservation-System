@echo off
REM ============================================================
REM  Classroom Reservation System - compile and run
REM  Double-click this file to build and start the app.
REM ============================================================

set JAVA_HOME=C:\Users\as\.vscode\extensions\redhat.java-1.54.0-win32-x64\jre\21.0.10-win32-x86_64
set CONNECTOR=lib\mysql-connector-j-9.1.0.jar

echo Compiling...
dir /s /b src\*.java > sources.txt
"%JAVA_HOME%\bin\javac.exe" -d out @sources.txt
del sources.txt
if errorlevel 1 (
    echo COMPILE FAILED.
    pause
    exit /b
)

echo Starting app...
"%JAVA_HOME%\bin\java.exe" -cp "out;%CONNECTOR%" app.Main
pause
