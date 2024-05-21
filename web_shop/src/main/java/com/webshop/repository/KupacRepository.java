package com.webshop.repository;

import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.model.Recenzija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface KupacRepository extends JpaRepository<Kupac, Long> {

    public Optional<Kupac> findById(Long id);

    public Kupac findByKorisnickoIme(String korisnickoIme);

    public Kupac save(Kupac kupac);
}
