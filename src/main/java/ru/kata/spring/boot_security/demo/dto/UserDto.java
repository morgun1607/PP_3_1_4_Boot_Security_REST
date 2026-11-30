package ru.kata.spring.boot_security.demo.dto;

import ru.kata.spring.boot_security.demo.model.User;
import java.util.List;

public record UserDto(Long id, String name, String lastName, Integer age,
                      String email, List<RoleDto> roles, String roleNames) {
    public static UserDto from(User user) {
        return new UserDto(user.getId(), user.getName(), user.getLastName(),
                user.getAge(), user.getEmail(), user.getRoles().stream()
                .map(RoleDto::from).toList(), user.getRoleNames());
    }
}
