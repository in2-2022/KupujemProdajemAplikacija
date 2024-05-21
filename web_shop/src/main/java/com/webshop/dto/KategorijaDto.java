package com.webshop.dto;

import com.webshop.model.Kategorija;

public class KategorijaDto {

    private long id;
    private String naziv;

    public KategorijaDto() {}

    public KategorijaDto(Kategorija kategorija) {
        this.naziv = kategorija.getNaziv();
    }

    public String getNaziv() {
        return naziv;
    }

    public long getId() {
        return id;
    }

    public KategorijaDto(long id, String naziv) {
        this.id = id;
        this.naziv = naziv;
    }
}
