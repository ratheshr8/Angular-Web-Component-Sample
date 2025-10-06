package com.example.nggriddemo.service;

import com.example.nggriddemo.model.User;
import java.util.*;
import java.util.concurrent.atomic.AtomicLong;

public class UserService {
    private final Map<Long, User> users = new HashMap<>();
    private final AtomicLong idGenerator = new AtomicLong(1);

    public UserService() {
        initializeSampleData();
    }

    private void initializeSampleData() {
        // Initialize with sample data
        addUser(new User(null, "Alice Johnson", 30, "alice@company.com", "Engineering"));
        addUser(new User(null, "Bob Smith", 25, "bob@company.com", "Marketing"));
        addUser(new User(null, "Carol Davis", 34, "carol@company.com", "Sales"));
        addUser(new User(null, "David Wilson", 28, "david@company.com", "Engineering"));
        addUser(new User(null, "Eva Brown", 32, "eva@company.com", "HR"));
        addUser(new User(null, "Frank Miller", 29, "frank@company.com", "Finance"));
        addUser(new User(null, "Grace Lee", 27, "grace@company.com", "Marketing"));
        addUser(new User(null, "Henry Taylor", 31, "henry@company.com", "Engineering"));
        addUser(new User(null, "Ivy Chen", 26, "ivy@company.com", "Sales"));
        addUser(new User(null, "Jack Anderson", 33, "jack@company.com", "Finance"));
        addUser(new User(null, "Kate Martinez", 24, "kate@company.com", "HR"));
        addUser(new User(null, "Liam Thompson", 35, "liam@company.com", "Engineering"));
        addUser(new User(null, "Mia Garcia", 23, "mia@company.com", "Marketing"));
        addUser(new User(null, "Noah Rodriguez", 36, "noah@company.com", "Sales"));
        addUser(new User(null, "Olivia White", 22, "olivia@company.com", "HR"));
        addUser(new User(null, "Paul Harris", 37, "paul@company.com", "Finance"));
        addUser(new User(null, "Quinn Martin", 21, "quinn@company.com", "Engineering"));
        addUser(new User(null, "Ryan Jackson", 38, "ryan@company.com", "Marketing"));
        addUser(new User(null, "Sophia Clark", 20, "sophia@company.com", "Sales"));
        addUser(new User(null, "Tyler Lewis", 39, "tyler@company.com", "HR"));
    }

    public List<User> getAllUsers() {
        return new ArrayList<>(users.values());
    }

    public User getUserById(Long id) {
        return users.get(id);
    }

    public User addUser(User user) {
        Long id = idGenerator.getAndIncrement();
        user.setId(id);
        users.put(id, user);
        return user;
    }

    public User updateUser(Long id, User user) {
        if (users.containsKey(id)) {
            user.setId(id);
            users.put(id, user);
            return user;
        }
        return null;
    }

    public boolean deleteUser(Long id) {
        return users.remove(id) != null;
    }

    public int getUserCount() {
        return users.size();
    }
}
