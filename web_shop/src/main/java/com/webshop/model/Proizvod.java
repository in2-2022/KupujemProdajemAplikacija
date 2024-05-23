package com.webshop.model;

import java.io.Serializable;
import java.net.URL;
import java.time.LocalDate;

import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;


@Entity
@Table(name="proizvod")
public class Proizvod implements Serializable {

    public enum  TipProdaje {FIKSNA_CENA, AUKCIJA}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
    private long id;

    @Column
    private String naziv;

    @Column
    private String opis;

    @Column
    private String slika;

    //jedna kategorija ima vise proizvoda
    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "kategorija_id", referencedColumnName = "id")
    private Kategorija kategorija=new Kategorija();  //bez inicijalizacije

    @Column
    private double cena;

    @Enumerated(EnumType.STRING)
    @Column
    private TipProdaje tipProdaje;

    @Column
    private LocalDate datum_objavljivanja;

    //jedan proizvod moze da ima vise ponuda
    //drugi deo bidirekcione veze
    @OneToMany(mappedBy = "proizvod", fetch = FetchType.EAGER, cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Ponuda> ponude;  //bez inicijalizacije

    @ManyToOne(fetch = FetchType.EAGER)  //jedan prodavac prodaje vise proizvoda
    @JoinColumn(name = "prodavac_id", referencedColumnName = "id")
    protected Prodavac prodavac;

    @ManyToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "kupac_id", referencedColumnName = "id")
    protected Kupac kupac;

    @Column
    private boolean recenzija_kupac;

    @Column
    private boolean recenzija_prodavac;

    @Column
    private boolean prodat;

   public Proizvod(long id, String naziv, String opis, String slika, double cena, TipProdaje tip_prodaje, LocalDate datum_objavljivanja,
                   Prodavac prodavac, boolean prodat) {
    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
    }

    public void setKupac(Kupac kupac) {
        this.kupac = kupac;
    }

    public Prodavac getProdavac() {
        return prodavac;
    }

    public Proizvod(String naziv, String opis, String slika, Kategorija kategorija, double cena, TipProdaje tip_prodaje, LocalDate datum_objavljivanja, Prodavac prodavac, Kupac kupac, boolean recenzija_kupac, boolean recenzija_prodavac, boolean prodat) {
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.kategorija = kategorija;
        this.cena = cena;
        this.tip_prodaje = tip_prodaje;
        this.datum_objavljivanja = datum_objavljivanja;
        this.prodavac = prodavac;
        this.kupac = kupac;
        this.recenzija_kupac = recenzija_kupac;
        this.recenzija_prodavac = recenzija_prodavac;
        this.prodat = prodat;
    }

    public Proizvod(long id, String naziv, String opis, String slika, double cena, TipProdaje tip_prodaje, LocalDate datum_objavljivanja, Prodavac prodavac, boolean prodat) {
        this.id = id;
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.cena = cena;
        this.tipProdaje = tip_prodaje;
        this.datum_objavljivanja = datum_objavljivanja;
        this.prodavac = prodavac;
        this.prodat = prodat;
    }

    public Proizvod(String naziv, String opis, String slika, double cena, Kategorija kategorija, TipProdaje tip_prodaje) {
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.cena = cena;
        this.kategorija = kategorija;
        this.tipProdaje = tip_prodaje;
    }

    public Kupac getKupac() {
        return kupac;
    }

    public Prodavac getProdavac() {
        return prodavac;
    }


    public void setKupac(Kupac kupac) {
        this.kupac = kupac;
    }

    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
    }

    public Proizvod(String naziv, String opis, String slika, double cena, TipProdaje tip_prodaje, LocalDate datum_objavljivanja) {
        this.naziv = naziv;
        this.opis = opis;
        this.slika = slika;
        this.cena = cena;
        this.tip_prodaje = tip_prodaje;
        this.datum_objavljivanja=datum_objavljivanja;
    }

    public Proizvod() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public String getOpis() {
        return opis;
    }

    public void setOpis(String opis) {
        this.opis = opis;
    }

    public String getSlika() {
        return slika;
    }

    public void setSlika(String slika) {
        this.slika = slika;
    }

    public Kategorija getKategorija() {
        return kategorija;
    }

    public void setKategorija(Kategorija kategorija) {
        this.kategorija = kategorija;
    }

    public double getCena() {
        return cena;
    }

    public void setCena(double cena) {
        this.cena = cena;
    }

    public TipProdaje getTipProdaje() {
        return tipProdaje;
    }

    public void setTip_prodaje(TipProdaje tip_prodaje) {
        this.tipProdaje = tip_prodaje;
    }

    public LocalDate getDatum_objavljivanja() {
        return datum_objavljivanja;
    }

    public void setDatum_objavljivanja(LocalDate datum_objavljivanja) {
        this.datum_objavljivanja = datum_objavljivanja;
    }

    public boolean isRecenzija_kupac() {
        return recenzija_kupac;
    }

    public void setRecenzija_kupac(boolean recenzija_kupac) {
        this.recenzija_kupac = recenzija_kupac;
    }

    public boolean isRecenzija_prodavac() {
        return recenzija_prodavac;
    }

    public void setRecenzija_prodavac(boolean recenzija_prodavac) {
        this.recenzija_prodavac = recenzija_prodavac;
    }

    public boolean isProdat() {
        return prodat;
    }

    public void setProdat(boolean prodat) {
        this.prodat = prodat;
    }

    public Set<Ponuda> getPonude() {
        return ponude;
    }

    public Kupac getKupac() {
        return kupac;
    }
}
