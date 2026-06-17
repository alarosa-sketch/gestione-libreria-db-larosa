package com.its.gestionelibreriadblarosa.controller;

import com.its.gestionelibreriadblarosa.dto.LibroDTO;
import com.its.gestionelibreriadblarosa.entity.Libro;
import com.its.gestionelibreriadblarosa.service.LibroService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/libri")
public class LibreriaController {

    private final LibroService libroService;

    public LibreriaController(LibroService libroService) {
        this.libroService = libroService;
    }

    // CREA NUOVO LIBRO
    @PostMapping("/create")
    public ResponseEntity<String> creaLibro(@RequestBody LibroDTO dto){
        Libro libroIn = new Libro();
        libroIn.setId(dto.getId());
        libroIn.setTitolo(dto.getTitolo());
        libroIn.setAutore(dto.getAutore());
        libroIn.setIsbn(dto.getIsbn());
        libroIn.setCategoria(dto.getCategoria());
        libroIn.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libroIn.setPrezzo(dto.getPrezzo());

        Libro salvato = libroService.salva(libroIn);
        String messaggio = "Il libro '" + salvato.getTitolo() + "' è stato inserito nel database!";
        return new ResponseEntity<>(messaggio, HttpStatus.CREATED);
    }

    // INSERIMENTO DI MASSA (BULK)
    @PostMapping("/bulk")
    public ResponseEntity<String> creaLibriInMassa(@RequestBody List<LibroDTO> dtos) {
        List<Libro> libriIn = new ArrayList<>();
        for (LibroDTO dto : dtos) {
            Libro l = new Libro();
            l.setId(dto.getId());
            l.setTitolo(dto.getTitolo());
            l.setAutore(dto.getAutore());
            l.setIsbn(dto.getIsbn());
            l.setCategoria(dto.getCategoria());
            l.setAnnoPubblicazione(dto.getAnnoPubblicazione());
            l.setPrezzo(dto.getPrezzo());
            libriIn.add(l);
        }
        List<Libro> salvati = libroService.salvaTutti(libriIn);
        String messaggio = "Ben fatto! Inseriti con successo " + salvati.size() + " libri nel database!";
        return new ResponseEntity<>(messaggio, HttpStatus.CREATED);
    }

    // VISUALIZZA TUTTI I LIBRI
    @GetMapping("/get")
    public ResponseEntity<List<LibroDTO>> ottieniTuttiILibri() {
        List<Libro> libri = libroService.trovaTutti();
        List<LibroDTO> dtos = new ArrayList<>();
        for (Libro l : libri) {
            LibroDTO d = new LibroDTO();
            d.setId(l.getId());
            d.setTitolo(l.getTitolo());
            d.setAutore(l.getAutore());
            d.setIsbn(l.getIsbn());
            d.setCategoria(l.getCategoria());
            d.setAnnoPubblicazione(l.getAnnoPubblicazione());
            d.setPrezzo(l.getPrezzo());
            dtos.add(d);
        }
        return ResponseEntity.ok(dtos);
    }

    // CERCA LIBRO CON ID
    @GetMapping("/{id}")
    public ResponseEntity<LibroDTO> ottieniLibroPerId(@PathVariable Long id){
        Libro l = libroService.trovaPerId(id);
        LibroDTO d = new LibroDTO();
        d.setId(l.getId());
        d.setTitolo(l.getTitolo());
        d.setAutore(l.getAutore());
        d.setIsbn(l.getIsbn());
        d.setCategoria(l.getCategoria());
        d.setAnnoPubblicazione(l.getAnnoPubblicazione());
        d.setPrezzo(l.getPrezzo());
        return ResponseEntity.ok(d);
    }

    // MODIFICA LIBRO ESISTENTE
    @PutMapping("/{id}")
    public ResponseEntity<String> aggiornaLibro(@PathVariable Long id, @RequestBody LibroDTO dto){
        Libro libroAggiornatoIn = new Libro();
        libroAggiornatoIn.setId(dto.getId());
        libroAggiornatoIn.setTitolo(dto.getTitolo());
        libroAggiornatoIn.setAutore(dto.getAutore());
        libroAggiornatoIn.setIsbn(dto.getIsbn());
        libroAggiornatoIn.setCategoria(dto.getCategoria());
        libroAggiornatoIn.setAnnoPubblicazione(dto.getAnnoPubblicazione());
        libroAggiornatoIn.setPrezzo(dto.getPrezzo());

        libroService.aggiorna(id, libroAggiornatoIn);
        String messaggio = "Il libro con ID " + id + " è stato modificato con successo!";
        return ResponseEntity.ok(messaggio);
    }

    // ELIMINA LIBRO ATTRAVERSO ID
    @DeleteMapping("/{id}")
    public ResponseEntity<String> cancellaLibro(@PathVariable Long id) {
        libroService.cancella(id);
        String messaggio = "Il libro con ID " + id + " è stato eliminato con successo!";
        return ResponseEntity.ok(messaggio);
    }

    // ELIMINA TUTTO
    @DeleteMapping("/delete-all")
    public ResponseEntity<String> cancellaTuttiILibri() {
        libroService.cancellaTutto();
        String messaggio = "Tutti i libri sono stati eliminati con successo!";
        return ResponseEntity.ok(messaggio);
    }

    // OPERAZIONI DI RICERCA CON GETTER/SETTER BLINDATI

    // CERCA TITOLO
    @GetMapping("/cerca/titolo")
    public ResponseEntity<List<LibroDTO>> cercaPerTitolo(@RequestParam String titolo) {
        List<Libro> libri = libroService.cercaPerTitolo(titolo);
        List<LibroDTO> dtos = new ArrayList<>();
        for (Libro l : libri) {
            LibroDTO d = new LibroDTO();
            d.setId(l.getId());
            d.setTitolo(l.getTitolo());
            d.setAutore(l.getAutore());
            d.setIsbn(l.getIsbn());
            d.setCategoria(l.getCategoria());
            d.setAnnoPubblicazione(l.getAnnoPubblicazione());
            d.setPrezzo(l.getPrezzo());
            dtos.add(d);
        }
        return ResponseEntity.ok(dtos);
    }

    // CERCA AUTORE
    @GetMapping("/cerca/autore")
    public ResponseEntity<List<LibroDTO>> cercaPerAutore(@RequestParam String autore) {
        List<Libro> libri = libroService.cercaPerAutore(autore);
        List<LibroDTO> dtos = new ArrayList<>();
        for (Libro l : libri) {
            LibroDTO d = new LibroDTO();
            d.setId(l.getId());
            d.setTitolo(l.getTitolo());
            d.setAutore(l.getAutore());
            d.setIsbn(l.getIsbn());
            d.setCategoria(l.getCategoria());
            d.setAnnoPubblicazione(l.getAnnoPubblicazione());
            d.setPrezzo(l.getPrezzo());
            dtos.add(d);
        }
        return ResponseEntity.ok(dtos);
    }

    // CERCA ISBN (METODO RE-INGEGNERIZZATO E TOTALMENTE SICURO)
    @GetMapping("/cerca")
    public ResponseEntity<LibroDTO> cercaPerIsbn(@RequestParam String isbn) {
        if (isbn == null || isbn.trim().isEmpty()) {
            throw new IllegalArgumentException("Il parametro ISBN inserito non può essere vuoto.");
        }

        // Estrae l'entità (se non esiste o è vuoto risponde con 404 tramite il Service)
        Libro l = libroService.cercaPerIsbn(isbn.trim());

        // Mappatura esplicita per evitare conflitti d'ordine nei costruttori Lombok
        LibroDTO dtoOut = new LibroDTO();
        dtoOut.setId(l.getId());
        dtoOut.setTitolo(l.getTitolo());
        dtoOut.setAutore(l.getAutore());
        dtoOut.setIsbn(l.getIsbn());
        dtoOut.setCategoria(l.getCategoria());
        dtoOut.setAnnoPubblicazione(l.getAnnoPubblicazione());
        dtoOut.setPrezzo(l.getPrezzo());

        return ResponseEntity.ok(dtoOut);
    }

    // CERCA CATEGORIA
    @GetMapping("/cerca/categoria")
    public ResponseEntity<List<LibroDTO>> cercaPerCategoria(@RequestParam String categoria){
        List<Libro> libri = libroService.cercaPerCategoria(categoria);
        List<LibroDTO> dtos = new ArrayList<>();
        for (Libro l : libri){
            LibroDTO d = new LibroDTO();
            d.setId(l.getId());
            d.setTitolo(l.getTitolo());
            d.setAutore(l.getAutore());
            d.setIsbn(l.getIsbn());
            d.setCategoria(l.getCategoria());
            d.setAnnoPubblicazione(l.getAnnoPubblicazione());
            d.setPrezzo(l.getPrezzo());
            dtos.add(d);
        }
        return ResponseEntity.ok(dtos);
    }
}