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

    private  Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    // @JsonIgnore
    private Long korisnik_koji_je_dao_recenzijuId;
   // @JsonIgnore
    private Long korisnik_kome_je_data_recenzijaId;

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
        this.datum_recenzije=recenzija.getDatumRecenzije();
    }

    public RecenzijaDto(double ocena, String komentar, LocalDate datum_recenzije, Long korisnik_koji_je_dao_recenzijuId, Long korisnik_kome_je_data_recenzijaId) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
        this.korisnik_koji_je_dao_recenzijuId = korisnik_koji_je_dao_recenzijuId;
        this.korisnik_kome_je_data_recenzijaId = korisnik_kome_je_data_recenzijaId;
    }

    public RecenzijaDto(Long id, double ocena, String komentar, LocalDate datum_recenzije, Long korisnik_koji_je_dao_recenzijuId, Long korisnik_kome_je_data_recenzijaId) {
        this.id = id;
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
        this.korisnik_koji_je_dao_recenzijuId = korisnik_koji_je_dao_recenzijuId;
        this.korisnik_kome_je_data_recenzijaId = korisnik_kome_je_data_recenzijaId;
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

    public RecenzijaDto(double ocena, String komentar, LocalDate datum_recenzije, Long korisnik_koji_je_dao_recenzijuId) {
        this.ocena = ocena;
        this.komentar = komentar;
        this.datum_recenzije = datum_recenzije;
        this.korisnik_koji_je_dao_recenzijuId = korisnik_koji_je_dao_recenzijuId;
    }

    public void setOcena(double ocena) {
        this.ocena = ocena;
    }

    public void setKomentar(String komentar) {
        this.komentar = komentar;
    }

    public void setDatum_recenzije(LocalDate datum_recenzije) {
        this.datum_recenzije = datum_recenzije;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    public void setKorisnik_koji_je_dao_recenzijuId(Long korisnik_koji_je_dao_recenzijuId) {
        this.korisnik_koji_je_dao_recenzijuId = korisnik_koji_je_dao_recenzijuId;
    }

    public void setKorisnik_kome_je_data_recenzijaId(Long korisnik_kome_je_data_recenzijaId) {
        this.korisnik_kome_je_data_recenzijaId = korisnik_kome_je_data_recenzijaId;
    }
}
