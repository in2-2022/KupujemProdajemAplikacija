package com.webshop.dto;

import com.webshop.model.Kategorija;
import com.webshop.model.Ponuda;
import com.webshop.model.Proizvod;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Set;

public class ProizvodDto {

    private String naziv;
    private String opis;
    private Kategorija kategorija;
    private double cena;
    private String slika;

    @Enumerated(EnumType.STRING)
    private Proizvod.TipProdaje tipProdaje;
    private LocalDate datum_objavljivanja;
    private boolean prodat;
    private Set<Ponuda> ponude=new HashSet<>();


    public ProizvodDto() {}

    public LocalDate getDatum_objavljivanja() {
        return datum_objavljivanja;
    }

    public boolean isProdat() {
        return prodat;
    }

    public void setProdat(boolean prodat) {
        this.prodat = prodat;
    }

    public void setDatum_objavljivanja(LocalDate datum_objavljivanja) {
        this.datum_objavljivanja = datum_objavljivanja;
    }

    public void setCena(double cena) {
        this.cena = cena;}
    public ProizvodDto(Proizvod proizvod) {
        this.naziv = proizvod.getNaziv();
        this.opis = proizvod.getOpis();
        this.slika = proizvod.getSlika();
        this.cena = proizvod.getCena();
        this.kategorija = proizvod.getKategorija();
        this.tipProdaje = proizvod.getTipProdaje();
    }

    public ProizvodDto(String naziv, String opis, Kategorija kategorija, double cena, String slikaUrl, Proizvod.TipProdaje tipProdaje,
                       LocalDate datum_objavljivanja, boolean prodat) {
        this.naziv = naziv;
        this.opis = opis;
        this.kategorija = kategorija;
        this.cena = cena;
        slika = slikaUrl;
        this.tipProdaje = tipProdaje;
        this.datum_objavljivanja = datum_objavljivanja;
        this.prodat = prodat;
    }

    //konstruktor sa svim poljima
    public ProizvodDto(String naziv,String opis, Kategorija kategorija, double cena, String slikaUrl, Proizvod.TipProdaje tipProdaje) {
        this.naziv = naziv;
       // this.id = id;
        this.opis = opis;
        this.kategorija = kategorija;
        this.cena = cena;
        slika = slikaUrl;
        this.tipProdaje = tipProdaje;
    }

    public String getSlikaUrl() {
        return slika;
    }

   /* public Long getId() {
        return id;
    }*/

    public String getNaziv() {
        return naziv;
    }

    public String getOpis() {
        return opis;
    }

    public Kategorija getKategorija() {
        return kategorija;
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
        this.kategorija = kategorija;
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
        this.tipProdaje = tipProdaje;
    public boolean isProdat() {
        return prodat;
    }
}
