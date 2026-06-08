@echo off
setlocal

cd /d D:	estjavashujukjavawangyewtu-news-serverwtu-news-server

set SERVER_PID=
for /f "tokens=5" %a in ('netstat -ano ^| findstr :8081 ^| findstr LISTENING') do set SERVER_PID=%a
if defined SERVER_PID (
    taskkill /PID %SERVER_PID% /F
)

start cmd /c "java -jar target\news-server-1.0.0.jar"

:WAIT_LOOP
timeout /t 1 >nul
for /f "tokens=5" %a in ('netstat -ano ^| findstr :8081 ^| findstr LISTENING') do set SERVER_PID=%a
if not defined SERVER_PID goto WAIT_LOOP

echo Server started on port 8081
