package com.codeup.proyect.domain.ports.in;

import com.codeup.proyect.domain.model.User;

/**
 * Puerto de ENTRADA (Input Port)
 * Define QUÉ puede hacer el sistema (caso de uso)
 * Es una INTERFAZ que será implementada en la capa de aplicación
 */
public interface CreateUserUseCase {
    /**
     * Crea un nuevo usuario en el sistema
     * @param user - Usuario a crear
     * @return Usuario creado con su ID generado
     */
    User createUser(User user);
}
