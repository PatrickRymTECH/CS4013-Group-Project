@echo off
cd /d "%~dp0\.."
call scripts\build.bat
if errorlevel 1 exit /b 1
java -cp out\main ie.ul.records.Main
