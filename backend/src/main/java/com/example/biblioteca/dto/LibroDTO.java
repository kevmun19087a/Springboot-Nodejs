package com.example.biblioteca.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class LibroDTO {

    private Long id;

    @NotBlank(message = "El titulo es obligatorio")
    @Size(max = 150)
    private String titulo;

    @NotBlank(message = "El autor es obligatorio")
    @Size(max = 100)
    private String autor;

    @Size(max = 20)
    private String isbn;

    private Boolean disponible;

    public LibroDTO() {
    }

    public LibroDTO(Long id, String titulo, String autor, String isbn, Boolean disponible) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.isbn = isbn;
        this.disponible = disponible;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public Boolean getDisponible() {
        return disponible;
    }

    public void setDisponible(Boolean disponible) {
        this.disponible = disponible;
    }
}
