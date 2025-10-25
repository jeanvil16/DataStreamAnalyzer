@echo off
echo Starting Data Stream Analyzer in Docker...
docker run -d -p 8080:8080 --name data-stream-analyzer data-stream-analyzer
if %errorlevel% equ 0 (
    echo Container started successfully!
    echo.
    echo Access the application at: http://localhost:8080
    echo.
    echo To view logs: docker logs -f data-stream-analyzer
    echo To stop: docker stop data-stream-analyzer
    echo To remove: docker rm data-stream-analyzer
) else (
    echo Failed to start container!
)
pause
