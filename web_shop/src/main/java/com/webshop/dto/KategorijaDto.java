package com.webshop.dto;

import com.webshop.model.Proizvod;
import jakarta.persistence.Column;

import java.util.List;

public class KategorijaDto {

    private long id;
    private String naziv;
    private List<Proizvod> proizvodi;


    public KategorijaDto() {
    }

    public KategorijaDto(long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }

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
