@echo off
echo Compiling Bank Management System...
if not exist bin mkdir bin
javac -d bin -encoding UTF-8 src\main\java\bank\*.java src\main\java\bank\model\*.java src\main\java\bank\service\*.java
if %errorlevel% == 0 (
    echo Compilation successful!
    echo.
    echo To run the application, use: run.bat
) else (
    echo Compilation failed!
    pause
)

