package com.webshop.service;

import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.repository.ProdavacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ProdavacService {

    @Autowired
    private ProdavacRepository prodavacRepository;

    public Optional<Prodavac> findById(Long id) {
        return this.prodavacRepository.findById(id);
    }

    public Prodavac findByKorisnickoIme(String korisnickoIme)
    {
        return this.prodavacRepository.findByKorisnickoIme(korisnickoIme);
    }


    public Prodavac save(Prodavac prodavac)
    {
        return this.prodavacRepository.save(prodavac);
    }



}
