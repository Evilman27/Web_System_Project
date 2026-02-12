package com.example.assignment_3.entities;
import jakarta.persistence.*;
import java.io.Serializable;

@Entity
@Table(name = "impianto")
public class Impianto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idimpianto;
    @Column(name = "descrizione")
    private String descrizione;
    @Column(name = "latitudine")
    private double latitudine;
    @Column(name = "longitudine")
    private double longitudine;
    @Column(name = "attivo")
    private boolean attivo;

    @ManyToOne
    @JoinColumn(name = "idpalinsesto")
    private Palinsesto palinsesto;

    public Integer getIdImpianto() {
        return idimpianto;
    }

    public void setIdImpianto(Integer idimpianto) {
        this.idimpianto = idimpianto;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public double getLatitudine() {
        return latitudine;
    }

    public void setLatitudine(double latitudine) {
        this.latitudine = latitudine;
    }

    public double getLongitudine() {
        return longitudine;
    }

    public void setLongitudine(double longitudine) {
        this.longitudine = longitudine;
    }

    public boolean isAttivo() {
        return attivo;
    }

    public void setAttivo(boolean attivo) {
        this.attivo = attivo;
    }

    public Palinsesto getPalinsesto() {
        return palinsesto;
    }

    public void setPalinsesto(Palinsesto palinsesto) {
        this.palinsesto = palinsesto;
    }
}
