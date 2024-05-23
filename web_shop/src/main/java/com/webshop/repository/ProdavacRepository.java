package com.webshop.repository;

import com.webshop.model.Korisnik;
import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

import java.util.Optional;

@Repository
public interface ProdavacRepository extends JpaRepository<Prodavac, Long> {

    public Prodavac getById(long id);
    List<Prodavac> findAll();
    List<Prodavac> findByImeAndPrezime(String ime, String prezime);

    public Prodavac findByKorisnickoIme(String korisnickoIme);

    public Prodavac save(Prodavac prodavac);

}
