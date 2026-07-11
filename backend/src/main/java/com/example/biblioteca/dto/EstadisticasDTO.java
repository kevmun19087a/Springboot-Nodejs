package com.example.biblioteca.dto;

public class EstadisticasDTO {

    private long totalLibros;
    private long librosDisponibles;
    private long prestamosActivos;

    public EstadisticasDTO() {
    }

    public EstadisticasDTO(long totalLibros, long librosDisponibles, long prestamosActivos) {
        this.totalLibros = totalLibros;
        this.librosDisponibles = librosDisponibles;
        this.prestamosActivos = prestamosActivos;
    }

    public long getTotalLibros() {
        return totalLibros;
    }

    public void setTotalLibros(long totalLibros) {
        this.totalLibros = totalLibros;
    }

    public long getLibrosDisponibles() {
        return librosDisponibles;
    }

    public void setLibrosDisponibles(long librosDisponibles) {
        this.librosDisponibles = librosDisponibles;
    }

    public long getPrestamosActivos() {
        return prestamosActivos;
    }

    public void setPrestamosActivos(long prestamosActivos) {
        this.prestamosActivos = prestamosActivos;
    }
}
