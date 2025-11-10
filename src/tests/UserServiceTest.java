package com.example.linkshortener.tests;

import com.example.linkshortener.model.User;
import com.example.linkshortener.service.FileStorage;
import com.example.linkshortener.service.UserService;

public class UserServiceTest {
    public static void main(String[] args) throws Exception {
        FileStorage storage = new FileStorage("storage/test_users.bin");
        UserService userService = new UserService(storage);

        User a = userService.createUser("Alice");
        User b = userService.createUser("Bob");

        if (!userService.getUserByName("Alice").getId().equals(a.getId()))
            throw new RuntimeException("Не удалось получить пользователя Alice по имени");

        if (!userService.getUserByName("Bob").getId().equals(b.getId()))
            throw new RuntimeException("Не удалось получить пользователя Bob по имени");

        userService.save();
        System.out.println("UserServiceTest пройден.");
    }
}

