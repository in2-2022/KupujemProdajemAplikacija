package com.webshop.service;

import com.webshop.model.Korisnik;
import com.webshop.repository.KorisnikRepository;
import org.springframework.stereotype.Service;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.List;
import java.util.Optional;

@Service
public class KorisnikService {

    @Autowired
    private KorisnikRepository korisnikRepository;

        // metode iz KorisnikRepository
        //zašto?
    public Korisnik save(Korisnik korisnik)
    {
        return this.korisnikRepository.save(korisnik);
    }
    public Korisnik findByMail(String mail) { return this.korisnikRepository.findByMail(mail); }
    public Korisnik findByKorisnickoIme(String korisnickoIme)
    {
        return this.korisnikRepository.findByKorisnickoIme(korisnickoIme);
    }
    public Optional<Korisnik> findById(Long id) {
        return this.korisnikRepository.findById(id);
    }
    public Korisnik getById(Long id) { return this.korisnikRepository.getById(id);}

    public List<Korisnik> findByImeAndPrezime(String ime, String prezime) {
        return korisnikRepository.findByImeAndPrezime(ime, prezime);
    }

    //find One da li ce nam trebati?

    public Korisnik login(String korisnicko_ime, String lozinka) {
        Korisnik korisnik = korisnikRepository.findByKorisnickoIme(korisnicko_ime);
        if(korisnik == null || !korisnik.getLozinka().equals(lozinka))
            return null;
        return  korisnik;
    }





}
