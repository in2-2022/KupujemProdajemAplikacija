package com.webshop.service;

import com.webshop.dto.ProizvodDto;
import com.webshop.model.Kategorija;
import com.webshop.model.Korisnik;
import com.webshop.model.Proizvod;
import com.webshop.repository.ProizvodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
import com.webshop.model.Proizvod;
import com.webshop.repository.ProizvodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProizvodService {


    @Autowired
    private ProizvodRepository proizvodRepository;

    public Proizvod save(Proizvod proizvod){return this.proizvodRepository.save(proizvod);}

    List<Proizvod> findAll(){return proizvodRepository.findAll();}

    //Proizvod findById(long id);

    Proizvod getByNaziv(String naziv){return proizvodRepository.getByNaziv(naziv);}

    Proizvod findByNaziv(String naziv){return proizvodRepository.findByNaziv(naziv);}

    public Proizvod getById(Long id){return this.proizvodRepository.getById(id);}

    @Autowired
    private ProizvodRepository proizvodRepository;

    public List<Proizvod> findAll(){
        return proizvodRepository.findAll();
    }

    public Proizvod getById(Long id){return this.proizvodRepository.getById(id);}

    public Proizvod findOne(Long id){
        Optional<Proizvod> foundProizvod = proizvodRepository.findById(id);
        if (foundProizvod.isPresent())
            return foundProizvod.get();
        return null;
    }

    public List<Proizvod> findByNazivAndOpis (String naziv, String opis){
        return proizvodRepository.findByNazivAndOpis(naziv, opis);
    }

    public List<Proizvod> findByCenaBetween (double cena1, double cena2) {
        return proizvodRepository.findByCenaBetween(cena1, cena2);
    }


    public List<Proizvod> findByTipProdaje(Proizvod.TipProdaje tipProdaje) {
        return proizvodRepository.findByTipProdaje(tipProdaje);
    }

    public List<Proizvod> findByKategorija (Kategorija kategorija) {
        return proizvodRepository.findByKategorija(kategorija);
    }

    public List<Proizvod> findByKategorijaNaziv(String kategorijaNaziv) {
        return proizvodRepository.findByKategorijaNaziv(kategorijaNaziv);
    }

    public List<Proizvod> findByKupacKorisnickoIme (String korisnickoIme) {
        return proizvodRepository.findByKupacKorisnickoIme(korisnickoIme);
    }

}
