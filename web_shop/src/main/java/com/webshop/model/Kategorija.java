package com.webshop.model;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name="kategorija")
public class Kategorija implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private long id;

    @Column
    private String naziv;

    public Kategorija(long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    public Kategorija() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }
}
