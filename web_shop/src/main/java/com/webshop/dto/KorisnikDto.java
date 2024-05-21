package com.webshop.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.webshop.model.Korisnik;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

public class KorisnikDto {

    //public enum Uloga {KUPAC, PRODAVAC}

   // private Long id;
    private String ime;
    private String prezime;
    private String korisnickoIme;
    private String mail;
    private String broj_telefona;
    //@JsonIgnore
    private String lozinka;
    //@JsonIgnore
    private String potvrda_lozinke;
    //private LocalDate datum_rodjenja;
    //private String profilnaSlika;
    //private String opis;
    @Enumerated(EnumType.STRING)
    private Korisnik.Uloga uloga;               //novi enum
    //private boolean blokiran;

    public KorisnikDto() {
    }

    //konstruktor sa svim poljima

    /*public KorisnikDto(Long id, String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka,
                       String potvrda_lozinke, LocalDate datum_rodjenja, String profilnaSlika, String opis, Korisnik.Uloga uloga, boolean blokiran) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.potvrda_lozinke = potvrda_lozinke;
        this.datum_rodjenja = datum_rodjenja;
        this.profilnaSlika = profilnaSlika;
        this.opis = opis;
        this.uloga = uloga;
        this.blokiran = blokiran;
    }*/


    //konstruktor bez korisnickog imena i lozinke


   /* public KorisnikDto(Long id, String ime, String prezime, String mail, String broj_telefona, LocalDate datum_rodjenja, String profilnaSlika,
                       String opis, Korisnik.Uloga uloga, boolean blokiran) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.datum_rodjenja = datum_rodjenja;
        this.profilnaSlika = profilnaSlika;
        this.opis = opis;
        this.uloga = uloga;
        //this.blokiran = blokiran;
    }*/

    //konstruktor bez id-a i uloge


    /*public KorisnikDto(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka, LocalDate datum_rodjenja,
                       String profilnaSlika, String opis, boolean blokiran) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.datum_rodjenja = datum_rodjenja;
        this.profilnaSlika = profilnaSlika;
        this.opis = opis;
        this.blokiran = blokiran;
    }*/

    //konstruktor po specifikaciji za registraciju

    /*public KorisnikDto(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka,
                    String potvrda_lozinke, Korisnik.Uloga uloga) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.potvrda_lozinke = potvrda_lozinke;
        this.uloga = uloga;
    }*/

    //konstruktor po specifikaciji za registraciju

    public KorisnikDto(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka,
                       String potvrda_lozinke, Korisnik.Uloga uloga) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.potvrda_lozinke = potvrda_lozinke;
        this.uloga = uloga;
    }

    public KorisnikDto(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, Korisnik.Uloga uloga) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.uloga = uloga;
    }

    //konstruktor bez lozinke i potvrde lozinke
    //koriscen za prikaz podataka u postmanu
   /* public KorisnikDto(Long id, String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, LocalDate datum_rodjenja,
                       String profilnaSlika, String opis, Korisnik.Uloga uloga, boolean blokiran) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.datum_rodjenja = datum_rodjenja;
        this.profilnaSlika = profilnaSlika;
        this.opis = opis;
        this.uloga = uloga;
        this.blokiran = blokiran;
    }*/

    /*public Long getId() {
        return id;
    }*/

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

    public String getPotvrda_lozinke() {
        return potvrda_lozinke;
    }

    /*public LocalDate getDatum_rodjenja() {
        return datum_rodjenja;
    }

    public String getProfilnaSlika() {
        return profilnaSlika;
    }

    public String getOpis() {
        return opis;
    }*/

    public Korisnik.Uloga getUloga() {
        return uloga;
    }
/*
    public boolean isBlokiran() {
        return blokiran;
    }*/

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
    }

   /* public void setId(Long id) {
        this.id = id;
    }*/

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

    public void setPotvrda_lozinke(String potvrda_lozinke) {
        this.potvrda_lozinke = potvrda_lozinke;
    }

   /* public void setDatum_rodjenja(LocalDate datum_rodjenja) {
        this.datum_rodjenja = datum_rodjenja;
    }

    public void setProfilnaSlika(String profilnaSlika) {
        this.profilnaSlika = profilnaSlika;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }*/

    public void setUloga(Korisnik.Uloga uloga) {
        this.uloga = uloga;
    }

   /* public void setBlokiran(boolean blokiran) {
        this.blokiran = blokiran;
    }*/
}
