package com.example.linkshortener.tests;

import com.example.linkshortener.model.Link;
import com.example.linkshortener.model.User;
import com.example.linkshortener.service.FileStorage;
import com.example.linkshortener.service.LinkService;
import com.example.linkshortener.service.UserService;

public class LinkServiceTest {
    public static void main(String[] args) throws Exception {
        FileStorage storage = new FileStorage("storage/test_links.bin");
        UserService userService = new UserService(storage);
        LinkService linkService = new LinkService(false);

        User alice = userService.createUser("Alice");

        // Создаем ссылки
        Link link1 = linkService.createLink(alice, "http://example.com/1", 1, 100);
        Link link2 = linkService.createLink(alice, "http://example.com/2", 5, 1); // TTL = 1 сек
        Link link3 = linkService.createLink(alice, "http://example.com/3", 5, 2); // TTL = 2 сек

        // Проверка лимита
        linkService.visitLink(alice, link1.getShortKey());
        if (!link1.isExpired()) throw new RuntimeException("Ссылка Alice должна быть истекшей по лимиту");

        // Проверка TTL
        Thread.sleep(1500);
        if (!link2.isExpired()) throw new RuntimeException("Ссылка Alice должна быть истекшей по TTL");

        Thread.sleep(1000);
        if (!link3.isExpired()) throw new RuntimeException("Ссылка Alice должна быть истекшей по TTL");

        linkService.cleanExpiredLinks(alice);
        System.out.println("LinkServiceTest пройден.");
    }
}

