package com.webshop;

import jakarta.persistence.*;

import java.io.Serializable;
import java.net.URL;
import java.time.LocalDate;

@Entity
@Table (name = "com.webshop.model.Korisnik")

public class Korisnik implements Serializable {

    public enum Uloga {KUPAC, PRODAVAC, ADMINISTRATOR}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    
    private long id;

    @Column (nullable = false)
    protected String ime;

    @Column(nullable = false)
    protected String prezime;

    @Column(unique = true, nullable = false, name = "korisnicko_ime")
    protected String korisnickoIme;

    @Column(unique = true, nullable = false)
    protected String mail;


    @Column
    protected int broj_telefona;

    @Column
    protected String lozinka;

    @Column
    protected LocalDate datum_rodjenja;

    @Column
    protected  String opis;

    @Enumerated(EnumType.STRING)
    @Column
    protected Uloga uloga;

    @Column
    protected boolean blokiran;

    @Column
    protected URL profilna_slika;

    public Korisnik() {}

    public Korisnik(String ime, String prezime, String korisnickoIme, String mail, int broj_telefona, String lozinka, LocalDate datum_rodjenja, String opis, Uloga uloga, boolean blokiran, URL profilna_slika) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.datum_rodjenja = datum_rodjenja;
        this.opis = opis;
        this.uloga = uloga;
        this.blokiran = blokiran;
        this.profilna_slika = profilna_slika;
    }

    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public String getKorisnickoIme() {
        return korisnickoIme;
    }

    public String getMail() {
        return mail;
    }

    public int getBroj_telefona() {
        return broj_telefona;
    }

    public String getLozinka() {
        return lozinka;
    }

    public LocalDate getDatum_rodjenja() {
        return datum_rodjenja;
    }

    public String getOpis() {
        return opis;
    }

    public Uloga getUloga() {
        return uloga;
    }

    public boolean isBlokiran() {
        return blokiran;
    }

    public URL getProfilna_slika() {
        return profilna_slika;
    }

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setBlokiran(boolean blokiran) {
        this.blokiran = blokiran;
    }

    public void setIme(String ime) {
        this.ime = ime;
    }

    public void setPrezime(String prezime) {
        this.prezime = prezime;
    }

    public void setKorisnickoIme(String korisnickoIme) {
        this.korisnickoIme = korisnickoIme;
    }

    public void setMail(String mail) {
        this.mail = mail;
    }

    public void setBroj_telefona(int broj_telefona) {
        this.broj_telefona = broj_telefona;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public void setDatum_rodjenja(LocalDate datum_rodjenja) {
        this.datum_rodjenja = datum_rodjenja;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public void setUloga(Uloga uloga) {
        this.uloga = uloga;
    }

    public void setProfilna_slika(URL profilna_slika) {
        this.profilna_slika = profilna_slika;
    }
}



