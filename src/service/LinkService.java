package com.example.linkshortener.service;

import com.example.linkshortener.model.Link;
import com.example.linkshortener.model.User;

import java.awt.Desktop;
import java.net.URI;
import java.util.Random;

public class LinkService {
    private final boolean openBrowser;
    private final Random random = new Random();

    public LinkService(boolean openBrowser) {
        this.openBrowser = openBrowser;
    }

    private String generateKey() {
        String chars = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 6; i++) {
            sb.append(chars.charAt(random.nextInt(chars.length())));
        }
        return sb.toString();
    }

    public Link createLink(User user, String url, int maxClicks, int ttlSeconds) {
        String key;
        do {
            key = generateKey();
        } while (user.getLinks().containsKey(key));
        Link link = new Link(key, url, maxClicks, ttlSeconds, user.getId());
        user.getLinks().put(key, link);
        return link;
    }

    public void visitLink(User user, String key) {
        Link link = user.getLinks().get(key);
        if (link == null) {
            System.out.println("Ссылка не найдена.");
            return;
        }
        if (link.isExpired()) {
            System.out.println("Ссылка недоступна (лимит/TTL исчерпан).");
            return;
        }
        // увеличиваем клики
        link.incrementClicks();

        // открытие браузера, если включено
        if (openBrowser) {
            try {
                java.awt.Desktop.getDesktop().browse(new java.net.URI(link.getOriginalUrl()));
            } catch (Exception e) {
                System.out.println("Не удалось открыть ссылку в браузере: " + e.getMessage());
            }
        }

        System.out.println("Переход по " + link.getOriginalUrl());
    }
    public void cleanExpiredLinks(User user) {
        user.getLinks().values().removeIf(l -> l.getRemainingClicks() <= 0 || l.getTtlSeconds() <= 0);
    }

    public boolean updateLink(User user, String key, int newMaxClicks, int newTtlSeconds) {
        Link link = user.getLinks().get(key);
        if (link == null || !link.getOwnerId().equals(user.getId())) return false;
        link.setMaxClicks(newMaxClicks);
        link.setExpiry(java.time.LocalDateTime.now().plusSeconds(newTtlSeconds));
        return true;
    }
}

