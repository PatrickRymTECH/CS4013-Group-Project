@echo off
cd /d "%~dp0\.."
if not exist out mkdir out
if not exist docs\javadoc mkdir docs\javadoc
dir /s /b src\main\java\*.java > out\sources-main.txt
javadoc -d docs\javadoc -protected -author -version @out\sources-main.txt
echo Javadoc written to docs\javadoc\index.html
