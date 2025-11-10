package com.example.linkshortener.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.Map;

public class User implements Serializable {
    private final String id;
    private final String name;
    private final Map<String, Link> links = new HashMap<>();

    public User(String id, String name) {
        this.id = id;
        this.name = name;
    }

    public String getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public Map<String, Link> getLinks() {
        return links;
    }
}
