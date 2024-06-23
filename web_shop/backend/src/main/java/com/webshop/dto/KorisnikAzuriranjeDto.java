package com.webshop.dto;

import com.webshop.model.Korisnik;
import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;

public class KorisnikAzuriranjeDto {

    private String ime;
    private String prezime;
    private String korisnickoIme;
    private String mail;
    private String broj_telefona;
    private String lozinka;
    private String potvrda_lozinke;
    protected LocalDate datum_rodjenja;
    protected String profilna_slika;
    protected  String opis;
    @Enumerated(EnumType.STRING)
    private Korisnik.Uloga uloga;
    protected boolean blokiran;

    public KorisnikAzuriranjeDto() {
    }

    public KorisnikAzuriranjeDto(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka,
                                 String potvrda_lozinke, LocalDate datum_rodjenja, String profilna_slika, String opis) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.potvrda_lozinke = potvrda_lozinke;
        this.datum_rodjenja = datum_rodjenja;
        this.profilna_slika = profilna_slika;
        this.opis = opis;
    }

    public KorisnikAzuriranjeDto(String ime, String prezime, String korisnickoIme, String mail, String broj_telefona, String lozinka, String potvrda_lozinke, LocalDate datum_rodjenja, String profilna_slika, String opis, Korisnik.Uloga uloga) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnickoIme = korisnickoIme;
        this.mail = mail;
        this.broj_telefona = broj_telefona;
        this.lozinka = lozinka;
        this.potvrda_lozinke = potvrda_lozinke;
        this.datum_rodjenja = datum_rodjenja;
        this.profilna_slika = profilna_slika;
        this.opis = opis;
        this.uloga = uloga;
    }

    public String getOpis() {
        return opis;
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

    public LocalDate getDatum_rodjenja() {
        return datum_rodjenja;
    }

    public String getProfilna_slika() {
        return profilna_slika;
    }

    public Korisnik.Uloga getUloga() {
        return uloga;
    }

    public boolean isBlokiran() {
        return blokiran;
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

    public void setPotvrda_lozinke(String potvrda_lozinke) {
        this.potvrda_lozinke = potvrda_lozinke;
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

    public void setUloga(Korisnik.Uloga uloga) {
        this.uloga = uloga;
    }

    public void setBlokiran(boolean blokiran) {
        this.blokiran = blokiran;
    }
}
