@echo off
setlocal
cd /d "%~dp0"
set "JAVAC=javac.exe"
set "JAR=jar.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\javac.exe" set "JAVAC=%JAVA_HOME%\bin\javac.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\jar.exe" set "JAR=%JAVA_HOME%\bin\jar.exe"
if not exist build mkdir build
"%JAVAC%" --release 17 -encoding UTF-8 -d build src\campusassist\*.java
if errorlevel 1 exit /b 1
"%JAR%" --create --file CampusAssist.jar --main-class campusassist.Main -C build .
