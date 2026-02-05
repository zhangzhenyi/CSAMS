@echo off
echo ========================================
echo CSAMS Backend Compile Log
echo ========================================
cd /d d:\projects\CSAMS\back
echo Cleaning...
D:\software\apache-maven-3.9.12\bin\mvn clean
echo.
echo Compiling...
D:\software\apache-maven-3.9.12\bin\mvn compile
echo.
echo ========================================
if %errorlevel% equ 0 (
    echo Compilation SUCCESS
) else (
    echo Compilation FAILED with error code %errorlevel%
)
echo ========================================
pause
