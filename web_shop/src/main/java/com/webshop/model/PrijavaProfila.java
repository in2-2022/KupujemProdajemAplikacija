package com.webshop.model;

import jakarta.persistence.*;

import java.io.Serializable;
import java.time.LocalDate;

@Entity
@Table(name = "prijava_profila")
public class PrijavaProfila implements Serializable {

    public enum Status {PODNETA, ODBIJENA, PRIHVACENA}

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column
    private String razlog_prijave;

    @Column
    protected LocalDate datum_podnosenja_prijave;

    //korisnik koji je podneo prijavu
    //jedan korisnik moze podneti vise prijava
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "novi_korisnik_id", referencedColumnName = "id")
    private Korisnik novi_korisnik;

    //ovde treba many to one
    //korisnik na koga se odnosi prijava
    @ManyToOne(fetch = FetchType.EAGER, cascade = CascadeType.ALL)
    @JoinColumn(name = "korisnik_id", referencedColumnName = "id")
    private Korisnik korisnik;

    //svugde da izbrišemo inicijalizaciju =new Proizvod()...     URAĐENO

    //svuda gde je one to many stavljati mapped by               URAĐENO
    //izbrisati tabelu prodavac_proizvodi na prodaju             URAĐENO
    //u prodavcu referencirati na proizvode, i za kupca isto     URAĐENO
    //da u tabeli ponuda bude proizvod koji je na ponudi -> bez tabele ponuda_proizvod  URAĐENO

    @Enumerated(EnumType.STRING)
    @Column
    protected Status status;

    public PrijavaProfila() {
    }

    public PrijavaProfila(Long id, String razlog_prijave, LocalDate datum_podnosenja_prijave, Korisnik korisnik, Korisnik korisnik1, Status status) {
        this.id = id;
        this.razlog_prijave = razlog_prijave;
        this.datum_podnosenja_prijave = datum_podnosenja_prijave;
        this.korisnik = korisnik;
        this.korisnik = korisnik1;
        this.status = status;
    }

    public Long getId() {
        return id;
    }

    public String getRazlog_prijave() {
        return razlog_prijave;
    }

    public LocalDate getDatum_podnosenja_prijave() {
        return datum_podnosenja_prijave;
    }

    public Korisnik getKorisnik() {
        return korisnik;
    }

    public Status getStatus() {
        return status;
    }


    public void setId(Long id) {
        this.id = id;
    }

    public void setRazlog_prijave(String razlog_prijave) {
        this.razlog_prijave = razlog_prijave;
    }

    public void setDatum_podnosenja_prijave(LocalDate datum_podnosenja_prijave) {
        this.datum_podnosenja_prijave = datum_podnosenja_prijave;
    }

    public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }

    public void setStatus(Status status) {
        this.status = status;
    }
}
