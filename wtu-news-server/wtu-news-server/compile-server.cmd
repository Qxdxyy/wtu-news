@echo off
setlocal

cd /d D:	estjavashujukjavawangyewtu-news-serverwtu-news-server

echo Compiling server...
javac -source 11 -target 11 -cp srcmainjava srcmainjavacomwtu
ewsMinimalApp.java
if errorlevel 1 (
    echo Compilation failed
    pause
    exit /b 1
)

echo Building JAR...
jar cf news-server.jar srcmainjavacomwtu
ewsMinimalApp.class
if errorlevel 1 (
    echo JAR build failed
    pause
    exit /b 1
)

echo Starting server...
java -jar news-server.jar

pause
