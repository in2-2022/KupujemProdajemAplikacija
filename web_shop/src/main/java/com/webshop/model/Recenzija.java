package com.webshop.model;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import org.springframework.cglib.core.Local;

@Entity
@Table(name = "recenzija")
public class Recenzija implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column
     private long id;

    @Column
    private double ocena;

    @Column
    private String komentar;

    @Column
    private LocalDate datum_recenzije;

    //jedan korisnik je ostavio vise recenzija
    @ManyToOne(cascade = CascadeType.ALL)
    @JsonIgnore
    @JoinColumn(name = "korisnik_id", referencedColumnName = "id")
    protected Korisnik korisnik;

    /*
      Druga strana bidirekcione veze 1:n
   */
    @ManyToOne(fetch = FetchType.EAGER,cascade = CascadeType.ALL) //, cascade = CascadeType.ALL
    @JsonIgnore
    private Prodavac prodavac;

    /*
   Druga strana bidirekcione veze 1:n
*/
    @ManyToOne(fetch = FetchType.EAGER,cascade = CascadeType.ALL)  //cascade = CascadeType.ALL
    @JsonIgnore
    private Kupac kupac;

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    public Kupac getKupac() {
        return kupac;
    }
    public void setProdavac(Prodavac prodavac) {
        this.prodavac = prodavac;
    }

    public void setKupac(Kupac kupac) {
        this.kupac = kupac;
    }

    public Prodavac getProdavac() {
        return prodavac;
    }

    public Recenzija(long id, double ocena, String komentar, LocalDate datum_recenzije, Korisnik korisnik) {
        this.id = id;
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
        this.korisnik = korisnik;
    }

    public Recenzija(double ocena, String komentar, LocalDate datum_recenzije) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
    }

    public Recenzija() {}

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public double getOcena() {
        return ocena;
    }

    public void setOcena(double ocena) {
        this.ocena = ocena;
    }

    public String getKomentar() {
        return komentar;
    }

    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }

    public LocalDate getDatumRecenzije() {
        return datum_recenzije;
    }

    public void setDatumRecenzije(LocalDate datum_recenzije) {
        this.datum_recenzije = datum_recenzije;
    }
}
