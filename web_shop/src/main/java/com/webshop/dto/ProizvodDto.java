package com.webshop.dto;

import com.webshop.model.Kategorija;
import com.webshop.model.Proizvod;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;

public class ProizvodDto {

    //public enum  TipProdaje {FIKSNA_CENA, AUKCIJA}

   // private Long id;
    private String naziv;
    private String opis;
    private Kategorija kategorija;
    private double cena;
    private String SlikaUrl;

    @Enumerated(EnumType.STRING)
    private Proizvod.TipProdaje tipProdaje;


    public ProizvodDto() {}

    //konstruktor sa svim poljima
    public ProizvodDto(String naziv,String opis, Kategorija kategorija, double cena, String slikaUrl, Proizvod.TipProdaje tipProdaje) {
        this.naziv = naziv;
       // this.id = id;
        this.opis = opis;
        this.kategorija = kategorija;
        this.cena = cena;
        SlikaUrl = slikaUrl;
        this.tipProdaje = tipProdaje;
    }

    public String getSlikaUrl() {
        return SlikaUrl;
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

    public Proizvod.TipProdaje getTipProdaje() {
        return tipProdaje;
    }

    public void setKategorija(Kategorija kategorija) {
        this.kategorija = kategorija;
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

    public void setSlikaUrl(String slikaUrl) {
        SlikaUrl = slikaUrl;
    }

    public void setTipProdaje(Proizvod.TipProdaje tipProdaje) {
        this.tipProdaje = tipProdaje;
    }
}
