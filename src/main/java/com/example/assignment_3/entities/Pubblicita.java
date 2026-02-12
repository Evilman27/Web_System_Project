package com.example.assignment_3.entities;
import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "pubblicita")
public class Pubblicita implements Serializable{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idpubblicita;
    @Column(name="titolo")
    private String titolo;
    @Column(name="durata")
    private int durata;

    public Long getIdPubblicita() {
        return idpubblicita;
    }

    public void setIdPubblicita(Long idpubblicita) {
        this.idpubblicita = idpubblicita;
    }

    public String getTitolo() {
        return titolo;
    }

    public void setTitolo(String titolo) {
        this.titolo = titolo;
    }

    public int getDurata() {
        return durata;
    }

    public void setDurata(int durata) {
        this.durata = durata;
    }
}

