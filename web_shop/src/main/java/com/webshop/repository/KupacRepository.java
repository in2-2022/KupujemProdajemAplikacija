package com.webshop.repository;

import com.webshop.model.Kupac;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface KupacRepository extends JpaRepository<Kupac, Long> {


    public Kupac findByKorisnickoIme(String korisnickoIme);
    // public Prodavac findByEmail(String mail);
    public Kupac save(Kupac prodavac);
    public Kupac getById(long id);
    List<Kupac> findAll();
    List<Kupac> findByImeAndPrezime(String ime, String prezime);

    public Optional<Kupac> findById(Long id);
}
