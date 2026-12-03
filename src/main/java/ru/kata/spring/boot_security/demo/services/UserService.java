package ru.kata.spring.boot_security.demo.services;

import ru.kata.spring.boot_security.demo.models.User;

import java.util.List;

public interface UserService {
    List<User> getAllUsers();
    User getUserByEmail(String username);
    User getUserById(Long id);
    void saveOrUpdateUser(User user);
    void deleteUser(Long id);
}