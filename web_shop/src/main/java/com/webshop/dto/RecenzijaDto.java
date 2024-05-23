package com.webshop.dto;

import com.fasterxml.jackson.annotation.JsonIgnore;
import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.model.Recenzija;

import java.time.LocalDate;
import java.util.Date;

public class RecenzijaDto {

    private double ocena;
    private String komentar;
    private LocalDate datum_recenzije;

    @JsonIgnore
    private Korisnik korisnik;

    private Long korisnik_koji_je_dao_recenzijuId;
    private Long korisnik_kome_je_data_recenzijaId;

    public double getOcena() {
        return ocena;
    }

    public String getKomentar() {
        return komentar;
    }
    public LocalDate getDatum_recenzije() {
        return datum_recenzije;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public RecenzijaDto(){}

    public  RecenzijaDto(Recenzija recenzija){
        this.ocena = recenzija.getOcena();
        this.komentar = recenzija.getKomentar();
        this.datum_recenzije=recenzija.getDatum_recenzije();
    }
    public RecenzijaDto(double ocena, String komentar, LocalDate datum_recenzije) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
    }

    public RecenzijaDto(double ocena, String komentar, LocalDate datum_recenzije, Korisnik korisnik) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
        this.korisnik = korisnik;
    }
}
