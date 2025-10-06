@echo off
echo Compiling Angular Grid Component Demo - Core Java Application (No Dependencies)
echo.

REM Check if Java is available
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or later
    pause
    exit /b 1
)

echo Creating output directory...
if not exist "target\classes" mkdir target\classes

echo Compiling Java source files...
javac -d target\classes src\main\java\com\example\nggriddemo\model\User.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile User.java
    pause
    exit /b 1
)

javac -d target\classes src\main\java\com\example\nggriddemo\service\UserService.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile UserService.java
    pause
    exit /b 1
)

javac -d target\classes src\main\java\com\example\nggriddemo\NoDependencyHttpServer.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile NoDependencyHttpServer.java
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo To run the application:
echo java -cp target\classes com.example.nggriddemo.NoDependencyHttpServer
echo.
echo The server will start on http://localhost:8080
echo.
pause
