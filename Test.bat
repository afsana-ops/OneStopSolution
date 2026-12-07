@echo off
setlocal
cd /d "%~dp0"
set "JAVA=java.exe"
if defined JAVA_HOME if exist "%JAVA_HOME%\bin\java.exe" set "JAVA=%JAVA_HOME%\bin\java.exe"
for %%T in (SelfTest ProposalTest UpgradeTest CourseDemo GuiTest LifecycleGuiTest UpgradeGuiTest) do (
 "%JAVA%" -cp CampusAssist.jar campusassist.%%T
 if errorlevel 1 (pause & exit /b 1)
)
pause
