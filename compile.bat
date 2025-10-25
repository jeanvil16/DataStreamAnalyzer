@echo off
echo Compiling Java files...
javac -d bin -cp "lib\gson-2.8.9.jar" src\main\java\com\datalog\*.java
if %errorlevel% equ 0 (
    echo Compilation successful!
) else (
    echo Compilation failed!
)
pause
