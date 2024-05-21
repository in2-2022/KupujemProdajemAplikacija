package com.webshop.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.model.Recenzija;

import java.util.Date;

public class RecenzijaDto {

    private double ocena;
    private String komentar;
    private Date datum_recenzije;

    @JsonIgnore
    private Korisnik korisnik;



    public double getOcena() {
        return ocena;
    }
    public String getKomentar() {
        return komentar;
    }
    public Date getDatum_recenzije() {
        return datum_recenzije;
    }
    public Korisnik getKorisnik() {
        return korisnik;
    }


    public RecenzijaDto(){}
    public  RecenzijaDto(Recenzija recenzija){
        this.ocena = recenzija.getOcena();
        this.komentar = recenzija.getKomentar();
        this.datum_recenzije=recenzija.getDatumRecenzije();
    }
    public RecenzijaDto(double ocena, String komentar, Date datum_recenzije) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
    }
    public RecenzijaDto(double ocena, String komentar, Date datum_recenzije, Korisnik korisnik) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
        this.korisnik = korisnik;
    }


}
