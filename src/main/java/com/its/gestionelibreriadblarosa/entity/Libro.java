package com.its.gestionelibreriadblarosa.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Entity
@Table(name = "libri")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Libro {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String titolo;
    private String autore;
    private String isbn;
    private String categoria;

    @Column(name = "anno_pubblicazione")
    private Integer annoPubblicazione;

    private BigDecimal prezzo;
}