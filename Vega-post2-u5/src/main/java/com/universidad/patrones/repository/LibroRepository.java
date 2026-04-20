package com.universidad.patrones.repository;

import com.universidad.patrones.model.Libro;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LibroRepository extends JpaRepository<Libro, Long> {

    boolean existsByIsbn(String isbn);

    Optional<Libro> findByIsbn(String isbn);
}

