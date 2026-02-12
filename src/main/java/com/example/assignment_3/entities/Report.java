package com.example.assignment_3.entities;

public class Report {
    private String descrizione;
    private Integer idPalinsesto;
    private int numeroDiApparizioni;
    private int impressions;


    public Report(String descrizione, Integer idPalinsesto, int numeroDiApparizioni, int impressions) {
        this.descrizione = descrizione;
        this.idPalinsesto = idPalinsesto;
        this.impressions = impressions;
        this.numeroDiApparizioni = numeroDiApparizioni;
    }

    public String getDescrizione() {
        return descrizione;
    }

    public void setDescrizione(String descrizione) {
        this.descrizione = descrizione;
    }

    public Integer getIdPalinsesto() {
        return idPalinsesto;
    }

    public void setIdPalinsesto(Integer idPalinsesto) {
        this.idPalinsesto = idPalinsesto;
    }

    public int getImpressions() {
        return impressions;
    }

    public void setImpressions(int impressions) {
        this.impressions = impressions;
    }

    public int getNumeroDiApparizioni() {
        return numeroDiApparizioni;
    }

    public void setNumeroDiApparizioni(int numeroDiApparizioni) {
        this.numeroDiApparizioni = numeroDiApparizioni;
    }
}

