@echo off
setlocal

set SERVER_PID=
for /f "tokens=5" %a in ('netstat -ano ^| findstr :8081 ^| findstr LISTENING') do set SERVER_PID=%a
if defined SERVER_PID (
    taskkill /PID %SERVER_PID% /F
)

start cmd /c "D:	estjavashujukjavawangyewtu-news-serverwtu-news-serverun-server.cmd"
:WAIT_LOOP
timeout /t 1 >nul
for /f "tokens=5" %a in ('netstat -ano ^| findstr :8081 ^| findstr LISTENING') do set SERVER_PID=%a
if not defined SERVER_PID goto WAIT_LOOP

echo Server started on port 8081

start cmd /c "D:	estjavashujukjavawangyewtu-news-serverwtu-news-server	est-api.cmd"

pause
