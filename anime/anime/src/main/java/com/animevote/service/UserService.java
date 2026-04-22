package com.animevote.service;

import com.animevote.entities.UserEntity;
import com.animevote.repositories.UserRepository;
import org.springframework.stereotype.Service;
import java.util.Optional;

@Service
public class UserService {

    private final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }
    public UserEntity registrarUsuario(UserEntity nuevoUsuario) {
        // Verificamos si el nombre de usuario ya está pillado
        if (userRepository.findByUsername(nuevoUsuario.getUsername()).isPresent()) {
            return null; // O podrías lanzar una excepción
        }
        nuevoUsuario.setHaVotado(false); // Por defecto, un usuario nuevo no ha votado
        return userRepository.save(nuevoUsuario);
    }

    public UserEntity verificarLogin(String username, String password) {
        Optional<UserEntity> userOpt = userRepository.findByUsername(username);

        if (userOpt.isPresent()) {
            UserEntity user = userOpt.get();
            if (user.getPassword().equals(password)) {
                return user;
            }
        }
        return null;
    }
}