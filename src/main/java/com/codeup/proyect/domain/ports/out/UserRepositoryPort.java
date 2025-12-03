package com.codeup.proyect.domain.ports.out;

import com.codeup.proyect.domain.model.User;
import java.util.Optional;

/**
 * Puerto de SALIDA (Output Port)
 * Define las operaciones de persistencia que el dominio NECESITA
 * Será implementado por el adaptador JPA
 */
public interface UserRepositoryPort {
    /**
     * Guarda un usuario
     */
    User save(User user);

    /**
     * Busca un usuario por ID
     */
    Optional<User> findById(Long id);

    /**
     * Busca un usuario por username
     */
    Optional<User> findByUsername(String username);
    
    /**
     * Elimina un usuario
     */
    void deleteById(Long id);
}