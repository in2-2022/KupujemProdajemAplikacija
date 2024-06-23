package com.webshop.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;

import java.io.Serializable;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

@Entity
//@DiscriminatorValue("PRODAVAC")

public class Prodavac extends Korisnik implements Serializable {


//, fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true
    @OneToMany(mappedBy = "prodavac", fetch = FetchType.EAGER)
    private Set<Proizvod> proizvodi_na_prodaju = new HashSet<>(); // = new HashSet<>();

    @OneToMany(mappedBy = "prodavac", fetch = FetchType.EAGER)  //, cascade = CascadeType.ALL, orphanRemoval = true
    private Set<Recenzija> recenzije = new HashSet<>();    // = new HashSet<>();


    @Column(nullable = true)
    private double prosecna_ocena;

    public Prodavac() {
    }

    public Prodavac(Long id, Set<Proizvod> proizvodi, Set<Recenzija> recenzije, double prosecna_ocena) {
        this.proizvodi_na_prodaju = proizvodi;
        this.recenzije = recenzije;
        this.prosecna_ocena = prosecna_ocena;
    }

    public Prodavac(Long id, String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka, LocalDate datum_rodjenja,
                    String profilna_slika, String opis, Uloga uloga, boolean blokiran, Long id1, Set<Proizvod> proizvodi_na_prodaju, Set<Recenzija> recenzije,
                    double prosecna_ocena) {
        super(id, ime, prezime, korisnickoIme, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran);
        this.proizvodi_na_prodaju = proizvodi_na_prodaju;
        this.recenzije = recenzije;
        this.prosecna_ocena = prosecna_ocena;
    }



    public Set<Proizvod> getProizvodi() {
        return proizvodi_na_prodaju;
    }

    public Set<Recenzija> getRecenzije() {
        return recenzije;
    }

    public double getProsecna_ocena() {
        return prosecna_ocena;
    }



    public void setProizvodi(Set<Proizvod> proizvodi) {
        this.proizvodi_na_prodaju = proizvodi;
    }

    public void setRecenzije(Set<Recenzija> recenzije) {
        this.recenzije = recenzije;
    }

    public void setProsecna_ocena(double prosecna_ocena) {
        this.prosecna_ocena = prosecna_ocena;
    }

    public Prodavac(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka, String potvrda_lozinke, Uloga uloga) {
        super(ime, prezime, korisnickoIme, mail, broj_telefona, lozinka, potvrda_lozinke, uloga);
    }
}
