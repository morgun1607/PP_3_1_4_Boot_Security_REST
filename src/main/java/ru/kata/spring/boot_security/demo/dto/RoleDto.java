package ru.kata.spring.boot_security.demo.dto;

import ru.kata.spring.boot_security.demo.model.Role;

public record RoleDto(Long id, String name) {
    public static RoleDto from(Role role) { return new RoleDto(role.getId(), role.getName()); }
}
