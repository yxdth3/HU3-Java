package com.codeup.proyect.infrastructure.adapters.in.web;

import com.codeup.proyect.domain.model.User;
import com.codeup.proyect.domain.ports.in.CreateUserUseCase;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Adaptador REST (Controlador)
 * Recibe peticiones HTTP y llama al caso de uso
 */
@RestController
@RequestMapping("/api/users")
public class UserRestAdapter {

    private final CreateUserUseCase createUserUseCase;

    public UserRestAdapter(CreateUserUseCase createUserUseCase) {
        this.createUserUseCase = createUserUseCase;
    }

    @PostMapping
    public ResponseEntity<UserResponse> createUser(@RequestBody UserRequest request) {
        // Convertir DTO a modelo de dominio
        User user = new User(
            request.getUsername(),
            request.getEmail(),
            request.getPassword()
        );

        // Llamar al caso de uso
        User createdUser = createUserUseCase.createUser(user);

        // Convertir modelo de dominio a DTO de respuesta
        UserResponse response = new UserResponse(
            createdUser.getId(),
            createdUser.getUsername(),
            createdUser.getEmail()
        );

        return new ResponseEntity<>(response, HttpStatus.CREATED);
    }
}
