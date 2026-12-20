@echo off
chcp 65001 >nul
cls
title --- JAVA PROJECT ---


color 3
echo ========================================
echo   ЭТАП 1: КОМПИЛЯЦИЯ
echo ========================================
color 0
call mvn compile
if errorlevel 1 goto fail

cls

color 3
echo.
echo ========================================
echo   ЭТАП 2: СБОРКА JAR
echo ========================================
color 0
call mvn package
if errorlevel 1 goto fail

cls

java -jar out/console-game-1.0-SNAPSHOT.jar
goto :eof

:fail
echo Ошибка сборки!
exit /b 1