package com.webshop.model;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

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


  /* @OneToMany(cascade = CascadeType.ALL)
   // @JoinColumn(name = "kupacId", referencedColumnName = "id")
   @Column(name="kupci_id")
    protected Set<Kupac> kupci = new HashSet<>();   */

    //zbog veze sa proizvodom
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "proizvod_id", referencedColumnName = "id")
    protected Proizvod proizvod;

    //jedan kupac daje vise ponuda
    @ManyToOne(fetch = FetchType.EAGER,cascade = CascadeType.ALL)
     @JoinColumn(name = "kupac_id", referencedColumnName = "id")
    protected Kupac kupac; //= new Kupac();


  /*  public Ponuda(long id, double cena, Set<Kupac> kupci) {
        this.id = id;
        this.cena = cena;
        this.kupci = kupci;
    }   */

    public Ponuda(long id, double cena, Kupac kupac) {
        this.id = id;
        this.cena = cena;
        this.kupac = kupac;
    }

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
