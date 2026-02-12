package com.example.assignment_3.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "utente")
public class User {

    @Id
    @Column(name = "idutente")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idUtente;
    @Column(name = "username")
    private String username;
    @Column(name = "password")
    private String password;

    public Long getIdUtente() {
        return idUtente;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }
}