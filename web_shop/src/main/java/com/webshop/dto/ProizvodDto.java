package com.webshop.dto;

import com.webshop.model.Kategorija;
import com.webshop.model.Proizvod;

import java.net.URL;

public class ProizvodDto {

    private String naziv;
    private String opis;
    private URL slika;
    private double cena;
    private Kategorija kategorija;
    private Proizvod.TipProdaje tipProdaje;


    public ProizvodDto() {}

    public ProizvodDto(Proizvod proizvod) {
        this.naziv = proizvod.getNaziv();
        this.opis = proizvod.getOpis();
        this.slika = proizvod.getSlika();
        this.cena = proizvod.getCena();
        this.kategorija = proizvod.getKategorija();
        this.tipProdaje = proizvod.getTipProdaje();
    }

    public ProizvodDto(String naziv, String opis, URL slika, double cena, Kategorija kategorija, Proizvod.TipProdaje tipProdaje) {
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.cena = cena;
        this.kategorija = kategorija;
        this.tipProdaje = tipProdaje;
    }

    public String getNaziv() {
        return naziv;
    }

    public String getOpis() {
        return opis;
    }

    public URL getSlika() {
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
}
