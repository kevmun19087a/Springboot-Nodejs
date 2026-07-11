package com.example.biblioteca.controller;

import com.example.biblioteca.dto.LibroDTO;
import com.example.biblioteca.exception.RecursoNoEncontradoException;
import com.example.biblioteca.model.Libro;
import com.example.biblioteca.repository.LibroRepository;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/libros")
public class LibroController {

    @Autowired
    private LibroRepository libroRepository;

    @GetMapping
    public List<LibroDTO> listar() {
        return libroRepository.findAll().stream()
                .map(this::aDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public LibroDTO obtener(@PathVariable Long id) {
        Libro libro = buscarOLanzar(id);
        return aDTO(libro);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public LibroDTO crear(@Valid @RequestBody LibroDTO dto) {
        Libro libro = new Libro(dto.getTitulo(), dto.getAutor(), dto.getIsbn());
        libro = libroRepository.save(libro);
        return aDTO(libro);
    }

    @PutMapping("/{id}")
    public LibroDTO actualizar(@PathVariable Long id, @Valid @RequestBody LibroDTO dto) {
        Libro libro = buscarOLanzar(id);
        libro.setTitulo(dto.getTitulo());
        libro.setAutor(dto.getAutor());
        libro.setIsbn(dto.getIsbn());
        libro = libroRepository.save(libro);
        return aDTO(libro);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        Libro libro = buscarOLanzar(id);
        libroRepository.delete(libro);
        return ResponseEntity.noContent().build();
    }

    private Libro buscarOLanzar(Long id) {
        return libroRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Libro no encontrado con id: " + id));
    }

    private LibroDTO aDTO(Libro libro) {
        return new LibroDTO(libro.getId(), libro.getTitulo(), libro.getAutor(),
                libro.getIsbn(), libro.getDisponible());
    }
}
