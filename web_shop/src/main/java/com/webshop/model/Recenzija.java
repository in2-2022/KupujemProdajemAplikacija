package com.webshop.model;

import java.io.Serializable;
import java.util.Date;

import jakarta.persistence.*;

@Entity
@Table(name = "recenzija")
public class Recenzija implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
     private long id;

    @Column
    private double ocena;

    @Column
    private String komentar;

    @Column
    private Date datum_recenzije;

    //jedan korisnik je ostavio jednu recenziju za proizvod?
 /*   @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "korisnikId", referencedColumnName = "id")
    protected Korisnik korisnik;  */


/*   public Recenzija(long id, double ocena, String komentar, Date datum_recenzije, Korisnik korisnik) {
        this.id = id;
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
        this.korisnik = korisnik;
    }   */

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

    public Date getDatum_recenzije() {
        return datum_recenzije;
    }

    public void setDatum_recenzije(Date datum_recenzije) {
        this.datum_recenzije = datum_recenzije;
    }
}
