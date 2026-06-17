package com.its.gestionelibreriadblarosa.service;

import com.its.gestionelibreriadblarosa.entity.Libro;
import java.util.List;

public interface LibroService {
    Libro salva(Libro libro);
    List<Libro> salvaTutti(List<Libro> libri);
    List<Libro> trovaTutti();
    Libro trovaPerId(Long id);
    Libro aggiorna(Long id, Libro libroAggiornato);
    void cancella(Long id);
    void cancellaTutto();
    List<Libro> cercaPerTitolo(String titolo);
    List<Libro> cercaPerAutore(String autore);
    Libro cercaPerIsbn(String isbn);
    List<Libro> cercaPerCategoria(String categoria);
}