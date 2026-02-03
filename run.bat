@echo off
echo Building Project...
call mvn clean install
if %errorlevel% neq 0 (
    echo Build failed.
    pause
    exit /b %errorlevel%
)

echo.
echo Starting Vital Signs Monitoring System...
echo Web Interface will be at: http://localhost:4567
echo Console Interface is active below.
echo.
call mvn exec:java -Dexec.mainClass="com.meditrack.Main"
pause
