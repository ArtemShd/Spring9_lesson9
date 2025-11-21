package ru.kata.spring.boot_security.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Component;
import ru.kata.spring.boot_security.demo.models.Role;
import ru.kata.spring.boot_security.demo.models.User;
import ru.kata.spring.boot_security.demo.services.RoleService;
import ru.kata.spring.boot_security.demo.services.UserService;

import java.util.HashSet;
import java.util.Set;

@Component
public class DataLoader implements CommandLineRunner {

    private final UserService userService;
    private final RoleService roleService;
    private final PasswordEncoder passwordEncoder;

    public DataLoader(UserService userService, RoleService roleService, PasswordEncoder passwordEncoder) {
        this.userService = userService;
        this.roleService = roleService;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    public void run(String... args) throws Exception {
        System.out.println("=== INITIALIZING TEST DATA ===");

        Role adminRole = roleService.findByName("ROLE_ADMIN");
        if (adminRole == null) {
            adminRole = new Role("ROLE_ADMIN");
            roleService.saveRole(adminRole);
            System.out.println("Created role: ROLE_ADMIN");
        }

        Role userRole = roleService.findByName("ROLE_USER");
        if (userRole == null) {
            userRole = new Role("ROLE_USER");
            roleService.saveRole(userRole);
            System.out.println("Created role: ROLE_USER");
        }

        if (userService.findByUsername("admin@mail.ru") == null) {
            User admin = new User();
            admin.setFirstName("admin");
            admin.setLastName("admin");
            admin.setAge(35L);
            admin.setEmail("admin@mail.ru");
            admin.setUsername("admin@mail.ru");
            admin.setPassword(passwordEncoder.encode("admin"));

            Set<Role> adminRoles = new HashSet<>();
            adminRoles.add(adminRole);
            adminRoles.add(userRole);
            admin.setRoles(adminRoles);

            userService.saveUser(admin);
            System.out.println("Admin created: admin@mail.ru / admin");
        } else {
            System.out.println("Admin user already exists");
        }

        if (userService.findByUsername("user@mail.ru") == null) {
            User user = new User();
            user.setFirstName("user");
            user.setLastName("user");
            user.setAge(30L);
            user.setEmail("user@mail.ru");
            user.setUsername("user@mail.ru");
            user.setPassword(passwordEncoder.encode("user"));

            Set<Role> userRoles = new HashSet<>();
            userRoles.add(userRole);
            user.setRoles(userRoles);

            userService.saveUser(user);
            System.out.println("User created: user@mail.ru / user");
        } else {
            System.out.println("User already exists");
        }
    }
}
