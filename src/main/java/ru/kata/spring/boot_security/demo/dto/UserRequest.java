package ru.kata.spring.boot_security.demo.dto;

import ru.kata.spring.boot_security.demo.model.User;
import java.util.Set;

public record UserRequest(String name, String lastName, Integer age,
                          String email, String password, Set<Long> roleIds) {
    public User toUser() {
        if (name == null || name.isBlank() || lastName == null || lastName.isBlank()
                || email == null || !email.matches("^[^@\\s]+@[^@\\s]+\\.[^@\\s]+$")
                || age == null || age < 0 || age > 150) {
            throw new IllegalArgumentException("Invalid user data");
        }
        User user = new User(name, lastName, email, password);
        user.setAge(age);
        return user;
    }
}
