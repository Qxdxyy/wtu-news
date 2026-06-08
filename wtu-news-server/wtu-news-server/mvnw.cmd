@echo off
setlocal

set JAVA_CMD=java
set JAR_FILE=%~dp0target\news-server-1.0.0.jar

if not exist "%JAR_FILE%" (
    echo Error: JAR file not found at %JAR_FILE%
    pause
    exit /b 1
)

%JAVA_CMD% -jar "%JAR_FILE%" %*
