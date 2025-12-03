package com.codeup.proyect.infrastructure;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * ⭐ ESTA ES LA CLASE PRINCIPAL
 * Aquí comienza TODA la aplicación Spring Boot
 * 
 * @SpringBootApplication hace 3 cosas automáticas:
 * 1. @Configuration - Dice "esta clase tiene configuración"
 * 2. @EnableAutoConfiguration - Spring configura cosas automáticamente
 * 3. @ComponentScan - Busca componentes (@Component, @Service, @Repository, etc.)
 */
@SpringBootApplication(scanBasePackages = "com.codeup.proyect")
public class ProyectApplication {

    /**
     * El método main() es el PUNTO DE ENTRADA de Java
     * Cuando ejecutas el proyecto, Java busca este método
     */
    public static void main(String[] args) {
        // Este método arranca Spring Boot
        SpringApplication.run(ProyectApplication.class, args);
        
        System.out.println("🚀 Aplicación iniciada en http://localhost:8080");
    }
}