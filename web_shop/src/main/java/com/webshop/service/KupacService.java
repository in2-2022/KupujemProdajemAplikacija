package com.webshop.service;

import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.model.Recenzija;
import com.webshop.repository.KupacRepository;
import com.webshop.repository.ProdavacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
public class KupacService {

    @Autowired
    private KupacRepository kupacRepository;

    public Optional<Kupac> findById(Long id) {
        return this.kupacRepository.findById(id);
    }

    public Kupac findByKorisnickoIme(String korisnickoIme)
    {
        return this.kupacRepository.findByKorisnickoIme(korisnickoIme);
    }

    @Transactional
    public Kupac save(Kupac kupac)
    {
        return this.kupacRepository.save(kupac);
    }

}
