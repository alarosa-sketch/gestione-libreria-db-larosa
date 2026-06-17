package com.its.gestionelibreriadblarosa.service.ServiceImpl;

import com.its.gestionelibreriadblarosa.entity.Libro;
import com.its.gestionelibreriadblarosa.error.RisorsaNonTrovataException;
import com.its.gestionelibreriadblarosa.repository.LibreriaRepository;
import com.its.gestionelibreriadblarosa.service.LibroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class LibroServiceImpl implements LibroService {

    @Autowired
    private LibreriaRepository libreriaRepository;

    @Override
    public Libro salva(Libro libro) {
        if (!validaCategoria(libro.getCategoria())){
            throw new IllegalArgumentException("Errore: La categoria inserita non è supportata nella biblioteca.");
        }
        return libreriaRepository.save(libro);
    }

    @Override
    public List<Libro> salvaTutti(List<Libro> libri) {
        for (Libro libro : libri) {
            if (!validaCategoria(libro.getCategoria())) {
                throw new IllegalArgumentException("Errore: Il libro '" + libro.getTitolo() + "' contiene una categoria non supportata (" + libro.getCategoria() + ").");
            }
        }
        return libreriaRepository.saveAll(libri);
    }

    @Override
    public List<Libro> trovaTutti() {
        return libreriaRepository.findAll();
    }

    @Override
    public Libro trovaPerId(Long id) {
        return libreriaRepository.findById(id)
                .orElseThrow(() -> new RisorsaNonTrovataException("Libro non trovato con ID: " + id));
    }

    @Override
    public Libro aggiorna(Long id, Libro libroAggiornato) {
        Libro libroEsistente = trovaPerId(id);

        if (!validaCategoria(libroAggiornato.getCategoria())){
            throw new IllegalArgumentException("Errore: La nuova categoria inserita non è valida.");
        }

        libroEsistente.setTitolo(libroAggiornato.getTitolo());
        libroEsistente.setAutore(libroAggiornato.getAutore());
        libroEsistente.setIsbn(libroAggiornato.getIsbn());
        libroEsistente.setCategoria(libroAggiornato.getCategoria());
        libroEsistente.setAnnoPubblicazione(libroAggiornato.getAnnoPubblicazione());
        libroEsistente.setPrezzo(libroAggiornato.getPrezzo());

        return libreriaRepository.save(libroEsistente);
    }

    @Override
    public void cancella(Long id) {
        Libro libro = trovaPerId(id);
        libreriaRepository.delete(libro);
    }

    @Override
    public void cancellaTutto() {
        libreriaRepository.deleteAll();
    }

    @Override
    public List<Libro> cercaPerTitolo(String titolo) {
        return libreriaRepository.findByTitoloContainingIgnoreCase(titolo);
    }

    @Override
    public List<Libro> cercaPerAutore(String autore) {
        return libreriaRepository.findByAutoreIgnoreCase(autore);
    }

    @Override
    public Libro cercaPerIsbn(String isbn) {
        List<Libro> risultati = libreriaRepository.findByIsbn(isbn);
        if (risultati == null || risultati.isEmpty()) {
            throw new RisorsaNonTrovataException("Nessun libro trovato con codice ISBN: " + isbn);
        }
        // Ritorna il primo trovato in totale sicurezza senza crashare
        return risultati.get(0);
    }

    @Override
    public List<Libro> cercaPerCategoria(String categoria) {
        if (!validaCategoria(categoria)){
            throw new IllegalArgumentException("Errore: La categoria '" + categoria + "' non rientra tra quelle gestite.");
        }
        return libreriaRepository.findByCategoriaIgnoreCase(categoria.trim());
    }

    private boolean validaCategoria(String categoria) {
        if (categoria == null) {
            return false;
        }
        String catPulita = categoria.trim();
        return catPulita.equalsIgnoreCase("Giallo") ||
                catPulita.equalsIgnoreCase("Thriller") ||
                catPulita.equalsIgnoreCase("Noir") ||
                catPulita.equalsIgnoreCase("Hard-boiled") ||
                catPulita.equalsIgnoreCase("Romanzo Rosa") ||
                catPulita.equalsIgnoreCase("Fantasy") ||
                catPulita.equalsIgnoreCase("Fantascienza") ||
                catPulita.equalsIgnoreCase("Horror") ||
                catPulita.equalsIgnoreCase("Narrativa Storica") ||
                catPulita.equalsIgnoreCase("Romanzo di Formazione") ||
                catPulita.equalsIgnoreCase("Biografie") ||
                catPulita.equalsIgnoreCase("Autobiografie") ||
                catPulita.equalsIgnoreCase("Storia") ||
                catPulita.equalsIgnoreCase("Scienze") ||
                catPulita.equalsIgnoreCase("Natura") ||
                catPulita.equalsIgnoreCase("Filosofia") ||
                catPulita.equalsIgnoreCase("Religione") ||
                catPulita.equalsIgnoreCase("Psicologia") ||
                catPulita.equalsIgnoreCase("Attualità") ||
                catPulita.equalsIgnoreCase("Politica") ||
                catPulita.equalsIgnoreCase("Società") ||
                catPulita.equalsIgnoreCase("Geografia") ||
                catPulita.equalsIgnoreCase("Poesia") ||
                catPulita.equalsIgnoreCase("Letteratura") ||
                catPulita.equalsIgnoreCase("Viaggi") ||
                catPulita.equalsIgnoreCase("Cucina") ||
                catPulita.equalsIgnoreCase("Arte") ||
                catPulita.equalsIgnoreCase("Fotografia") ||
                catPulita.equalsIgnoreCase("Benessere") ||
                catPulita.equalsIgnoreCase("Hobby") ||
                catPulita.equalsIgnoreCase("Sport") ||
                catPulita.equalsIgnoreCase("Fumetti") ||
                catPulita.equalsIgnoreCase("Graphic Novel") ||
                catPulita.equalsIgnoreCase("Illustrazioni") ||
                catPulita.equalsIgnoreCase("Fiabe") ||
                catPulita.equalsIgnoreCase("Favole") ||
                catPulita.equalsIgnoreCase("Bambini") ||
                catPulita.equalsIgnoreCase("Teen") ||
                catPulita.equalsIgnoreCase("Scuola") ||
                catPulita.equalsIgnoreCase("Lingua Straniera") ||
                catPulita.equalsIgnoreCase("Cultura") ||
                catPulita.equalsIgnoreCase("Saggistica") ;
    }
}