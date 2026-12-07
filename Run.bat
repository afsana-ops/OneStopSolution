@echo off
setlocal
cd /d "%~dp0"
set "JAVA=java.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA=%JAVA_HOME%\bin\java.exe"
"%JAVA%" -version >nul 2>&1
if errorlevel 1 (
 echo Java not found. Install JDK 17 or 21 and reopen this window.
 pause
 exit /b 1
)
if not exist CampusAssist.jar (
 echo CampusAssist.jar is missing. Extract the complete ZIP first.
 pause
 exit /b 1
)
"%JAVA%" -jar CampusAssist.jar %*
if errorlevel 1 pause
