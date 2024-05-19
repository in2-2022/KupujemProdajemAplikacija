package com.webshop.service;

import com.webshop.model.Kupac;;
import com.webshop.repository.KupacRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class KupacService {


    @Autowired
    private KupacRepository kupacRepository;


    public Kupac findByKorisnickoIme(String korisnickoIme){
        return kupacRepository.findByKorisnickoIme(korisnickoIme);
    }

 /*   public Prodavac findByEmail(String email){
        return prodavacRepository.findByEmail(mail);
    }  */

    public Optional<Kupac> findById(Long id) {
        return this.kupacRepository.findById(id);
    }

    public Kupac save(Kupac kupac){
        return kupacRepository.save(kupac);
    }

    public Kupac getById(long id){
        return kupacRepository.getById(id);

    }
    List<Kupac> findAll(){
        return kupacRepository.findAll();
    }

    List<Kupac> findByImeAndPrezime(String ime, String prezime){
        return kupacRepository.findByImeAndPrezime(ime,prezime);
    }
}
