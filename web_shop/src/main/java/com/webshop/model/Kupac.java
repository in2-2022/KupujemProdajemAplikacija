package com.webshop.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
//@Inheritance(strategy = InheritanceType.JOINED)
public class Kupac extends Korisnik implements Serializable {

  /* @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;*/

 /*   @OneToMany(mappedBy = "kupac", fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    private Set<Proizvod> kupljeni_proizvodi = new HashSet<>();   */

    @OneToMany(mappedBy = "kupac", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Proizvod> kupljeni_proizvodi;  //= new HashSet<>();

    @OneToMany(mappedBy = "kupac", fetch = FetchType.LAZY, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Recenzija> recenzije; // = new HashSet<>();


 /*   @ManyToMany
    @JoinTable(name = "kupac",
            joinColumns = @JoinColumn(name = "korisnik_id", referencedColumnName = "id"),
            inverseJoinColumns = @JoinColumn(name = "recenzija_id", referencedColumnName = "id"))
    private Set<Recenzija> recenzije = new HashSet<>();    */

    @Column(nullable = true)
    private double prosecna_ocena;

    public Kupac() {
    }


    public Kupac(Long id, Set<Proizvod> proizvodi, Set<Recenzija> recenzije, double prosecna_ocena) {
      //this.id = id;
        this.kupljeni_proizvodi = proizvodi;
        this.recenzije = recenzije;
        this.prosecna_ocena = prosecna_ocena;
    }

 /* @Override
    public Long getId() {
        return id;
    }*/

    public Set<Proizvod> getProizvodi() {
        return kupljeni_proizvodi;
    }

    public Set<Recenzija> getRecenzije() {
        return recenzije;
    }

    public double getProsecna_ocena() {
        return prosecna_ocena;
    }
   /* @Override
    public void setId(Long id) {
        this.id = id;
    }*/

    public void setProizvodi(Set<Proizvod> proizvodi) {
        this.kupljeni_proizvodi = proizvodi;
    }

    public void setRecenzije(Set<Recenzija> recenzije) {
        this.recenzije = recenzije;
    }

    public void setProsecna_ocena(double prosecna_ocena) {
        this.prosecna_ocena = prosecna_ocena;
    }

    public Kupac(Long id, String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka, LocalDate datum_rodjenja, URL profilna_slika, String opis, Uloga uloga, boolean blokiran, Long id1, Set<Proizvod> kupljeni_proizvodi, Set<Recenzija> recenzije, double prosecna_ocena) {
        super(id, ime, prezime, korisnickoIme, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran);
        //this.id = id1;
        this.kupljeni_proizvodi = kupljeni_proizvodi;
        this.recenzije = recenzije;
        this.prosecna_ocena = prosecna_ocena;
    }
}
