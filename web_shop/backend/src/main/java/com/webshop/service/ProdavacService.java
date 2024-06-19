package com.webshop.service;

import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.repository.ProdavacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProdavacService {

    @Autowired
    private ProdavacRepository prodavacRepository;


    public Prodavac findByKorisnickoIme(String korisnickoIme){
        return prodavacRepository.findByKorisnickoIme(korisnickoIme);
    }

 /*   public Prodavac findByEmail(String email){
        return prodavacRepository.findByEmail(mail);
    }  */

    public Optional<Prodavac> findById(Long id) {
        return this.prodavacRepository.findById(id);
    }

    public Prodavac save(Prodavac prodavac){
        return prodavacRepository.save(prodavac);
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
