package com.example.biblioteca.config;

import com.example.biblioteca.model.Libro;
import com.example.biblioteca.repository.LibroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private LibroRepository libroRepository;

    @Override
    public void run(String... args) {
        if (libroRepository.count() == 0) {
            libroRepository.save(new Libro("Cien años de soledad", "Gabriel García Márquez", "978-0307474728"));
            libroRepository.save(new Libro("Don Quijote de la Mancha", "Miguel de Cervantes", "978-8420412146"));
            libroRepository.save(new Libro("1984", "George Orwell", "978-0451524935"));
            libroRepository.save(new Libro("El principito", "Antoine de Saint-Exupéry", "978-0156012195"));
            libroRepository.save(new Libro("Clean Code", "Robert C. Martin", "978-0132350884"));
        }
    }
}
