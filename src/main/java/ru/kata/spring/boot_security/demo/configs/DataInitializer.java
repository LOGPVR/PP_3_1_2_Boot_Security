package ru.kata.spring.boot_security.demo.configs;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import ru.kata.spring.boot_security.demo.models.Role;
import ru.kata.spring.boot_security.demo.models.User;
import ru.kata.spring.boot_security.demo.services.RoleService;
import ru.kata.spring.boot_security.demo.services.UserService;

import java.util.Set;

@Component
public class DataInitializer implements ApplicationRunner {
    private final UserService userService;
    private final RoleService roleService;

    public DataInitializer(UserService userService, RoleService roleService) {
        this.userService = userService;
        this.roleService = roleService;
    }

    @Override
    @Transactional // <-- Главная строчка: держит одну сессию для ролей и обоих юзеров!
    public void run(ApplicationArguments args) {
        if (userService.getAllUsers().isEmpty()) {
            Role adminRole = new Role("ROLE_ADMIN");
            Role userRole = new Role("ROLE_USER");
            roleService.saveRole(adminRole);
            roleService.saveRole(userRole);

            User admin = new User();
            admin.setName("Admin");
            admin.setLastName("Admin");
            admin.setEmail("admin@mail.ru");
            admin.setPassword("admin");
            admin.setRoles(Set.of(adminRole, userRole));
            userService.saveOrUpdateUser(admin);

            User user = new User();
            user.setName("User");
            user.setLastName("User");
            user.setEmail("user@mail.ru");
            user.setPassword("user");
            user.setRoles(Set.of(userRole));
            userService.saveOrUpdateUser(user);
        }
    }
}

