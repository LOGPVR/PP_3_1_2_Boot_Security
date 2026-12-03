package ru.kata.spring.boot_security.demo.dao;

import ru.kata.spring.boot_security.demo.models.User;

import java.util.List;

public interface UserDao {
    List<User> getAllUsers();
    User getUserById(Long id);
    User getUserByEmail(String username);
    void saveUser(User user);
    void updateUser(User user);
    void deleteUser(Long id);
}