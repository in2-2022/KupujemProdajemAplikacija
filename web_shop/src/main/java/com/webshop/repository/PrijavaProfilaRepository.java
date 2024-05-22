package com.webshop.repository;

import com.webshop.model.Korisnik;
import com.webshop.model.PrijavaProfila;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface PrijavaProfilaRepository extends JpaRepository<PrijavaProfila, Long> {

    public List<PrijavaProfila> findAll();

    public PrijavaProfila save(PrijavaProfila prijavaProfila);

    public PrijavaProfila getById(Long id);

    public Optional<PrijavaProfila> findById(Long id);

    //  PrijavaProfila findByPrijavljeniKorisnik(Korisnik korisnik);

    // PrijavaProfila findByKorisnik(Korisnik korisnik);


}