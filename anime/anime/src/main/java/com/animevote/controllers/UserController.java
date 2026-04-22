package com.animevote.controllers;

import com.animevote.entities.UserEntity;
import com.animevote.service.UserService;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController
@RequestMapping("/api/usuarios")
@CrossOrigin(origins = "*")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }
    @PostMapping("/registrar")
    public ResponseEntity<?> registrar(@RequestBody UserEntity usuario) {
        UserEntity guardado = userService.registrarUsuario(usuario);
        if (guardado != null) {
            return ResponseEntity.ok(guardado);
        }
        return ResponseEntity.badRequest().body("El usuario ya existe");
    }

    @PostMapping("/login")
    public UserEntity login(@RequestBody UserEntity userDTO) {
        // Aquí estaba el error: debe ser verificarLogin con L mayúscula
        return this.userService.verificarLogin(userDTO.getUsername(), userDTO.getPassword());
    }
}