@echo off
cd /d "%~dp0\.."
if not exist out\main mkdir out\main
dir /s /b src\main\java\*.java > out\sources-main.txt
javac --release 17 -d out\main @out\sources-main.txt
if errorlevel 1 exit /b 1
echo Build OK
