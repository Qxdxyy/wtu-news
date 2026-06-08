@echo off
setlocal

echo Testing API endpoint...
curl http://127.0.0.1:8081/api/news/list
if errorlevel 1 (
    echo API test failed
) else (
    echo API test passed
)

pause
