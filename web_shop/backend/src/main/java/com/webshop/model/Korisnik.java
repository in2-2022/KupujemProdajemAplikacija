package com.webshop.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.io.Serializable;
import java.time.LocalDate;
import java.net.URL;

import jakarta.persistence.*;


@Entity
@Table(name = "korisnik")

@Inheritance(strategy = InheritanceType.JOINED)
//@DiscriminatorColumn(name = "uloga")
public class Korisnik implements Serializable {

    public enum Uloga {KUPAC, PRODAVAC, ADMINISTRATOR}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private Long id;

    @Column (nullable = false)
    protected String ime;

    @Column(nullable = false)
    protected String prezime;

    @Column(unique = true, nullable = false, name = "korisnicko_ime")
    protected String korisnickoIme;

    @Column(unique = true, nullable = false)
    protected String mail;

    @Column
    protected String broj_telefona;

    @Column
    protected String lozinka;

    @Column
    protected String potvrda_lozinke;

    @Column
    protected LocalDate datum_rodjenja;

    @Column(nullable = true)
   // protected URL profilna_slika;
    protected  String profilna_slika;

    @Column
    protected  String opis;

    @Enumerated(EnumType.STRING)
    @Column(insertable=true, updatable=true)
    protected Uloga uloga;

    @Column(nullable = true)
    protected boolean blokiran;

    public Korisnik() {
    }

    public Korisnik(Long id, String ime, String prezime, String korisnickoIme, String mail,
                    String broj_telefona, String lozinka, LocalDate datum_rodjenja, String profilna_slika,
                    String opis, Uloga uloga, boolean blokiran) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.datum_rodjenja = datum_rodjenja;
        this.profilna_slika = profilna_slika;
        this.opis = opis;
        this.uloga = uloga;
        this.blokiran = blokiran;
    }

    //konstruktor po specifikaciji za registraciju

    public Korisnik(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka,
                    String potvrda_lozinke, Uloga uloga) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.potvrda_lozinke = potvrda_lozinke;
        this.uloga = uloga;
    }

    /*public Korisnik(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, Uloga uloga) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.uloga = uloga;
    }*/

    public Long getId() {
        return id;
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

    public String getBroj_telefona() {
        return broj_telefona;
    }

    public String getLozinka() {
        return lozinka;
    }

    public LocalDate getDatum_rodjenja() {
        return datum_rodjenja;
    }

    public String getProfilna_slika() {
        return profilna_slika;
    }

    public String getPotvrda_lozinke() {
        return potvrda_lozinke;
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

    public void setId(Long id) {
        this.id = id;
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

    public void setBroj_telefona(String broj_telefona) {
        this.broj_telefona = broj_telefona;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

    public void setDatum_rodjenja(LocalDate datum_rodjenja) {
        this.datum_rodjenja = datum_rodjenja;
    }

    public void setProfilna_slika(String profilna_slika) {
        this.profilna_slika = profilna_slika;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public void setUloga(Uloga uloga) {
        this.uloga = uloga;
    }

    public void setBlokiran(boolean blokiran) {
        this.blokiran = blokiran;
    }
}
