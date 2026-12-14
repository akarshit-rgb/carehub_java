
@echo off
cd /d "%~dp0"

if not exist out mkdir out

echo Compiling CareHub...

for /r src %%f in (*.java) do (
    if not defined SOURCES (
        set SOURCES="%%f"
    ) else (
        call set SOURCES=%%SOURCES%% "%%f"
    )
)

javac -cp "lib\mysql-connector-j-26.10.0.jar" -d out %SOURCES%

if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b 1
)

echo Starting CareHub...

java -cp "out;lib\mysql-connector-j-26.10.0.jar" com.carehubb.Main

pause
