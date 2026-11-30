package ru.kata.spring.boot_security.demo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;
import ru.kata.spring.boot_security.demo.model.User;
import ru.kata.spring.boot_security.demo.dto.RoleDto;
import ru.kata.spring.boot_security.demo.dto.UserDto;
import ru.kata.spring.boot_security.demo.dto.UserRequest;
import ru.kata.spring.boot_security.demo.service.RoleService;
import ru.kata.spring.boot_security.demo.service.UserService;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api")
public class UserRestController {
    private final UserService users;

    private final RoleService roles;

    public UserRestController(UserService users, RoleService roles) {
        this.users = users;
        this.roles = roles;
    }

    private User requireUser(Long id) {
        User user = users.findById(id);
        if (user == null) throw new ResponseStatusException(HttpStatus.NOT_FOUND);
        return user;
    }
    @GetMapping("/users")
    public List<UserDto> all() {
        return users.findAll().stream().map(UserDto::from).toList();
    }
    @GetMapping("/users/{id}")
    public UserDto one(@PathVariable Long id) {
        return UserDto.from(requireUser(id));
    }
    @GetMapping("/user")
    public UserDto current(@AuthenticationPrincipal User principal) {
        return UserDto.from(requireUser(principal.getId()));
    }
    @GetMapping("/roles")
    public List<RoleDto> roles() {
        return roles.findAll().stream().map(RoleDto::from).toList();
    }
    @PostMapping("/users")
    @ResponseStatus(HttpStatus.CREATED)
    public void create(@RequestBody UserRequest request) {
        users.create(request.toUser(), request.roleIds());
    }
    @PutMapping("/users/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void update(@PathVariable Long id, @RequestBody UserRequest request) {
        requireUser(id);
        users.update(id, request.toUser(), request.roleIds());
    }
    @DeleteMapping("/users/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        requireUser(id);
        users.delete(id);
    }
    @ExceptionHandler(IllegalArgumentException.class)
    @ResponseStatus(HttpStatus.BAD_REQUEST)
    public Map<String, String> invalid(IllegalArgumentException e) {
        return Map.of("message", e.getMessage());
    }
}