#!/bin/bash

echo "Starting Angular Grid Component Demo - Core Java Application"
echo

# Check if Java is available
if ! command -v java &> /dev/null; then
    echo "ERROR: Java is not installed or not in PATH"
    echo "Please install Java 17 or later"
    exit 1
fi

# Check if Maven is available
if ! command -v mvn &> /dev/null; then
    echo "WARNING: Maven is not installed or not in PATH"
    echo
    echo "Please install Maven 3.6+ or use one of these options:"
    echo "1. Install Maven from https://maven.apache.org/download.cgi"
    echo "2. Use an IDE like IntelliJ IDEA or Eclipse"
    echo "3. Download JAR files manually and compile with javac"
    echo
    echo "For manual compilation, you need these JAR files:"
    echo "- Jetty 11.0.17 (jetty-server, jetty-servlet, jetty-webapp)"
    echo "- Jackson 2.16.0 (jackson-core, jackson-databind)"
    echo "- SLF4J 2.0.9 (slf4j-api)"
    echo "- Logback 1.4.11 (logback-classic)"
    echo
    exit 1
fi

echo "Compiling and running the application..."
echo

# Compile and run with Maven
mvn compile exec:java -Dexec.mainClass="com.example.nggriddemo.NgGridDemoApplication"

if [ $? -ne 0 ]; then
    echo
    echo "ERROR: Failed to start the application"
    echo "Please check the error messages above"
    exit 1
fi
