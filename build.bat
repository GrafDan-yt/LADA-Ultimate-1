@echo off
setlocal
where gradle >nul 2>nul
if errorlevel 1 (
  echo Gradle is not installed or is not on PATH.
  echo Install Gradle 8.x and Java 17, then run this file again.
  pause
  exit /b 1
)
gradle --no-daemon build
if errorlevel 1 (
  echo Build failed. Copy the full output and send it to ChatGPT.
  pause
  exit /b 1
)
echo Build successful. JAR files are in build\libs\
pause
