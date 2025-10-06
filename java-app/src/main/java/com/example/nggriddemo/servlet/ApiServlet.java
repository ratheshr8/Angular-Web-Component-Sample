package com.example.nggriddemo.servlet;

import com.example.nggriddemo.model.User;
import com.example.nggriddemo.service.UserService;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

public class ApiServlet extends HttpServlet {
    private final UserService userService;
    private final ObjectMapper objectMapper;

    public ApiServlet(UserService userService) {
        this.userService = userService;
        this.objectMapper = new ObjectMapper();
    }

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String path = request.getRequestURI();
        
        if ("/api/users".equals(path)) {
            handleGetUsers(response);
        } else if (path.startsWith("/api/users/")) {
            String idStr = path.substring("/api/users/".length());
            try {
                Long id = Long.parseLong(idStr);
                handleGetUser(id, response);
            } catch (NumberFormatException e) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            }
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String path = request.getRequestURI();
        
        if ("/api/users".equals(path)) {
            handleCreateUser(request, response);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doPut(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String path = request.getRequestURI();
        
        if (path.startsWith("/api/users/")) {
            String idStr = path.substring("/api/users/".length());
            try {
                Long id = Long.parseLong(idStr);
                handleUpdateUser(id, request, response);
            } catch (NumberFormatException e) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            }
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    @Override
    protected void doDelete(HttpServletRequest request, HttpServletResponse response) 
            throws ServletException, IOException {
        
        String path = request.getRequestURI();
        
        if (path.startsWith("/api/users/")) {
            String idStr = path.substring("/api/users/".length());
            try {
                Long id = Long.parseLong(idStr);
                handleDeleteUser(id, response);
            } catch (NumberFormatException e) {
                response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            }
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void handleGetUsers(HttpServletResponse response) throws IOException {
        List<User> users = userService.getAllUsers();
        sendJsonResponse(response, users);
    }

    private void handleGetUser(Long id, HttpServletResponse response) throws IOException {
        User user = userService.getUserById(id);
        if (user != null) {
            sendJsonResponse(response, user);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void handleCreateUser(HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        try {
            String jsonBody = readRequestBody(request);
            User user = objectMapper.readValue(jsonBody, User.class);
            User createdUser = userService.addUser(user);
            response.setStatus(HttpServletResponse.SC_CREATED);
            sendJsonResponse(response, createdUser);
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            sendErrorResponse(response, "Invalid user data: " + e.getMessage());
        }
    }

    private void handleUpdateUser(Long id, HttpServletRequest request, HttpServletResponse response) 
            throws IOException {
        
        try {
            String jsonBody = readRequestBody(request);
            User user = objectMapper.readValue(jsonBody, User.class);
            User updatedUser = userService.updateUser(id, user);
            if (updatedUser != null) {
                sendJsonResponse(response, updatedUser);
            } else {
                response.setStatus(HttpServletResponse.SC_NOT_FOUND);
            }
        } catch (Exception e) {
            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
            sendErrorResponse(response, "Invalid user data: " + e.getMessage());
        }
    }

    private void handleDeleteUser(Long id, HttpServletResponse response) throws IOException {
        boolean deleted = userService.deleteUser(id);
        if (deleted) {
            response.setStatus(HttpServletResponse.SC_NO_CONTENT);
        } else {
            response.setStatus(HttpServletResponse.SC_NOT_FOUND);
        }
    }

    private void sendJsonResponse(HttpServletResponse response, Object data) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        response.setStatus(HttpServletResponse.SC_OK);
        
        try (PrintWriter writer = response.getWriter()) {
            objectMapper.writeValue(writer, data);
        }
    }

    private void sendErrorResponse(HttpServletResponse response, String message) throws IOException {
        response.setContentType("application/json;charset=UTF-8");
        
        try (PrintWriter writer = response.getWriter()) {
            writer.println("{\"error\": \"" + message + "\"}");
        }
    }

    private String readRequestBody(HttpServletRequest request) throws IOException {
        StringBuilder sb = new StringBuilder();
        try (BufferedReader reader = request.getReader()) {
            String line;
            while ((line = reader.readLine()) != null) {
                sb.append(line);
            }
        }
        return sb.toString();
    }
}
