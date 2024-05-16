package com.webshop.service;


import com.webshop.model.Prodavac;
import com.webshop.repository.ProdavacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdavacService {

    @Autowired
    private ProdavacRepository prodavacRepository;


    public Prodavac findByKorisnickoIme(String korisnickoIme){
        return prodavacRepository.findByKorisnickoIme(korisnickoIme);
    }

    Prodavac findByEmail(String email){
        return prodavacRepository.findByEmail(email);
    }

    Prodavac save(Prodavac prodavac){
        return prodavacRepository.save(prodavac);
    }
    Prodavac getById(long id){
        return prodavacRepository.getById(id);

    }
    List<Prodavac> findAll(){
        return prodavacRepository.findAll();
    }

    List<Prodavac> findByImeAndPrezime(String ime, String prezime){
        return prodavacRepository.findByImeAndPrezime(ime,prezime);
    }
}
