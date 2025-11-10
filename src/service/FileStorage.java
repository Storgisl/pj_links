package com.example.linkshortener.service;

import com.example.linkshortener.model.User;

import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class FileStorage {
    private final String path;

    public FileStorage(String path) {
        this.path = path;
    }

    public void save(Map<String, User> users) throws IOException {
        File file = new File(path);
        file.getParentFile().mkdirs();
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(path))) {
            oos.writeObject(users);
        }
    }

    public Map<String, User> load() throws IOException, ClassNotFoundException {
        File file = new File(path);
        if (!file.exists()) return new HashMap<>();
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
            return (Map<String, User>) ois.readObject();
        }
    }
}

