package com.its.gestionelibreriadblarosa.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.math.BigDecimal;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LibroDTO {
    private Long id;
    private String titolo;
    private String autore;
    private String isbn;
    private String categoria;
    private Integer annoPubblicazione;
    private BigDecimal prezzo;
}