package com.example.assignment_3.entities;

import jakarta.persistence.*;
import java.sql.Timestamp;

@Entity
public class Segnalazione {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idsegnalazione;

    @ManyToOne
    @JoinColumn(name = "idimpianto")
    private Impianto impianto;

    @ManyToOne
    @JoinColumn(name = "idpalinsesto")
    private Palinsesto palinsesto;

    @Column(name= "idcartellone")
    private Long idcartellone;

    @Column(name= "durata")
    private Integer durata;

    @Column(name= "timestamp")
    private Timestamp timestamp;


    public Long getIdsegnalazione() {
        return idsegnalazione;
    }

    public void setIdsegnalazione(Long idsegnalazione) {
        this.idsegnalazione = idsegnalazione;
    }

    public Impianto getImpianto() { return impianto; }

    public void setImpianto(Impianto impianto) { this.impianto = impianto; }

    public Palinsesto getPalinsesto() {
        return palinsesto;
    }

    public void setPalinsesto(Palinsesto palinsesto) {
        this.palinsesto = palinsesto;
    }

    public Long getIdcartellone() { return idcartellone; }

    public void setIdcartellone(Long idcartellone) { this.idcartellone = idcartellone; }

    public Integer getDurata() { return durata; }

    public void setDurata(Integer durata) { this.durata = durata; }

    public Timestamp getTimestamp() { return timestamp;
    }

    public void setTimestamp(Timestamp timestamp) { this.timestamp = timestamp; }
}