package com.webshop.service;

import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.repository.ProdavacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;
import java.util.List;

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

    public Prodavac getById(long id){
        return prodavacRepository.getById(id);

    }
    List<Prodavac> findAll(){
        return prodavacRepository.findAll();
    }

    List<Prodavac> findByImeAndPrezime(String ime, String prezime){
        return prodavacRepository.findByImeAndPrezime(ime,prezime);
    }
}
