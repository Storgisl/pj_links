package com.example.linkshortener.model;

import java.io.Serializable;
import java.time.LocalDateTime;

public class Link implements Serializable {
    private final String shortKey;
    private final String originalUrl;
    private int maxClicks;
    private int clicks;
    private LocalDateTime expiry;
    private final String ownerId;

    public Link(String shortKey, String originalUrl, int maxClicks, int ttlSeconds, String ownerId) {
        this.shortKey = shortKey;
        this.originalUrl = originalUrl;
        this.maxClicks = maxClicks;
        this.clicks = 0;
        this.expiry = LocalDateTime.now().plusSeconds(ttlSeconds);
        this.ownerId = ownerId;
    }

    public String getShortKey() {
        return shortKey;
    }

    public String getOriginalUrl() {
        return originalUrl;
    }

    public int getMaxClicks() {
        return maxClicks;
    }

    public void setMaxClicks(int maxClicks) {
        this.maxClicks = maxClicks;
    }

    public int getClicks() {
        return clicks;
    }

    public void incrementClicks() {
        clicks++;
    }

    public void decreaseClicks() {
        if (clicks > 0)
            clicks--;
    }

    public long getTtlSeconds() {
        return java.time.Duration.between(LocalDateTime.now(), expiry).getSeconds();
    }

    public void setExpiry(LocalDateTime expiry) {
        this.expiry = expiry;
    }

    public int getRemainingClicks() {
        return Math.max(maxClicks - clicks, 0);
    }

    public String getOwnerId() {
        return ownerId;
    }

    public LocalDateTime getExpiry() {
        return expiry;
    }

    public boolean isExpired() {
        return getRemainingClicks() <= 0 || getTtlSeconds() <= 0;
    }
}
