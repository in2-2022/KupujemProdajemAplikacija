package com.webshop.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.Proizvod;
import com.webshop.model.Recenzija;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class KupacDto {

    private Long id;
    private String ime;
    private String prezime;
    private String korisnicko_ime;
    private String mail;
    private String br_telefona;
    private LocalDate datum_rodjenja;
    private String profilna_slika;
    private String opis;
    private Korisnik.Uloga uloga;
    private boolean blokiran;
    @JsonIgnore
    private Set<Proizvod> kupljeni_proizvodi = new HashSet<>();
    @JsonIgnore
    private Set<Recenzija> recenzije_od_korisnika = new HashSet<>();
    private double prosecna_ocena;


    public String getIme() {
        return ime;
    }

    public String getPrezime() {
        return prezime;
    }

    public String getKorisnicko_ime() {
        return korisnicko_ime;
    }

    public String getMail() {
        return mail;
    }

    public String getBr_telefona() {
        return br_telefona;
    }

    public LocalDate getDatum_rodjenja() {
        return datum_rodjenja;
    }

    public String getProfilna_slika() {
        return profilna_slika;
    }

    public String getOpis() {
        return opis;
    }

    public Korisnik.Uloga getUloga() {
        return uloga;
    }

    public boolean isBlokiran() {
        return blokiran;
    }

    public Set<Proizvod> getKupljeni_proizvodi() {
        return kupljeni_proizvodi;
    }

    public Set<Recenzija> getRecenzije_od_korisnika() {
        return recenzije_od_korisnika;
    }

    public double getProsecna_ocena() {
        return prosecna_ocena;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public KupacDto(){}

    public  KupacDto(Kupac kupac) {
        // this.id = kupac.getId();
        this.ime = kupac.getIme();
        this.prezime = kupac.getPrezime();
        this.korisnicko_ime = kupac.getKorisnickoIme();
        this.mail = kupac.getMail();
        this.br_telefona = kupac.getBroj_telefona();
        this.datum_rodjenja = kupac.getDatum_rodjenja();
        this.profilna_slika = kupac.getProfilna_slika();
        this.opis = kupac.getOpis();
        this.blokiran = kupac.isBlokiran();
        this.uloga = kupac.getUloga();
        this.kupljeni_proizvodi = kupac.getProizvodi();
        this.recenzije_od_korisnika = kupac.getRecenzije();
        this.prosecna_ocena = kupac.getProsecna_ocena();
    }


    public KupacDto(String ime, String prezime, String korisnicko_ime, String mail, String br_telefona, String profilna_slika, LocalDate datum_rodjenja, String opis, Korisnik.Uloga uloga, boolean blokiran, Set<Proizvod> kupljeni_proizvodi, Set<Recenzija> recenzije_od_korisnika, double prosecna_ocena) {
        this.ime = ime;
        this.prezime = prezime;
        this.korisnicko_ime = korisnicko_ime;
        this.mail = mail;
        this.br_telefona = br_telefona;
        this.profilna_slika = profilna_slika;
        this.datum_rodjenja = datum_rodjenja;
        this.opis = opis;
        this.uloga = uloga;
        this.blokiran = blokiran;
        this.kupljeni_proizvodi = kupljeni_proizvodi;
        this.recenzije_od_korisnika = recenzije_od_korisnika;
        this.prosecna_ocena = prosecna_ocena;
    }

    public KupacDto(Long id, String ime, String prezime, String korisnicko_ime, String mail, String br_telefona, LocalDate datum_rodjenja, String profilna_slika, String opis, Korisnik.Uloga uloga, boolean blokiran, double prosecna_ocena) {
        this.id = id;
        this.ime = ime;
        this.prezime = prezime;
        this.korisnicko_ime = korisnicko_ime;
        this.mail = mail;
        this.br_telefona = br_telefona;
        this.datum_rodjenja = datum_rodjenja;
        this.profilna_slika = profilna_slika;
        this.opis = opis;
        this.uloga = uloga;
        this.blokiran = blokiran;
        this.prosecna_ocena = prosecna_ocena;
    }
}
