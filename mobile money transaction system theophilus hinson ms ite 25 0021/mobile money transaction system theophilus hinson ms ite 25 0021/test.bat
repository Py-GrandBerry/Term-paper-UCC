@echo off
setlocal
cd /d "%~dp0"
set "OUT_DIR=%TEMP%\mobile-money-theophilus-hinson-test-out"
if exist "%OUT_DIR%" rmdir /s /q "%OUT_DIR%"
mkdir "%OUT_DIR%"
javac -d "%OUT_DIR%" src\com\mobilemoney\system\*.java src\com\mobilemoney\system\exception\*.java src\com\mobilemoney\system\formatter\*.java src\com\mobilemoney\system\gui\*.java src\com\mobilemoney\system\model\*.java src\com\mobilemoney\system\service\*.java
if errorlevel 1 (
  echo Build failed.
  pause
  exit /b 1
)
java -cp "%OUT_DIR%" com.mobilemoney.system.TestHarness
