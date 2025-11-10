package com.example.linkshortener;

import com.example.linkshortener.model.Link;
import com.example.linkshortener.model.User;
import com.example.linkshortener.service.FileStorage;
import com.example.linkshortener.service.LinkService;
import com.example.linkshortener.service.UserService;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        FileStorage storage = new FileStorage("storage/data.bin");
        UserService userService = new UserService(storage);
        LinkService linkService = new LinkService(true);

        Runtime.getRuntime().addShutdownHook(new Thread(() -> {
            try {
                userService.save();
                System.out.println("Данные сохранены.");
            } catch (Exception e) {
                System.err.println("Ошибка сохранения: " + e.getMessage());
            }
        }));

        Scanner scanner = new Scanner(System.in);
        System.out.println("=== Link Shortener ===");
        System.out.print("Имя пользователя (Enter для guest): ");
        String name = scanner.nextLine().trim();
        if (name.isEmpty()) name = "guest";

        User user = userService.createUser(name);
        System.out.println("UUID: " + user.getId());

        while (true) {
            System.out.println("\n1-Создать ссылку 2-Переход 3-Показать ссылки 4-Удалить протухшие 5-Редактировать 0-Выход");
            System.out.print("> ");
            String cmd = scanner.nextLine().trim();
            switch (cmd) {
                case "1":
                    System.out.print("URL: ");
                    String url = scanner.nextLine().trim();
                    Link link = linkService.createLink(user, url, 10, 86400);
                    System.out.println("Ключ: " + link.getShortKey());
                    break;
                case "2":
                    System.out.print("Ключ: ");
                    linkService.visitLink(user, scanner.nextLine().trim());
                    break;
                case "3":
                    user.getLinks().values().forEach(l ->
                            System.out.println(l.getShortKey() + " -> " + l.getOriginalUrl()
                                    + " | TTL: " + l.getTtlSeconds() + " сек | Осталось кликов: " + l.getRemainingClicks()));
                    break;
                case "4":
                    linkService.cleanExpiredLinks(user);
                    System.out.println("Протухшие ссылки удалены.");
                    break;
                case "5":
                    System.out.print("Ключ: ");
                    String k = scanner.nextLine().trim();
                    System.out.print("Новый лимит переходов: ");
                    int max = Integer.parseInt(scanner.nextLine().trim());
                    System.out.print("Новый TTL (сек): ");
                    int ttl = Integer.parseInt(scanner.nextLine().trim());
                    if (linkService.updateLink(user, k, max, ttl)) System.out.println("Обновлено");
                    else System.out.println("Ссылка не найдена/не владелец");
                    break;
                case "0":
                    System.out.println("Выход...");
                    return;
                default:
                    System.out.println("Неверная команда");
            }
        }
    }
}

