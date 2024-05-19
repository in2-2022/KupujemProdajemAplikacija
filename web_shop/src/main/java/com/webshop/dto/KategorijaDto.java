package com.webshop.dto;

import com.webshop.model.Kategorija;

public class KategorijaDto {

    private String naziv;

    public KategorijaDto() {}

    public KategorijaDto(Kategorija kategorija) {
        this.naziv = kategorija.getNaziv();
    }

    public String getNaziv() {
        return naziv;
    }

    public KategorijaDto(String naziv) {
        this.naziv = naziv;
    }
}
