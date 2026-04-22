package com.animevote.repositories;

import com.animevote.entities.UserEntity; // O UsuarioEntity, como le hayas puesto
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

public interface UserRepository extends JpaRepository<UserEntity, Long> {
    // Esta línea es mágica: permite buscar un usuario por su nombre para el login
    Optional<UserEntity> findByUsername(String username);
}