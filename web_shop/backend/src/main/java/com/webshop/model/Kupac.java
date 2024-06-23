package com.webshop.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
//@DiscriminatorValue("KUPAC")
public class Kupac extends Korisnik implements Serializable {


    @OneToMany(mappedBy = "kupac", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Proizvod> kupljeni_proizvodi;

    @OneToMany(mappedBy = "kupac", fetch = FetchType.EAGER)  // cascade = CascadeType.ALL, orphanRemoval = true
    private Set<Recenzija> recenzije;


    @Column(nullable = true)
    private double prosecna_ocena;

    public Kupac() {
    }


    public Kupac(Long id, Set<Proizvod> proizvodi, Set<Recenzija> recenzije, double prosecna_ocena) {
        this.kupljeni_proizvodi = proizvodi;
        this.recenzije = recenzije;
        this.prosecna_ocena = prosecna_ocena;
    }



    public Set<Proizvod> getProizvodi() {
        return kupljeni_proizvodi;
    }

    public Set<Recenzija> getRecenzije() {
        return recenzije;
    }

    public double getProsecna_ocena() {
        return prosecna_ocena;
    }


    public void setProizvodi(Set<Proizvod> proizvodi) {
        this.kupljeni_proizvodi = proizvodi;
    }

    public void setRecenzije(Set<Recenzija> recenzije) {
        this.recenzije = recenzije;
    }

    public void setProsecna_ocena(double prosecna_ocena) {
        this.prosecna_ocena = prosecna_ocena;
    }

    public Kupac(Long id, String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka, LocalDate datum_rodjenja,
                 String profilna_slika, String opis, Uloga uloga, boolean blokiran, Set<Proizvod> kupljeni_proizvodi, Set<Recenzija> recenzije,
                 double prosecna_ocena) {
        super(id, ime, prezime, korisnickoIme, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran);
        this.kupljeni_proizvodi = kupljeni_proizvodi;
        this.recenzije = recenzije;
        this.prosecna_ocena = prosecna_ocena;
    }

    public Kupac(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka, String potvrda_lozinke, Uloga uloga) {
        super(ime, prezime, korisnickoIme, mail, broj_telefona, lozinka, potvrda_lozinke, uloga);
    }
}
