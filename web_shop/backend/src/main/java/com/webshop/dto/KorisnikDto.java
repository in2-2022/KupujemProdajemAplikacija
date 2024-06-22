package com.webshop.dto;

import com.webshop.model.Korisnik;

import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class KorisnikDto {

    //public enum Uloga {KUPAC, PRODAVAC}
    private Long id;
    private String ime;
    private String prezime;
    private String korisnickoIme;
    private String mail;
    private String broj_telefona;
    //@JsonIgnore
    private String lozinka;
    //@JsonIgnore
    private String potvrda_lozinke;
    @Enumerated(EnumType.STRING)
    private Korisnik.Uloga uloga;               //novi enum? ili provera u kontroleru

    public KorisnikDto() {
    }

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

    //konstruktor bez lozinke i potvrde lozinke

    public KorisnikDto(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, Korisnik.Uloga uloga) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.uloga = uloga;
    }

    public KorisnikDto(Korisnik k) {
        this.id=k.getId();
        this.ime = k.getIme();
        this.prezime = k.getPrezime();
        this.korisnickoIme = k.getKorisnickoIme();
        this.mail = k.getMail();
        this.broj_telefona=k.getBroj_telefona();
        this.uloga=k.getUloga();
    }

    public KorisnikDto(Long id, String ime, String prezime, String korisnickoIme, String mail, String broj_telefona,
                       String lozinka, String potvrda_lozinke, Korisnik.Uloga uloga) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.potvrda_lozinke = potvrda_lozinke;
        this.uloga = uloga;
    }

    public Long getId() {
        return id;
    }

   public void setId(Long id) {
        this.id = id;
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

    public String getPotvrda_lozinke() {
        return potvrda_lozinke;
    }

    public Korisnik.Uloga getUloga() {
        return uloga;
    }

    public void setLozinka(String lozinka) {
        this.lozinka = lozinka;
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

    public void setPotvrda_lozinke(String potvrda_lozinke) {
        this.potvrda_lozinke = potvrda_lozinke;
    }


    public void setUloga(Korisnik.Uloga uloga) {
        this.uloga = uloga;
    }

}
