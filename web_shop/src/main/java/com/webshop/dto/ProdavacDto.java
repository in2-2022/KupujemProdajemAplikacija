package com.webshop.dto;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.webshop.model.Korisnik;
import com.webshop.model.Prodavac;
import com.webshop.model.Proizvod;
import com.webshop.model.Recenzija;
import java.net.URL;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;
public class ProdavacDto {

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
    private Set<Proizvod> proizvodi_na_prodaju = new HashSet<>();
    @JsonIgnore
    private Set<Recenzija> recenzije_od_korisnika = new HashSet<>();
    private double prosecna_ocena;

    @JsonIgnore
    private String lozinka;


    public ProdavacDto() {}
    public ProdavacDto(String prezime, String korisnicko_ime, String ime, String mail, String br_telefona, LocalDate datum_rodjenja,
                       String profilna_slika, String opis, boolean blokiran, Korisnik.Uloga uloga, Set<Proizvod> proizvodi_na_prodaju,
                       Set<Recenzija> recenzije_od_korisnika, double prosecna_ocena) {
        this.prezime = prezime;
        this.korisnicko_ime = korisnicko_ime;
        this.ime = ime;
        this.mail = mail;
        this.br_telefona = br_telefona;
        this.datum_rodjenja = datum_rodjenja;
        this.profilna_slika = profilna_slika;
        this.opis = opis;
        this.blokiran = blokiran;
        this.uloga = uloga;
        this.proizvodi_na_prodaju = proizvodi_na_prodaju;
        this.recenzije_od_korisnika = recenzije_od_korisnika;
        this.prosecna_ocena = prosecna_ocena;
    }

    public ProdavacDto(Long id, String ime, String prezime, String korisnicko_ime, String mail, String br_telefona, LocalDate datum_rodjenja,
                       String profilna_slika, String opis, Korisnik.Uloga uloga, boolean blokiran, double prosecna_ocena) {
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

    public ProdavacDto(Prodavac prodavac){
        this.ime = prodavac.getIme();
        this.prezime = prodavac.getPrezime();
        this.korisnicko_ime=prodavac.getKorisnickoIme();
        this.mail = prodavac.getMail();
        this.br_telefona=prodavac.getBroj_telefona();
        this.datum_rodjenja=prodavac.getDatum_rodjenja();
        this.profilna_slika=prodavac.getProfilna_slika();
        this.opis=prodavac.getOpis();
        this.blokiran=prodavac.isBlokiran();
        this.uloga=prodavac.getUloga();
        this.proizvodi_na_prodaju=prodavac.getProizvodi();
        this.recenzije_od_korisnika=prodavac.getRecenzije();
        this.prosecna_ocena=prodavac.getProsecna_ocena();
    }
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
    public Set<Proizvod> getProizvodi_na_prodaju() {
        return proizvodi_na_prodaju;
    }
    public Set<Recenzija> getRecenzije_od_korisnika() {
        return recenzije_od_korisnika;
    }
    public double getProsecna_ocena() {
        return prosecna_ocena;
    }
    public String getLozinka() {
        return lozinka;
    }
    public Long getId() {
        return id;
    }
}