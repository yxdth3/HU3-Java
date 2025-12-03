package com.codeup.proyect.infrastructure.config;

import com.codeup.proyect.application.usecase.CreateUserUseCaseImpl;
import com.codeup.proyect.domain.ports.in.CreateUserUseCase;
import com.codeup.proyect.domain.ports.out.UserRepositoryPort;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

/**
 * Configuración de beans de Spring
 * Aquí conectamos todas las piezas
 */
@Configuration
public class BeanConfiguration {

    /**
     * Crea el bean del caso de uso
     * Spring inyectará automáticamente el UserRepositoryPort
     */
    @Bean
    public CreateUserUseCase createUserUseCase(UserRepositoryPort userRepositoryPort) {
        return new CreateUserUseCaseImpl(userRepositoryPort);
    }
}
