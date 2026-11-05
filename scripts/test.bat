@echo off
cd /d "%~dp0\.."
call scripts\build.bat
if errorlevel 1 exit /b 1
if not exist out\test mkdir out\test
dir /s /b src\test\java\*.java > out\sources-test.txt
javac --release 17 -cp out\main -d out\test @out\sources-test.txt
if errorlevel 1 exit /b 1
java -cp out\main;out\test ie.ul.records.AllTests
