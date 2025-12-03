package com.codeup.proyect.infrastructure.adapters.out.jpa;

import com.codeup.proyect.domain.model.User;
import com.codeup.proyect.domain.ports.out.UserRepositoryPort;
import org.springframework.stereotype.Component;

import java.util.Optional;

/**
 * Adaptador que IMPLEMENTA el puerto de salida
 * Convierte entre User (dominio) y UserJpaEntity (persistencia)
 * Usa MapStruct o conversión manual
 */
@Component
public class UserJpaAdapter implements UserRepositoryPort {

    private final UserJpaRepository userJpaRepository;

    public UserJpaAdapter(UserJpaRepository userJpaRepository) {
        this.userJpaRepository = userJpaRepository;
    }

    @Override
    public User save(User user) {
        // Convertir de User (dominio) a UserJpaEntity (JPA)
        UserJpaEntity entity = toEntity(user);
        
        // Guardar en base de datos
        UserJpaEntity savedEntity = userJpaRepository.save(entity);
        
        // Convertir de vuelta a User (dominio)
        return toDomain(savedEntity);
    }

    @Override
    public Optional<User> findById(Long id) {
        return userJpaRepository.findById(id)
                .map(this::toDomain);
    }

    @Override
    public Optional<User> findByUsername(String username) {
        return userJpaRepository.findByUsername(username)
                .map(this::toDomain);
    }

    @Override
    public void deleteById(Long id) {
        userJpaRepository.deleteById(id);
    }

    // MÉTODOS DE CONVERSIÓN (Mapper manual)
    
    private UserJpaEntity toEntity(User user) {
        return new UserJpaEntity(
            user.getId(),
            user.getUsername(),
            user.getEmail(),
            user.getPassword()
        );
    }

    private User toDomain(UserJpaEntity entity) {
        return new User(
            entity.getId(),
            entity.getUsername(),
            entity.getEmail(),
            entity.getPassword()
        );
    }
}
