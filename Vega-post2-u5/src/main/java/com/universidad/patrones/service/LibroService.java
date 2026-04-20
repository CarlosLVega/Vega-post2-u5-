package com.universidad.patrones.service;

import com.universidad.patrones.model.Libro;
import com.universidad.patrones.repository.LibroRepository;
import java.util.List;
import java.util.NoSuchElementException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class LibroService {

    private final LibroRepository repository;

    public LibroService(LibroRepository repository) {
        this.repository = repository;
    }

    @Transactional(readOnly = true)
    public List<Libro> findAll() {
        return repository.findAll();
    }

    @Transactional(readOnly = true)
    public Libro findById(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Libro no encontrado: " + id));
    }

    @Transactional
    public Libro save(Libro libro) {
        if (repository.existsByIsbn(libro.getIsbn())) {
            throw new IllegalArgumentException("Ya existe un libro con el ISBN: " + libro.getIsbn());
        }
        return repository.save(libro);
    }

    @Transactional
    public void deleteById(Long id) {
        if (!repository.existsById(id)) {
            throw new NoSuchElementException("Libro no encontrado: " + id);
        }
        repository.deleteById(id);
    }
}

