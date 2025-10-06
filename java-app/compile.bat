@echo off
echo Compiling Angular Grid Component Demo - Core Java Application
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

javac -d target\classes src\main\java\com\example\nggriddemo\SimpleHttpServer.java
if %errorlevel% neq 0 (
    echo ERROR: Failed to compile SimpleHttpServer.java
    echo Note: This version requires Jackson library for JSON processing
    echo You can download jackson-core-2.16.0.jar and jackson-databind-2.16.0.jar
    echo and add them to the classpath: javac -cp "lib/*" -d target\classes src\main\java\com\example\nggriddemo\SimpleHttpServer.java
    pause
    exit /b 1
)

echo Compilation successful!
echo.
echo To run the application:
echo java -cp target\classes com.example.nggriddemo.SimpleHttpServer
echo.
echo Note: If you get ClassNotFoundException for Jackson, download these JAR files:
echo - jackson-core-2.16.0.jar
echo - jackson-databind-2.16.0.jar
echo - jackson-annotations-2.16.0.jar
echo.
echo Then run: java -cp "target\classes;lib\*" com.example.nggriddemo.SimpleHttpServer
echo.
pause
