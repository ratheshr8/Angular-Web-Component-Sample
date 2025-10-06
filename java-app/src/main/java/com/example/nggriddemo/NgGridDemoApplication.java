package com.example.nggriddemo;

import com.example.nggriddemo.service.UserService;
import com.example.nggriddemo.servlet.ApiServlet;
import com.example.nggriddemo.servlet.StaticResourceServlet;
import com.example.nggriddemo.servlet.WebServlet;
import org.eclipse.jetty.server.Server;
import org.eclipse.jetty.servlet.ServletContextHandler;
import org.eclipse.jetty.servlet.ServletHolder;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class NgGridDemoApplication {
    private static final Logger logger = LoggerFactory.getLogger(NgGridDemoApplication.class);
    private static final int PORT = 8080;

    public static void main(String[] args) {
        try {
            // Create and start the server
            Server server = createServer();
            server.start();
            
            logger.info("Server started successfully on port {}", PORT);
            logger.info("Open your browser and navigate to: http://localhost:{}", PORT);
            logger.info("Press Ctrl+C to stop the server");
            
            // Wait for server to stop
            server.join();
            
        } catch (Exception e) {
            logger.error("Failed to start server", e);
            System.exit(1);
        }
    }

    private static Server createServer() {
        Server server = new Server(PORT);
        
        // Create servlet context
        ServletContextHandler context = new ServletContextHandler(ServletContextHandler.SESSIONS);
        context.setContextPath("/");
        server.setHandler(context);
        
        // Initialize services
        UserService userService = new UserService();
        logger.info("Initialized UserService with {} users", userService.getUserCount());
        
        // Register servlets
        context.addServlet(new ServletHolder(new WebServlet()), "/*");
        context.addServlet(new ServletHolder(new ApiServlet(userService)), "/api/*");
        context.addServlet(new ServletHolder(new StaticResourceServlet()), "/static/*");
        
        return server;
    }
}