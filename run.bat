@echo off
setlocal
cd /d "%~dp0"

REM Set JAVAFX_LIB to the lib folder of your JavaFX SDK if it is not in the default location.
if not defined JAVAFX_LIB set "JAVAFX_LIB=%USERPROFILE%\Downloads\openjfx-27.0.1.1_windows-x64_bin-sdk\javafx-sdk-27.0.1.1\lib"

if not exist "%JAVAFX_LIB%\javafx.controls.jar" (
    echo ERROR: JavaFX SDK was not found.
    echo Edit JAVAFX_LIB in this file to point to your JavaFX SDK lib folder.
    echo Example: set "JAVAFX_LIB=C:\path\to\javafx-sdk\lib"
    pause
    exit /b 1
)

if not exist out mkdir out
javac --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -d out *.java
if errorlevel 1 (
    echo Compilation failed.
    pause
    exit /b 1
)

java --enable-native-access=javafx.graphics --module-path "%JAVAFX_LIB%" --add-modules javafx.controls -cp out Main
pause
