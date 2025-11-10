package com.example.linkshortener.util;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.UUID;

public class Utils {
    private static final String BASE62 = "0123456789abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ";
    private static final SecureRandom RANDOM = new SecureRandom();

    /**
     * Генерация короткого ключа на основе SHA-256(original + userId) и Base62-encoding первых 6 байт.
     */
    public static String generateShortKey(String originalUrl, UUID userId) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-256");
            String input = originalUrl + "|" + userId.toString();
            byte[] digest = md.digest(input.getBytes(StandardCharsets.UTF_8));
            // Возьмём первые 6 байт -> 48 бит -> превратим в base62 длиной ~8 символов, но вернём 6 символов
            return base62(digest).substring(0, 6);
        } catch (Exception e) {
            // fallback простая хеш-строка
            int h = (originalUrl + userId.toString() + System.nanoTime()).hashCode();
            return Integer.toHexString(h).substring(0, Math.min(6, Integer.toHexString(h).length()));
        }
    }

    private static String base62(byte[] data) {
        // Простая конвертация байтов в число и кодирование в base62 (работает для не очень больших массивов)
        // Сконструируем положительное число из первых 8 байт (ограничение)
        long num = 0;
        int upto = Math.min(8, data.length);
        for (int i = 0; i < upto; i++) {
            num = (num << 8) | (data[i] & 0xFF);
        }
        StringBuilder sb = new StringBuilder();
        while (num > 0) {
            int idx = (int) (num % 62);
            sb.append(BASE62.charAt(idx));
            num /= 62;
        }
        while (sb.length() < 8) sb.append(BASE62.charAt(RANDOM.nextInt(62)));
        return sb.reverse().toString();
    }

    public static String randomShortString(int len) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < len; i++) sb.append(BASE62.charAt(RANDOM.nextInt(BASE62.length())));
        return sb.toString();
    }
}

