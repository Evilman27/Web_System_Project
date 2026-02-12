package com.example.assignment_3.entities;

import jakarta.persistence.*;

@Entity
public class Contiene {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "idpubblicita")
    private Pubblicita pubblicita;

    @ManyToOne
    @JoinColumn(name = "idpalinsesto")
    private Palinsesto palinsesto;


    public Pubblicita getPubblicita() {
        return pubblicita;
    }

    public void setPubblicita(Pubblicita pubblicita) {
        this.pubblicita = pubblicita;
    }

    public Palinsesto getPalinsesto() {
        return palinsesto;
    }

    public void setPalinsesto(Palinsesto palinsesto) {
        this.palinsesto = palinsesto;
    }
}
