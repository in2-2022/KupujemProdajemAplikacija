package com.webshop.dto;

import com.webshop.model.Proizvod;
import jakarta.persistence.Column;

import java.util.List;
import com.webshop.model.Kategorija;

public class KategorijaDto {

    private long id;
    private String naziv;
    //private List<Proizvod> proizvodi;

    public KategorijaDto() {}

    public KategorijaDto(Kategorija kategorija) {
        this.naziv = kategorija.getNaziv();
    }

    /*public List<Proizvod> getProizvodi() {
        return proizvodi;
    }*/

    public KategorijaDto(long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

    /*public KategorijaDto(long id, String naziv, List<Proizvod> proizvodi) {
        this.id = id;
        this.naziv = naziv;
        this.proizvodi = proizvodi;
    }*/

    public void setId(long id) {
        this.id = id;
    }

    public void setNaziv(String naziv) {
        this.naziv = naziv;
    }

    public long getId() {
        return id;
    }

    public String getNaziv() {
        return naziv;
    }
}
