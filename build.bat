@echo off
chcp 65001 >nul

if exist build rmdir /s /q build
if exist CaveAdventure.jar del CaveAdventure.jar
mkdir build

javac -encoding UTF-8 -d build src\*.java
if errorlevel 1 (
    echo Compilation failed!
    pause
    exit /b 1
)

xcopy /E /I /Y res build\res

echo Main-Class: Main> MANIFEST.MF

jar cfm CaveAdventure.jar MANIFEST.MF -C build .

xcopy /E /I /Y res res

rmdir /s /q build
del MANIFEST.MF

echo.
echo [OK] CaveAdventure.jar assembled!
echo Run with: java -jar CaveAdventure.jar
pause