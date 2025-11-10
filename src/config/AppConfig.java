package com.example.linkshortener.config;

import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Properties;

public class AppConfig {
    private int defaultTtlSeconds = 86400; // 1 day
    private int defaultMaxClicks = 100;

    public AppConfig() {
        String path = System.getProperty("app.config", "conf/application.properties");
        Properties props = new Properties();
        try (InputStream in = new FileInputStream(path)) {
            props.load(in);
            defaultTtlSeconds = Integer.parseInt(props.getProperty("ttl.seconds", String.valueOf(defaultTtlSeconds)));
            defaultMaxClicks = Integer.parseInt(props.getProperty("max.clicks", String.valueOf(defaultMaxClicks)));
        } catch (Exception e) {
            System.out.println("AppConfig: не удалось прочитать файл конфигурации по пути: " + path + ". Используются значения по умолчанию.");
        }
    }

    public int getDefaultTtlSeconds() {
        return defaultTtlSeconds;
    }

    public int getDefaultMaxClicks() {
        return defaultMaxClicks;
    }
}

