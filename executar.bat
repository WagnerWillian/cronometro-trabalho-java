@echo off
cd /d "%~dp0src"
javac com\wagner\cronometro\*.java
if errorlevel 1 exit /b 1
java com.wagner.cronometro.Main
pause