package com.fernanda.backend.controller;

// Importa a entidade User
import com.fernanda.backend.entity.User;

// Importa a camada Service
import com.fernanda.backend.service.UserService;

// Importações do Spring
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
public class UserController {

    // Injeção da Service
    private final UserService userService;

    // Construtor
    public UserController(UserService userService) {
        this.userService = userService;
    }

    // =========================
    // BUSCAR TODOS OS USUÁRIOS
    // =========================

    @GetMapping
    public List<User> findAll() {

        // Chama a service
        return userService.findAll();
    }

    // =========================
    // SALVAR USUÁRIO
    // =========================

    @PostMapping
    public User save(@RequestBody User user) {

        // Recebe JSON e salva
        return userService.save(user);
    }
}