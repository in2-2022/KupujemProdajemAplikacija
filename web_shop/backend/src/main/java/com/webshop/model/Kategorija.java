package com.webshop.model;

import java.io.Serializable;
import java.util.List;

import jakarta.persistence.*;
import org.hibernate.annotations.CollectionId;

@Entity
@Table(name="kategorija")
public class Kategorija implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private long id;

    @Column
    private String naziv;

    /*@OneToMany(mappedBy = "kategorija", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<Proizvod> proizvodi;*/

    public Kategorija(long id, String naziv) {
        this.id = id;
        this.naziv = naziv;

    }

    /*public Kategorija(long id, String naziv, List<Proizvod> proizvodi) {
        this.id = id;
        this.naziv = naziv;
        this.proizvodi = proizvodi;
    }*/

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

    //public List<Proizvod> getProizvodi() {return proizvodi;}
}
