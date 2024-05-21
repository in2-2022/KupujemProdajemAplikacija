package com.webshop.model;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
    @ManyToOne
    @JoinColumn(name = "podnosi_id", referencedColumnName = "id")
    private Korisnik korisnik_koji_podnosi_prijavu;


    //korisnik na koga se odnosi prijava
    @ManyToOne
    @JoinColumn(name = "prijavljeni_id", referencedColumnName = "id")
    private Korisnik prijavljeni_korisnik;


    @Enumerated(EnumType.STRING)
    @Column
    protected Status status;

    public PrijavaProfila() {
    }

  /*  public PrijavaProfila(Long id, String razlog_prijave, LocalDate datum_podnosenja_prijave, Korisnik korisnik, Korisnik korisnik1, Status status) {
        this.id = id;
        this.razlog_prijave = razlog_prijave;
        this.datum_podnosenja_prijave = datum_podnosenja_prijave;
        this.korisnik = korisnik;
        this.korisnik = korisnik1;
        this.status = status;
    }  */

    public Long getId() {
        return id;
    }

    public String getRazlog_prijave() {
        return razlog_prijave;
    }

    public LocalDate getDatum_podnosenja_prijave() {
        return datum_podnosenja_prijave;
    }

  /*  public Korisnik getKorisnik() {
        return korisnik;
    }  */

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

  /*  public void setKorisnik(Korisnik korisnik) {
        this.korisnik = korisnik;
    }   */

    public void setStatus(Status status) {
        this.status = status;
    }

  /*  public Korisnik getNovi_korisnik() {
        return korisnik_koji_podnosi_prijavu;
    }   */

    public Korisnik getKorisnik_koji_podnosi_prijavu() {
        return korisnik_koji_podnosi_prijavu;
    }

    public Korisnik getPrijavljeni_korisnik() {
        return prijavljeni_korisnik;
    }

    public PrijavaProfila(String razlog_prijave) {
        this.razlog_prijave = razlog_prijave;
    }

    public PrijavaProfila(Long id, String razlog_prijave, LocalDate datum_podnosenja_prijave, Korisnik korisnik_koji_podnosi_prijavu, Korisnik prijavljeni_korisnik, Status status) {
        this.id = id;
        this.razlog_prijave = razlog_prijave;
        this.datum_podnosenja_prijave = datum_podnosenja_prijave;
        this.korisnik_koji_podnosi_prijavu = korisnik_koji_podnosi_prijavu;
        this.prijavljeni_korisnik = prijavljeni_korisnik;
        this.status = status;
    }

    public PrijavaProfila(String razlog_prijave, LocalDate datum_podnosenja_prijave, Korisnik korisnik_koji_podnosi_prijavu, Korisnik prijavljeni_korisnik, Status status) {
        this.razlog_prijave = razlog_prijave;
        this.datum_podnosenja_prijave = datum_podnosenja_prijave;
        this.korisnik_koji_podnosi_prijavu = korisnik_koji_podnosi_prijavu;
        this.prijavljeni_korisnik = prijavljeni_korisnik;
        this.status = status;
    }

    public void setKorisnik_koji_podnosi_prijavu(Korisnik korisnik_koji_podnosi_prijavu) {
        this.korisnik_koji_podnosi_prijavu = korisnik_koji_podnosi_prijavu;
    }

    public void setPrijavljeni_korisnik(Korisnik prijavljeni_korisnik) {
        this.prijavljeni_korisnik = prijavljeni_korisnik;
    }

}
