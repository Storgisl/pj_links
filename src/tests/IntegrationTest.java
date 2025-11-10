package com.example.linkshortener.tests;

import com.example.linkshortener.model.Link;
import com.example.linkshortener.model.User;
import com.example.linkshortener.service.FileStorage;
import com.example.linkshortener.service.LinkService;
import com.example.linkshortener.service.UserService;

public class IntegrationTest {
    public static void main(String[] args) throws Exception {
        FileStorage storage = new FileStorage("storage/test_integration.bin");
        UserService userService = new UserService(storage);
        LinkService linkService = new LinkService(false);

        User u1 = userService.createUser("Alice");
        User u2 = userService.createUser("Bob");

        Link l1 = linkService.createLink(u1, "http://example.com/a", 2, 10);
        Link l2 = linkService.createLink(u2, "http://example.com/b", 1, 5);

        linkService.visitLink(u1, l1.getShortKey());
        linkService.visitLink(u1, l1.getShortKey());
        if (!l1.isExpired()) throw new RuntimeException("Ссылка должна быть истекшей после достижения лимита");

        linkService.visitLink(u2, l2.getShortKey());
        if (!l2.isExpired()) throw new RuntimeException("Ссылка должна быть истекшей после достижения лимита");

        System.out.println("IntegrationTest пройден.");
    }
}

