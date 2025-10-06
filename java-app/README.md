# Angular Grid Component Demo - Core Java Application

This is a **core Java application** using embedded Jetty server that demonstrates how to use the Angular web component (`ng-grid-element`) in a server-side Java application **without Spring Boot**.

## Features

- **Core Java 17** with embedded Jetty server
- **Pure servlet-based** web application
- **In-memory data storage** with HashMap
- **REST API** endpoints for CRUD operations
- **Angular web component** embedded in server-side rendered pages
- **Jackson JSON** processing
- **SLF4J + Logback** logging

## Project Structure

```
java-app/
├── pom.xml                                    # Maven dependencies
├── src/main/java/com/example/nggriddemo/
│   ├── NgGridDemoApplication.java            # Main application with Jetty server
│   ├── model/User.java                       # User data model
│   ├── service/UserService.java              # In-memory data service
│   └── servlet/
│       ├── WebServlet.java                   # Serves HTML pages
│       ├── ApiServlet.java                   # REST API endpoints
│       └── StaticResourceServlet.java        # Serves static files
└── src/main/resources/
    └── static/ng-grid-element/main.js         # Angular web component bundle
```

## Dependencies

- **Jetty 12.0.3** - Embedded web server
- **Jackson 2.16.0** - JSON processing
- **SLF4J + Logback** - Logging framework
- **Maven Shade Plugin** - Creates executable JAR

## Setup Instructions

### 1. Copy the Angular Web Component Bundle

First, build the Angular component and copy the bundle to the Java app:

```bash
# From the Angular component project root
npm run build:wc
copy dist\ng-grid-element\main.js java-app\src\main\resources\static\ng-grid-element\main.js
```

### 2. Run the Java Application

**Prerequisites:** Java 17+ and Maven 3.6+ installed

```bash
cd java-app


# Option 1: Run with Maven
mvn compile exec:java -Dexec.mainClass="com.example.nggriddemo.NgGridDemoApplication"

# Option 2: Build and run JAR
mvn clean package
java -jar target/ng-grid-demo-1.0.0.jar

# Option 3: If Maven is not available, compile manually
# javac -cp "lib/*" -d target/classes src/main/java/com/example/nggriddemo/**/*.java
# java -cp "target/classes:lib/*" com.example.nggriddemo.NgGridDemoApplication
```

**Note:** If you don't have Maven installed, you can download the required JAR files manually:
- Jetty 11.0.17 (jetty-server, jetty-servlet, jetty-webapp)
- Jackson 2.16.0 (jackson-core, jackson-databind)
- SLF4J 2.0.9 (slf4j-api)
- Logback 1.4.11 (logback-classic)

The application will start on `http://localhost:8080`

## Usage

### Web Interface
- Visit `http://localhost:8080` to see the grid component
- The grid displays user data from in-memory storage
- Features include sorting, paging, selection, and sample controls

### REST API Endpoints

- `GET /api/users` - Get all users
- `GET /api/users/{id}` - Get user by ID
- `POST /api/users` - Create a new user
- `PUT /api/users/{id}` - Update a user
- `DELETE /api/users/{id}` - Delete a user by ID

### Example API Usage

```bash
# Get all users
curl http://localhost:8080/api/users

# Get user by ID
curl http://localhost:8080/api/users/1

# Create a new user
curl -X POST http://localhost:8080/api/users \
  -H "Content-Type: application/json" \
  -d '{"name":"John Doe","age":30,"email":"john@example.com","department":"Engineering"}'

# Update a user
curl -X PUT http://localhost:8080/api/users/1 \
  -H "Content-Type: application/json" \
  -d '{"name":"John Smith","age":31,"email":"john.smith@example.com","department":"Engineering"}'

# Delete a user
curl -X DELETE http://localhost:8080/api/users/1
```

## Architecture

### Core Components

1. **NgGridDemoApplication** - Main class that starts the Jetty server
2. **UserService** - In-memory data storage and business logic
3. **WebServlet** - Serves the main HTML page with embedded grid
4. **ApiServlet** - Handles REST API requests for CRUD operations
5. **StaticResourceServlet** - Serves static files (JS, CSS, etc.)

### Data Flow

1. Jetty server starts and registers servlets
2. WebServlet serves HTML page with Angular component
3. Browser loads Angular web component bundle
4. JavaScript fetches data from ApiServlet (`/api/users`)
5. Data is passed to the grid component
6. Grid renders with server-side data

### Key Differences from Spring Boot

- **No dependency injection** - Services are manually instantiated
- **No annotations** - Pure servlet-based approach
- **No auto-configuration** - Everything is explicitly configured
- **Smaller footprint** - Only essential dependencies
- **More control** - Direct servlet and server configuration

## Customization

### Adding New Endpoints

Extend the `ApiServlet` class:

```java
// In ApiServlet.doGet()
if ("/api/departments".equals(path)) {
    handleGetDepartments(response);
}

private void handleGetDepartments(HttpServletResponse response) throws IOException {
    List<String> departments = userService.getAllDepartments();
    sendJsonResponse(response, departments);
}
```

### Adding New Data Fields

1. Update the `User` model in `User.java`
2. Modify the columns configuration in `WebServlet.java`:
```java
grid.columns = [
    { field: 'id', header: 'ID' },
    { field: 'name', header: 'Name' },
    { field: 'age', header: 'Age' },
    { field: 'email', header: 'Email' },
    { field: 'department', header: 'Department' },
    { field: 'newField', header: 'New Field' }  // Add new column
];
```

### Database Integration

Replace the in-memory `UserService` with a database-backed implementation:

```java
public class DatabaseUserService implements UserService {
    private final Connection connection;
    
    public DatabaseUserService(String jdbcUrl) {
        this.connection = DriverManager.getConnection(jdbcUrl);
    }
    
    // Implement database operations
}
```

## Production Considerations

- Add connection pooling for database connections
- Implement proper error handling and logging
- Add input validation and sanitization
- Configure HTTPS and security headers
- Add monitoring and health checks
- Use external configuration files
- Implement proper session management

## Advantages of Core Java Approach

- **Lightweight** - No framework overhead
- **Fast startup** - Minimal dependencies
- **Full control** - Direct servlet and server configuration
- **Easy debugging** - Simple, linear code flow
- **Small JAR size** - Only essential dependencies included
- **Learning** - Understanding of servlet fundamentals

## License

MIT