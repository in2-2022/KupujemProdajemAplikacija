package com.webshop.model;

import java.io.Serializable;
import jakarta.persistence.*;

@Entity
@Table(name = "ponuda")
public class Ponuda implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private long id;

    @Column
    private double cena;

    //jedan kupac dao jednu ponudu?
  /*  @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "kupacId", referencedColumnName = "id")
    protected Korisnik kupac;  */

/*    public Ponuda(long id, double cena, Korisnik kupac) {
        this.id = id;
        this.cena = cena;
        this.kupac = kupac;
    }  */

    public Ponuda() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }
}
