package com.example.SpringbootBasic.services.impl;

import com.example.SpringbootBasic.entities.Libro;
import com.example.SpringbootBasic.repositories.LibroRepository;
import com.example.SpringbootBasic.services.LibroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.NoSuchElementException;

@Service
public class LibroServiceImpl implements LibroService {

    private final LibroRepository repository;

    public LibroServiceImpl(LibroRepository repository) {
        this.repository = repository;
    }

    @Override
    public Libro createLibro(String titulo, double precio) {
        Libro libro = new Libro();
        libro.setTitulo(titulo);
        libro.setPrecio(precio);
        return repository.Save(libro);
    }

    @Override
    public double getPrecioLibro(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no encontrado")
        ).getPrecio();
    }

    @Override
    public Libro getLibroById(Long id) {
        return repository.findById(id).orElseThrow(
                () -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Libro no encontrado")
        );
    }
}
