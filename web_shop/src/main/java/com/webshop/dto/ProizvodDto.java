package com.webshop.dto;

import com.webshop.model.Kategorija;
import com.webshop.model.Ponuda;
import com.webshop.model.Proizvod;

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
   // private Long kategorijaId;
    private Proizvod.TipProdaje tipProdaje;
    private LocalDate datum_objavljivanja;
    private boolean prodat;
   /* private  Long prodavacId;
    private Long kupacId;
    private boolean recenzija_kupac;
    private boolean recenzija_prodat;   */
    private Set<Ponuda> ponude=new HashSet<>();


 /*   public Long getKategorijaId() {
        return kategorijaId;
    }

    public Long getProdavacId() {
        return prodavacId;
    }

    public Long getKupacId() {
        return kupacId;
    }

    public boolean isRecenzija_kupac() {
        return recenzija_kupac;
    }

    public boolean isRecenzija_prodat() {
        return recenzija_prodat;
    }    */

    public ProizvodDto() {}

    public ProizvodDto(Proizvod proizvod) {
        this.naziv = proizvod.getNaziv();
        this.opis = proizvod.getOpis();
        this.slika = proizvod.getSlika();
        this.cena = proizvod.getCena();
        this.kategorija = proizvod.getKategorija();
        this.tipProdaje = proizvod.getTipProdaje();
        this.datum_objavljivanja=proizvod.getDatum_objavljivanja();
        this.prodat = proizvod.isProdat();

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

    public LocalDate getDatum_objavljivanja() {
        return datum_objavljivanja;
    }

    public boolean isProdat() {
        return prodat;
    }
}
