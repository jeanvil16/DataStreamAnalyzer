@echo off
echo Building Docker image for Data Stream Analyzer...
docker build -t data-stream-analyzer .
if %errorlevel% equ 0 (
    echo Docker image built successfully!
    echo.
    echo To run the container, use: docker-run.bat
) else (
    echo Docker build failed!
)
pause
