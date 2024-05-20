package com.webshop.dto;

import com.webshop.model.Korisnik;
import com.webshop.model.PrijavaProfila;

import java.time.LocalDate;

public class PrijavaProfilaDto {

    private String razlog_prijave;
    private LocalDate datum_podnosenja_prijave;
    private Korisnik korisnik_koji_je_podneo;
    private Korisnik prijavljeniKorisnik;
    private PrijavaProfila.Status status_prijave;

    public PrijavaProfilaDto() {}

    public String getRazlog_prijave() {
        return razlog_prijave;
    }

    public LocalDate getDatum_podnosenja_prijave() {
        return datum_podnosenja_prijave;
    }

    public Korisnik getKorisnik_koji_je_podneo() {
        return korisnik_koji_je_podneo;
    }

    public PrijavaProfila.Status getStatus_prijave() {
        return status_prijave;
    }

    public Korisnik getPrijavljeniKorisnik() {
        return prijavljeniKorisnik;
    }

    public PrijavaProfilaDto(String razlog_prijave, LocalDate datum_podnosenja_prijave, Korisnik korisnik_koji_je_podneo, Korisnik prijavljeniKorisnik, PrijavaProfila.Status status_prijave) {
        this.razlog_prijave = razlog_prijave;
        this.datum_podnosenja_prijave = datum_podnosenja_prijave;
        this.korisnik_koji_je_podneo = korisnik_koji_je_podneo;
        this.prijavljeniKorisnik = prijavljeniKorisnik;
        this.status_prijave = status_prijave;
    }

    public PrijavaProfilaDto(PrijavaProfila prijavaProfila) {
        this.razlog_prijave=prijavaProfila.getRazlog_prijave();
        this.datum_podnosenja_prijave=prijavaProfila.getDatum_podnosenja_prijave();
        this.korisnik_koji_je_podneo=prijavaProfila.getNovi_korisnik();
        this.prijavljeniKorisnik=prijavaProfila.getKorisnik();
        this.status_prijave=prijavaProfila.getStatus();
    }

    public PrijavaProfilaDto(String razlog_prijave) {
        this.razlog_prijave = razlog_prijave;
    }
}
