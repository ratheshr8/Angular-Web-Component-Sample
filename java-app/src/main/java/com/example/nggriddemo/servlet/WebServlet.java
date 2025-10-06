package com.example.nggriddemo.servlet;

import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;

public class WebServlet extends HttpServlet {
    
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String path = request.getRequestURI();
        
        if ("/".equals(path) || "/index.html".equals(path)) {
            serveIndexPage(response);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }
    
    private void serveIndexPage(HttpServletResponse response) throws IOException {
        response.setContentType("text/html;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);
        
        try (PrintWriter writer = response.getWriter()) {
            writer.println("<!DOCTYPE html>");
            writer.println("<html lang=\"en\">");
            writer.println("<head>");
            writer.println("    <meta charset=\"UTF-8\">");
            writer.println("    <meta name=\"viewport\" content=\"width=device-width, initial-scale=1.0\">");
            writer.println("    <title>Angular Grid Component Demo - Core Java</title>");
            writer.println("    <style>");
            writer.println("        body {");
            writer.println("            font-family: system-ui, Arial, sans-serif;");
            writer.println("            margin: 0;");
            writer.println("            padding: 20px;");
            writer.println("            background-color: #f5f5f5;");
            writer.println("        }");
            writer.println("        .container {");
            writer.println("            max-width: 1200px;");
            writer.println("            margin: 0 auto;");
            writer.println("            background: white;");
            writer.println("            padding: 20px;");
            writer.println("            border-radius: 8px;");
            writer.println("            box-shadow: 0 2px 10px rgba(0,0,0,0.1);");
            writer.println("        }");
            writer.println("        h1 {");
            writer.println("            color: #333;");
            writer.println("            margin-bottom: 20px;");
            writer.println("        }");
            writer.println("        .info {");
            writer.println("            background: #e3f2fd;");
            writer.println("            padding: 15px;");
            writer.println("            border-radius: 6px;");
            writer.println("            margin-bottom: 20px;");
            writer.println("            border-left: 4px solid #2196f3;");
            writer.println("        }");
            writer.println("    </style>");
            writer.println("</head>");
            writer.println("<body>");
            writer.println("    <div class=\"container\">");
            writer.println("        <h1>Angular Grid Component Demo - Core Java</h1>");
            writer.println("        ");
            writer.println("        <div class=\"info\">");
            writer.println("            <strong>This page demonstrates:</strong>");
            writer.println("            <ul>");
            writer.println("                <li>Angular web component embedded in Core Java application</li>");
            writer.println("                <li>Embedded Jetty server with servlets</li>");
            writer.println("                <li>In-memory data storage</li>");
            writer.println("                <li>REST API integration with the grid component</li>");
            writer.println("                <li>No Spring Boot - pure Java implementation</li>");
            writer.println("            </ul>");
            writer.println("        </div>");
            writer.println("");
            writer.println("        <!-- Angular Grid Component -->");
            writer.println("        <ng-grid-element id=\"userGrid\"></ng-grid-element>");
            writer.println("");
            writer.println("        <!-- Load Angular Elements Bundle -->");
            writer.println("        <script src=\"/static/ng-grid-element/main.js\"></script>");
            writer.println("        ");
            writer.println("        <script>");
            writer.println("            // Wait for the custom element to be defined");
            writer.println("            customElements.whenDefined('ng-grid-element').then(() => {");
            writer.println("                const grid = document.getElementById('userGrid');");
            writer.println("                ");
            writer.println("                // Configure grid columns");
            writer.println("                grid.columns = [");
            writer.println("                    { field: 'id', header: 'ID' },");
            writer.println("                    { field: 'name', header: 'Name' },");
            writer.println("                    { field: 'age', header: 'Age' },");
            writer.println("                    { field: 'email', header: 'Email' },");
            writer.println("                    { field: 'department', header: 'Department' }");
            writer.println("                ];");
            writer.println("                ");
            writer.println("                // Load data from server");
            writer.println("                loadUserData();");
            writer.println("                ");
            writer.println("                // Listen to grid events");
            writer.println("                grid.addEventListener('selectionChange', (e) => {");
            writer.println("                    console.log('Selected users:', e.detail);");
            writer.println("                });");
            writer.println("                ");
            writer.println("                grid.addEventListener('rowClick', (e) => {");
            writer.println("                    console.log('Clicked user:', e.detail);");
            writer.println("                });");
            writer.println("                ");
            writer.println("                // Function to load user data from REST API");
            writer.println("                async function loadUserData() {");
            writer.println("                    try {");
            writer.println("                        const response = await fetch('/api/users');");
            writer.println("                        const users = await response.json();");
            writer.println("                        grid.data = users;");
            writer.println("                        console.log('Loaded users:', users);");
            writer.println("                    } catch (error) {");
            writer.println("                        console.error('Error loading users:', error);");
            writer.println("                    }");
            writer.println("                }");
            writer.println("                ");
            writer.println("                // Expose loadUserData globally for testing");
            writer.println("                window.loadUserData = loadUserData;");
            writer.println("            });");
            writer.println("        </script>");
            writer.println("    </div>");
            writer.println("</body>");
            writer.println("</html>");
        }
    }
}
