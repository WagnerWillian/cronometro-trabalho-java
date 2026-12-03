@echo off
cd /d "%~dp0"

javac -encoding UTF-8 -d out src\com\wagner\cronometro\*.java

if errorlevel 1 (
    echo Erro durante a compilacao.
    pause
    exit /b 1
)

java -cp out com.wagner.cronometro.Main
pause