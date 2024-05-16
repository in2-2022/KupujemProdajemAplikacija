package com.webshop.repository;

import com.webshop.model.Korisnik;
import com.webshop.model.Prodavac;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProdavacRepository extends JpaRepository<Prodavac, Long> {

    public Prodavac findByKorisnickoIme(String korisnickoIme);
    Prodavac findByEmail(String email);
    Prodavac save(Prodavac prodavac);
    Prodavac getById(long id);
    List<Prodavac> findAll();
    List<Prodavac> findByImeAndPrezime(String ime, String prezime);
}
