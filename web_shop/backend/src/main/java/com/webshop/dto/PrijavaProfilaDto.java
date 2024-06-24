package com.webshop.dto;

import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.PrijavaProfila;
import com.webshop.model.Prodavac;

import java.time.LocalDate;

public class PrijavaProfilaDto {

    private String razlog_prijave;
    private LocalDate datum_podnosenja_prijave;
   // private Korisnik korisnik_koji_je_podneo;
   // private Korisnik prijavljeniKorisnik;
    private Long korisnik_koji_je_podneoId;
    private Long prijavljeniKorisnikId;
    private PrijavaProfila.Status status_prijave;

    private Long id;

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public PrijavaProfilaDto() {}

    public String getRazlog_prijave() {
        return razlog_prijave;
    }

    public LocalDate getDatum_podnosenja_prijave() {
        return datum_podnosenja_prijave;
    }

    public Long getKorisnik_koji_je_podneoId() {
        return korisnik_koji_je_podneoId;
    }

    public Long getPrijavljeniKorisnikId() {
        return prijavljeniKorisnikId;
    }

    /*  public Korisnik getKorisnik_koji_je_podneo() {
        return korisnik_koji_je_podneo;
    }  */

    public PrijavaProfila.Status getStatus_prijave() {
        return status_prijave;
    }

 /*   public Korisnik getPrijavljeniKorisnik() {
        return prijavljeniKorisnik;
    }   */

    public PrijavaProfilaDto(String razlog_prijave, LocalDate datum_podnosenja_prijave, Long korisnik_koji_je_podneoId, Long prijavljeniKorisnikId, PrijavaProfila.Status status_prijave) {
        this.razlog_prijave = razlog_prijave;
        this.datum_podnosenja_prijave = datum_podnosenja_prijave;
        this.korisnik_koji_je_podneoId = korisnik_koji_je_podneoId;
        this.prijavljeniKorisnikId = prijavljeniKorisnikId;
        this.status_prijave = status_prijave;
    }

    public PrijavaProfilaDto(Long id, String razlog_prijave, LocalDate datum_podnosenja_prijave, Long korisnik_koji_je_podneoId, Long prijavljeniKorisnikId, PrijavaProfila.Status status_prijave) {
        this.id = id;
        this.razlog_prijave = razlog_prijave;
        this.datum_podnosenja_prijave = datum_podnosenja_prijave;
        this.korisnik_koji_je_podneoId = korisnik_koji_je_podneoId;
        this.prijavljeniKorisnikId = prijavljeniKorisnikId;
        this.status_prijave = status_prijave;
    }

  /*  public PrijavaProfilaDto(PrijavaProfila prijavaProfila) {
        this.razlog_prijave=prijavaProfila.getRazlog_prijave();
        this.datum_podnosenja_prijave=prijavaProfila.getDatum_podnosenja_prijave();
        this.korisnik_koji_je_podneoId=prijavaProfila.getKorisnik_koji_podnosi_prijavu().getId();
        this.prijavljeniKorisnikId=prijavaProfila.getPrijavljeni_korisnik().getId();
        this.status_prijave=prijavaProfila.getStatus();
    }  */

    public PrijavaProfilaDto(String razlog_prijave) {
        this.razlog_prijave = razlog_prijave;
    }

    public  PrijavaProfilaDto(PrijavaProfila pr){
        this.razlog_prijave=pr.getRazlog_prijave();
        this.datum_podnosenja_prijave=pr.getDatum_podnosenja_prijave();
        this.korisnik_koji_je_podneoId=pr.getKorisnik_koji_podnosi_prijavu().getId();
        this.prijavljeniKorisnikId=pr.getPrijavljeni_korisnik().getId();
        this.status_prijave=pr.getStatus();
    }


}