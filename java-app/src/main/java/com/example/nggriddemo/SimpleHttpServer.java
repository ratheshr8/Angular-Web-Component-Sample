package com.example.nggriddemo;

import com.example.nggriddemo.model.User;
import com.example.nggriddemo.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.*;
import java.net.*;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Simple HTTP Server implementation for Angular Grid Component Demo
 * This version doesn't require Maven or external dependencies
 */
public class SimpleHttpServer {
    private static final int PORT = 8080;
    private static final UserService userService = new UserService();
    private static final ObjectMapper objectMapper = new ObjectMapper();
    
    public static void main(String[] args) {
        try {
            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("Server started on port " + PORT);
            System.out.println("Open your browser and navigate to: http://localhost:" + PORT);
            System.out.println("Press Ctrl+C to stop the server");
            
            while (true) {
                Socket clientSocket = serverSocket.accept();
                new Thread(() -> handleRequest(clientSocket)).start();
            }
        } catch (IOException e) {
            System.err.println("Error starting server: " + e.getMessage());
        }
    }
    
    private static void handleRequest(Socket clientSocket) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {
            
            String requestLine = in.readLine();
            if (requestLine == null) return;
            
            String[] requestParts = requestLine.split(" ");
            String method = requestParts[0];
            String path = requestParts[1];
            
            System.out.println(method + " " + path);
            
            if ("GET".equals(method)) {
                if ("/".equals(path) || "/index.html".equals(path)) {
                    serveIndexPage(out);
                } else if ("/api/users".equals(path)) {
                    serveUsersApi(out);
                } else if (path.startsWith("/api/users/")) {
                    String idStr = path.substring("/api/users/".length());
                    try {
                        Long id = Long.parseLong(idStr);
                        serveUserApi(id, out);
                    } catch (NumberFormatException e) {
                        send404(out);
                    }
                } else if (path.startsWith("/static/")) {
                    serveStaticFile(path, out);
                } else {
                    send404(out);
                }
            } else if ("POST".equals(method) && "/api/users".equals(path)) {
                handleCreateUser(in, out);
            } else if ("PUT".equals(method) && path.startsWith("/api/users/")) {
                String idStr = path.substring("/api/users/".length());
                try {
                    Long id = Long.parseLong(idStr);
                    handleUpdateUser(id, in, out);
                } catch (NumberFormatException e) {
                    send404(out);
                }
            } else if ("DELETE".equals(method) && path.startsWith("/api/users/")) {
                String idStr = path.substring("/api/users/".length());
                try {
                    Long id = Long.parseLong(idStr);
                    handleDeleteUser(id, out);
                } catch (NumberFormatException e) {
                    send404(out);
                }
            } else {
                send404(out);
            }
            
        } catch (IOException e) {
            System.err.println("Error handling request: " + e.getMessage());
        } finally {
            try {
                clientSocket.close();
            } catch (IOException e) {
                System.err.println("Error closing socket: " + e.getMessage());
            }
        }
    }
    
    private static void serveIndexPage(PrintWriter out) {
        out.println("HTTP/1.1 200 OK");
        out.println("Content-Type: text/html; charset=UTF-8");
        out.println();
        
        out.println("<!DOCTYPE html>");
        out.println("<html lang=\"en\">");
        out.println("<head>");
        out.println("    <meta charset=\"UTF-8\">");
        out.println("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
        out.println("    <title>Angular Grid Component Demo - Core Java</title>");
        out.println("    <style>");
        out.println("        body {");
        out.println("            font-family: system-ui, Arial, sans-serif;");
        out.println("            margin: 0;");
        out.println("            padding: 20px;");
        out.println("            background-color: #f5f5f5;");
        out.println("        }");
        out.println("        .container {");
        out.println("            max-width: 1200px;");
        out.println("            margin: 0 auto;");
        out.println("            background: white;");
        out.println("            padding: 20px;");
        out.println("            border-radius: 8px;");
        out.println("            box-shadow: 0 2px 10px rgba(0,0,0,0.1);");
        out.println("        }");
        out.println("        h1 {");
        out.println("            color: #333;");
        out.println("            margin-bottom: 20px;");
        out.println("        }");
        out.println("        .info {");
        out.println("            background: #e3f2fd;");
        out.println("            padding: 15px;");
        out.println("            border-radius: 6px;");
        out.println("            margin-bottom: 20px;");
        out.println("            border-left: 4px solid #2196f3;");
        out.println("        }");
        out.println("    </style>");
        out.println("</head>");
        out.println("<body>");
        out.println("    <div class=\"container\">");
        out.println("        <h1>Angular Grid Component Demo - Core Java</h1>");
        out.println("        ");
        out.println("        <div class=\"info\">");
        out.println("            <strong>This page demonstrates:</strong>");
        out.println("            <ul>");
        out.println("                <li>Angular web component embedded in Core Java application</li>");
        out.println("                <li>Simple HTTP Server implementation (no Maven required)</li>");
        out.println("                <li>In-memory data storage</li>");
        out.println("                <li>REST API integration with the grid component</li>");
        out.println("                <li>Pure Java implementation</li>");
        out.println("            </ul>");
        out.println("        </div>");
        out.println("");
        out.println("        <!-- Angular Grid Component -->");
        out.println("        <ng-grid-element id=\"userGrid\"></ng-grid-element>");
        out.println("");
        out.println("        <!-- Load Angular Elements Bundle -->");
        out.println("        <script src=\"/static/ng-grid-element/main.js\"></script>");
        out.println("        ");
        out.println("        <script>");
        out.println("            // Wait for the custom element to be defined");
        out.println("            customElements.whenDefined('ng-grid-element').then(() => {");
        out.println("                const grid = document.getElementById('userGrid');");
        out.println("                ");
        out.println("                // Configure grid columns");
        out.println("                grid.columns = [");
        out.println("                    { field: 'id', header: 'ID' },");
        out.println("                    { field: 'name', header: 'Name' },");
        out.println("                    { field: 'age', header: 'Age' },");
        out.println("                    { field: 'email', header: 'Email' },");
        out.println("                    { field: 'department', header: 'Department' }");
        out.println("                ];");
        out.println("                ");
        out.println("                // Load data from server");
        out.println("                loadUserData();");
        out.println("                ");
        out.println("                // Listen to grid events");
        out.println("                grid.addEventListener('selectionChange', (e) => {");
        out.println("                    console.log('Selected users:', e.detail);");
        out.println("                });");
        out.println("                ");
        out.println("                grid.addEventListener('rowClick', (e) => {");
        out.println("                    console.log('Clicked user:', e.detail);");
        out.println("                });");
        out.println("                ");
        out.println("                // Function to load user data from REST API");
        out.println("                async function loadUserData() {");
        out.println("                    try {");
        out.println("                        const response = await fetch('/api/users');");
        out.println("                        const users = await response.json();");
        out.println("                        grid.data = users;");
        out.println("                        console.log('Loaded users:', users);");
        out.println("                    } catch (error) {");
        out.println("                        console.error('Error loading users:', error);");
        out.println("                    }");
        out.println("                }");
        out.println("                ");
        out.println("                // Expose loadUserData globally for testing");
        out.println("                window.loadUserData = loadUserData;");
        out.println("            });");
        out.println("        </script>");
        out.println("    </div>");
        out.println("</body>");
        out.println("</html>");
    }
    
    private static void serveUsersApi(PrintWriter out) {
        try {
            String json = objectMapper.writeValueAsString(userService.getAllUsers());
            out.println("HTTP/1.1 200 OK");
            out.println("Content-Type: application/json; charset=UTF-8");
            out.println("Access-Control-Allow-Origin: *");
            out.println();
            out.println(json);
        } catch (Exception e) {
            send500(out, e.getMessage());
        }
    }
    
    private static void serveUserApi(Long id, PrintWriter out) {
        User user = userService.getUserById(id);
        if (user != null) {
            try {
                String json = objectMapper.writeValueAsString(user);
                out.println("HTTP/1.1 200 OK");
                out.println("Content-Type: application/json; charset=UTF-8");
                out.println("Access-Control-Allow-Origin: *");
                out.println();
                out.println(json);
            } catch (Exception e) {
                send500(out, e.getMessage());
            }
        } else {
            send404(out);
        }
    }
    
    private static void handleCreateUser(BufferedReader in, PrintWriter out) {
        try {
            StringBuilder body = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null && !line.isEmpty()) {
                body.append(line);
            }
            
            User user = objectMapper.readValue(body.toString(), User.class);
            User createdUser = userService.addUser(user);
            String json = objectMapper.writeValueAsString(createdUser);
            
            out.println("HTTP/1.1 201 Created");
            out.println("Content-Type: application/json; charset=UTF-8");
            out.println("Access-Control-Allow-Origin: *");
            out.println();
            out.println(json);
        } catch (Exception e) {
            send400(out, "Invalid user data: " + e.getMessage());
        }
    }
    
    private static void handleUpdateUser(Long id, BufferedReader in, PrintWriter out) {
        try {
            StringBuilder body = new StringBuilder();
            String line;
            while ((line = in.readLine()) != null && !line.isEmpty()) {
                body.append(line);
            }
            
            User user = objectMapper.readValue(body.toString(), User.class);
            User updatedUser = userService.updateUser(id, user);
            if (updatedUser != null) {
                String json = objectMapper.writeValueAsString(updatedUser);
                out.println("HTTP/1.1 200 OK");
                out.println("Content-Type: application/json; charset=UTF-8");
                out.println("Access-Control-Allow-Origin: *");
                out.println();
                out.println(json);
            } else {
                send404(out);
            }
        } catch (Exception e) {
            send400(out, "Invalid user data: " + e.getMessage());
        }
    }
    
    private static void handleDeleteUser(Long id, PrintWriter out) {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            out.println("HTTP/1.1 204 No Content");
            out.println("Access-Control-Allow-Origin: *");
            out.println();
        } else {
            send404(out);
        }
    }
    
    private static void serveStaticFile(String path, PrintWriter out) {
        try {
            String resourcePath = path.substring(1); // Remove leading slash
            InputStream inputStream = SimpleHttpServer.class.getClassLoader().getResourceAsStream(resourcePath);
            
            if (inputStream != null) {
                String contentType = getContentType(path);
                out.println("HTTP/1.1 200 OK");
                out.println("Content-Type: " + contentType);
                out.println();
                
                // Copy resource to output
                byte[] buffer = new byte[4096];
                int bytesRead;
                while ((bytesRead = inputStream.read(buffer)) != -1) {
                    // Note: This is a simplified version - in production, you'd want to handle binary data properly
                    out.print(new String(buffer, 0, bytesRead));
                }
                inputStream.close();
            } else {
                send404(out);
            }
        } catch (Exception e) {
            send500(out, e.getMessage());
        }
    }
    
    private static String getContentType(String path) {
        if (path.endsWith(".js")) return "application/javascript";
        if (path.endsWith(".css")) return "text/css";
        if (path.endsWith(".html")) return "text/html";
        if (path.endsWith(".json")) return "application/json";
        if (path.endsWith(".png")) return "image/png";
        if (path.endsWith(".jpg") || path.endsWith(".jpeg")) return "image/jpeg";
        if (path.endsWith(".gif")) return "image/gif";
        return "application/octet-stream";
    }
    
    private static void send404(PrintWriter out) {
        out.println("HTTP/1.1 404 Not Found");
        out.println("Content-Type: text/plain");
        out.println();
        out.println("404 Not Found");
    }
    
    private static void send400(PrintWriter out, String message) {
        out.println("HTTP/1.1 400 Bad Request");
        out.println("Content-Type: application/json");
        out.println();
        out.println("{\"error\": \"" + message + "\"}");
    }
    
    private static void send500(PrintWriter out, String message) {
        out.println("HTTP/1.1 500 Internal Server Error");
        out.println("Content-Type: application/json");
        out.println();
        out.println("{\"error\": \"" + message + "\"}");
    }
}
