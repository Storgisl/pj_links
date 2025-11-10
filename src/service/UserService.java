package com.example.linkshortener.service;

import com.example.linkshortener.model.User;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;

public class UserService {
    private final Map<String, User> users;
    private final FileStorage storage;

    public UserService(FileStorage storage) {
        this.storage = storage;
        Map<String, User> loaded;
        try {
            loaded = storage.load();
        } catch (Exception e) {
            loaded = new HashMap<>();
        }
        this.users = loaded;
    }

    public User createUser(String name) {
        User u = getUserByName(name);
        if (u != null) return u;
        u = new User(UUID.randomUUID().toString(), name);
        users.put(u.getId(), u);
        return u;
    }

    public User getUserByName(String name) {
        for (User u : users.values()) {
            if (u.getName().equalsIgnoreCase(name)) return u;
        }
        return null;
    }

    public void save() throws IOException {
        storage.save(users);
    }
}

