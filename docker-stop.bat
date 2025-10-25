@echo off
echo Stopping Data Stream Analyzer container...
docker stop data-stream-analyzer
docker rm data-stream-analyzer
echo Container stopped and removed!
pause
