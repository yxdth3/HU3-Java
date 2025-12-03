package com.codeup.proyect.application.usecase;

import com.codeup.proyect.domain.model.User;
import com.codeup.proyect.domain.ports.in.CreateUserUseCase;
import com.codeup.proyect.domain.ports.out.UserRepositoryPort;


/**
 * Implementación del caso de uso "Crear Usuario"
 * Orquesta la lógica de negocio usando los ports
 */
public class CreateUserUseCaseImpl implements CreateUserUseCase {

    private final UserRepositoryPort userRepositoryPort;

    // Inyección por constructor (lo configuraremos con Spring después)
    public CreateUserUseCaseImpl(UserRepositoryPort userRepositoryPort) {
        this.userRepositoryPort = userRepositoryPort;
    }

    @Override
    public User createUser(User user) {
        // Aquí puedes agregar validaciones de negocio
        // Por ejemplo: validar que el username no exista
        
        if (userRepositoryPort.findByUsername(user.getUsername()).isPresent()) {
            throw new IllegalArgumentException("Username already exists");
        }
        
        // Guarda el usuario usando el port de salida
        return userRepositoryPort.save(user);
    }
}