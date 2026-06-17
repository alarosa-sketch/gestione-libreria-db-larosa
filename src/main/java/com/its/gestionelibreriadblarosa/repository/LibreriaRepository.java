package com.its.gestionelibreriadblarosa.repository;

import com.its.gestionelibreriadblarosa.entity.Libro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LibreriaRepository extends JpaRepository<Libro, Long> {
    List<Libro> findByTitoloContainingIgnoreCase(String titolo);
    List<Libro> findByAutoreIgnoreCase(String autore);

    // Utilizziamo una lista per evitare eccezioni di duplicati a livello database
    List<Libro> findByIsbn(String isbn);

    List<Libro> findByCategoriaIgnoreCase(String categoria);
}