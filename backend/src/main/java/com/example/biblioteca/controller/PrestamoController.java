package com.example.biblioteca.controller;

import com.example.biblioteca.dto.PrestamoDTO;
import com.example.biblioteca.exception.RecursoNoEncontradoException;
import com.example.biblioteca.model.Libro;
import com.example.biblioteca.model.Prestamo;
import com.example.biblioteca.repository.LibroRepository;
import com.example.biblioteca.repository.PrestamoRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/prestamos")
public class PrestamoController {

    @Autowired
    private PrestamoRepository prestamoRepository;

    @Autowired
    private LibroRepository libroRepository;

    @GetMapping
    public List<PrestamoDTO> listar() {
        return prestamoRepository.findAll().stream()
                .map(this::aDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public PrestamoDTO obtener(@PathVariable Long id) {
        return aDTO(buscarOLanzar(id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public PrestamoDTO crear(@Valid @RequestBody PrestamoDTO dto) {
        Libro libro = libroRepository.findById(dto.getLibroId())
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro no encontrado con id: " + dto.getLibroId()));

        if (!Boolean.TRUE.equals(libro.getDisponible())) {
            throw new IllegalStateException("El libro '" + libro.getTitulo() + "' no esta disponible");
        }

        Prestamo prestamo = new Prestamo();
        prestamo.setLibro(libro);
        prestamo.setPrestatario(dto.getPrestatario());
        prestamo.setFechaPrestamo(dto.getFechaPrestamo() != null ? dto.getFechaPrestamo() : LocalDate.now());
        prestamo.setDevuelto(false);

        libro.setDisponible(false);
        libroRepository.save(libro);

        prestamo = prestamoRepository.save(prestamo);
        return aDTO(prestamo);
    }

    @PutMapping("/{id}/devolver")
    public PrestamoDTO devolver(@PathVariable Long id) {
        Prestamo prestamo = buscarOLanzar(id);

        prestamo.setDevuelto(true);
        prestamo.setFechaDevolucion(LocalDate.now());

        Libro libro = prestamo.getLibro();
        libro.setDisponible(true);
        libroRepository.save(libro);

        prestamo = prestamoRepository.save(prestamo);
        return aDTO(prestamo);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Prestamo prestamo = buscarOLanzar(id);
        prestamoRepository.delete(prestamo);
        return ResponseEntity.noContent().build();
    }

    private Prestamo buscarOLanzar(Long id) {
        return prestamoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Prestamo no encontrado con id: " + id));
    }

    private PrestamoDTO aDTO(Prestamo prestamo) {
        PrestamoDTO dto = new PrestamoDTO();
        dto.setId(prestamo.getId());
        dto.setLibroId(prestamo.getLibro().getId());
        dto.setLibroTitulo(prestamo.getLibro().getTitulo());
        dto.setPrestatario(prestamo.getPrestatario());
        dto.setFechaPrestamo(prestamo.getFechaPrestamo());
        dto.setFechaDevolucion(prestamo.getFechaDevolucion());
        dto.setDevuelto(prestamo.getDevuelto());
        return dto;
    }
}
