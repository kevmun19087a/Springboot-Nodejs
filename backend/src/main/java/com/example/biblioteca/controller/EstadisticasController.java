package com.example.biblioteca.controller;

import com.example.biblioteca.dto.EstadisticasDTO;
import com.example.biblioteca.repository.LibroRepository;
import com.example.biblioteca.repository.PrestamoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/estadisticas")
public class EstadisticasController {

    @Autowired
    private LibroRepository libroRepository;

    @Autowired
    private PrestamoRepository prestamoRepository;

    @GetMapping
    public EstadisticasDTO obtenerEstadisticas() {
        long totalLibros = libroRepository.count();
        long librosDisponibles = libroRepository.findAll().stream()
                .filter(l -> Boolean.TRUE.equals(l.getDisponible()))
                .count();
        long prestamosActivos = prestamoRepository.findByDevueltoFalse().size();

        return new EstadisticasDTO(totalLibros, librosDisponibles, prestamosActivos);
    }
}
