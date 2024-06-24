package com.webshop.dto;

import com.webshop.model.*;

import java.net.URL;
import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class ProizvodDto {

    private String naziv;
    private String opis;
    private String slika;
    private double cena;
    private Kategorija kategorija;
    private Proizvod.TipProdaje tipProdaje;
    private LocalDate datum_objavljivanja;
    private boolean prodat;
    private Set<Ponuda> ponude=new HashSet<>();

    private String kategorijaNaziv;
    private String kupacKorisnickoIme;
    private String prodavacKorisnickoIme;

    private Kupac kupac;
    private Prodavac prodavac;

    public Kupac getKupac() {
        return kupac;
    }

    public void setKupac(Kupac kupac) {
        this.kupac = kupac;
    }

    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
    }
    // private Long  kupacId;


    public Prodavac getProdavac() {
        return prodavac;
    }

    public String getProdavacKorisnickoIme() {
        return prodavacKorisnickoIme;
    }

    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

  /*  public Long getKupacId() {
        return kupacId;
    }

    public void setKupacId(Long kupacId) {
        this.kupacId = kupacId;
    }   */

    public ProizvodDto() {}


    public void setProdat(boolean prodat) {
        this.prodat = prodat;
    }

    public void setDatum_objavljivanja(LocalDate datum_objavljivanja) {
        this.datum_objavljivanja = datum_objavljivanja;
    }

    public void setCena(double cena) {
        this.cena = cena;}
    public ProizvodDto(Proizvod proizvod) {
        this.id = proizvod.getId();
        this.naziv = proizvod.getNaziv();
        this.opis = proizvod.getOpis();
        this.slika = proizvod.getSlika();
        this.cena = proizvod.getCena();
        this.kategorija = proizvod.getKategorija();
        this.tipProdaje = proizvod.getTipProdaje();
        this.datum_objavljivanja=proizvod.getDatum_objavljivanja();
        this.prodat = proizvod.isProdat();

    }




    public ProizvodDto(Long id, String naziv, String opis, Kategorija kategorija, double cena, String slika, Proizvod.TipProdaje tipProdaje) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
        this.kategorija = kategorija;
        this.cena = cena;
        this.slika = slika;
        this.tipProdaje = tipProdaje;
    }

    public ProizvodDto(String naziv, String opis, String slika, double cena, Kategorija kategorija, Proizvod.TipProdaje tipProdaje) {
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.cena = cena;
        this.kategorija = kategorija;
        this.tipProdaje = tipProdaje;
    }

    public ProizvodDto(String naziv, String opis, String slika, double cena, Kategorija kategorija, Proizvod.TipProdaje tipProdaje, LocalDate datum_objavljivanja, boolean prodat) {
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.cena = cena;
        this.kategorija = kategorija;
        this.tipProdaje = tipProdaje;
        this.datum_objavljivanja = datum_objavljivanja;
        this.prodat = prodat;
    }

    public ProizvodDto(String naziv, String opis, String slika, double cena, String kategorijaNaziv, Proizvod.TipProdaje tipProdaje, LocalDate datum_objavljivanja, boolean prodat, String kupacKorisnickoIme) {
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.cena = cena;
        this.kategorijaNaziv = kategorijaNaziv;
        this.tipProdaje = tipProdaje;
        this.datum_objavljivanja = datum_objavljivanja;
        this.prodat = prodat;
        this.kupacKorisnickoIme=kupacKorisnickoIme;
    }

    public ProizvodDto(String naziv, String opis, String slika, double cena, String kategorijaNaziv, Proizvod.TipProdaje tipProdaje, LocalDate datum_objavljivanja, boolean prodat, Kupac kupac) {
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.cena = cena;
        this.kategorijaNaziv = kategorijaNaziv;
        this.tipProdaje = tipProdaje;
        this.datum_objavljivanja = datum_objavljivanja;
        this.prodat = prodat;
        this.kupac=kupac;
    }



    public String getNaziv() {
        return naziv;
    }

    public String getOpis() {
        return opis;
    }

    public String getSlika() {
        return slika;
    }

    public double getCena() {
        return cena;
    }

    public Kategorija getKategorija() {
        return kategorija;
    }

    public Proizvod.TipProdaje getTipProdaje() {
        return tipProdaje;
    }

    public void setKategorija(Kategorija kategorija) {
        this.kategorija = kategorija;}
    public LocalDate getDatum_objavljivanja() {
        return datum_objavljivanja;
    }

    /*public void setId(Long id) {
        this.id = id;
    }*/

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public void setCena(Long cena) {
        this.cena = cena;
    }

    public void setSlikaUrl(String slika) {
        slika = slika;
    }

    public void setTipProdaje(Proizvod.TipProdaje tipProdaje) {
        this.tipProdaje = tipProdaje;}
    public boolean isProdat() {
        return prodat;
    }

    public void setSlika(String slika) {
        this.slika = slika;
    }

    public void setKategorijaNaziv(String kategorijaNaziv) {
        this.kategorijaNaziv = kategorijaNaziv;
    }

    public void setKupacKorisnickoIme(String kupacKorisnickoIme) {
        this.kupacKorisnickoIme = kupacKorisnickoIme;
    }

    public void setProdavacKorisnickoIme(String prodavacKorisnickoIme) {
        this.prodavacKorisnickoIme = prodavacKorisnickoIme;
    }
}
