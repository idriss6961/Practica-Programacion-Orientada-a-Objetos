@echo off
chcp 65001 > nul
title Alquiler Vacacional - Practica Obligatoria 3

echo ==========================================
echo   COMPILANDO PROYECTO ALQUILER VACACIONAL
echo ==========================================

if not exist bin mkdir bin

javac -encoding UTF-8 -d bin Clases\*.java MainPOO.java

if %errorlevel% neq 0 (
    echo.
    echo [ERROR] Ha fallado la compilacion. Revisa los errores arriba.
    pause
    exit /b %errorlevel%
)

echo.
echo Compilacion exitosa. Iniciando programa...
echo ==========================================
echo.

java -cp bin MainPOO

echo.
echo ==========================================
echo   PROGRAMA FINALIZADO
echo ==========================================
pause