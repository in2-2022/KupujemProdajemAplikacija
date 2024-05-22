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
    private Long korisnik_koji_je_dao_recenzijuId;
    private Long korisnik_kome_je_data_recenzijaId;

    public RecenzijaDto(double ocena, String komentar, Date datum_recenzije, Long korisnik_koji_je_dao_recenzijuId) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
        this.korisnik_koji_je_dao_recenzijuId = korisnik_koji_je_dao_recenzijuId;
    }

    public RecenzijaDto(Date datum_recenzije, double ocena, String komentar, Long korisnik_koji_je_dao_recenzijuId, Long korisnik_kome_je_data_recenzijaId) {
        this.datum_recenzije = datum_recenzije;
        this.ocena = ocena;
        this.komentar = komentar;
        this.korisnik_koji_je_dao_recenzijuId = korisnik_koji_je_dao_recenzijuId;
        this.korisnik_kome_je_data_recenzijaId = korisnik_kome_je_data_recenzijaId;
    }

    public Long getKorisnik_koji_je_dao_recenzijuId() {
        return korisnik_koji_je_dao_recenzijuId;
    }

    public Long getKorisnik_kome_je_data_recenzijaId() {
        return korisnik_kome_je_data_recenzijaId;
    }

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
        this.datum_recenzije=recenzija.getDatum_recenzije();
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
