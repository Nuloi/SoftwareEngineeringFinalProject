@echo off
cd /d "%~dp0"
if exist out rmdir /s /q out
mkdir out\classes
dir /s /b src\*.java > out\sources.txt
javac -encoding UTF-8 -cp lib\gson-2.11.0.jar -d out\classes @out\sources.txt || goto error
cd out\classes
jar xf ..\..\lib\gson-2.11.0.jar
if exist META-INF rmdir /s /q META-INF
if exist module-info.class del module-info.class
cd ..\..
if not exist dist mkdir dist
jar cfe dist\RPG.jar rpg.start.GameStart -C out\classes . || goto error
echo Build OK: dist\RPG.jar
pause
exit /b 0
:error
echo Build failed
pause
exit /b 1
