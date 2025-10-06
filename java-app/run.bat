@echo off
echo Starting Angular Grid Component Demo - Core Java Application
echo.

REM Check if Java is available
java -version >nul 2>&1
if %errorlevel% neq 0 (
    echo ERROR: Java is not installed or not in PATH
    echo Please install Java 17 or later
    pause
    exit /b 1
)

REM Check if Maven is available
mvn -version >nul 2>&1
if %errorlevel% neq 0 (
    echo WARNING: Maven is not installed or not in PATH
    echo.
    echo Please install Maven 3.6+ or use one of these options:
    echo 1. Install Maven from https://maven.apache.org/download.cgi
    echo 2. Use an IDE like IntelliJ IDEA or Eclipse
    echo 3. Download JAR files manually and compile with javac
    echo.
    echo For manual compilation, you need these JAR files:
    echo - Jetty 11.0.17 (jetty-server, jetty-servlet, jetty-webapp)
    echo - Jackson 2.16.0 (jackson-core, jackson-databind)
    echo - SLF4J 2.0.9 (slf4j-api)
    echo - Logback 1.4.11 (logback-classic)
    echo.
    pause
    exit /b 1
)

echo Compiling and running the application...
echo.

REM Compile and run with Maven
mvn compile exec:java -Dexec.mainClass="com.example.nggriddemo.NgGridDemoApplication"

if %errorlevel% neq 0 (
    echo.
    echo ERROR: Failed to start the application
    echo Please check the error messages above
    pause
    exit /b 1
)

pause
