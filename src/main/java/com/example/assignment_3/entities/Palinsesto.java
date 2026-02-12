package com.example.assignment_3.entities;

import jakarta.persistence.*;
import java.io.Serializable;
import java.util.Set;

@Entity
@Table(name = "palinsesto")
public class Palinsesto implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer idpalinsesto;

    @Column(name = "descrizione")
    private String descrizione;

    @Column(name = "path")
    private String path;

    @OneToMany(mappedBy = "palinsesto")
    private Set<Impianto> impianti;

    public Integer getId() {
        return idpalinsesto;
    }

    public void setId(Integer idpalinsesto) {
        this.idpalinsesto = idpalinsesto;
    }

    public  String getDescrizione(){
        return descrizione;
    }

    public void setDescrizione(String descrizione){
        this.descrizione = descrizione;
    }

    public String getPath() {
        return path;
    }

    public void setPath(String path) {
        this.path = path;
    }

    public Set<Impianto> getImpianti() {
        return impianti;
    }

    public void setImpianti(Set<Impianto> impianti) {
        this.impianti = impianti;
    }
}
