package com.example.SpringbootBasic.services;

import com.example.SpringbootBasic.entities.Libro;

public interface LibroService {
    Libro createLibro(String titulo, double precio);
    double getPrecioLibro(Long id);
    Libro getLibroById(Long id);
}
