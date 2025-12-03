package com.codeup.proyect.infrastructure.adapters.out.jpa;

import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Repositorio de Spring Data JPA
 * Extiende JpaRepository para operaciones CRUD automáticas
 */
public interface UserJpaRepository extends JpaRepository<UserJpaEntity, Long> {
    Optional<UserJpaEntity> findByUsername(String username);
}
