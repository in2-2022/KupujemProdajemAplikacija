package com.webshop.service;

import com.webshop.dto.ProizvodDto;
import com.webshop.model.Kategorija;
import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.Proizvod;
import com.webshop.repository.ProizvodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class ProizvodService {


    @Autowired
    private ProizvodRepository proizvodRepository;

    public Proizvod save(Proizvod proizvod){return this.proizvodRepository.save(proizvod);}

    public List<Proizvod> findAll(){return proizvodRepository.findAll();}

    public Optional<Proizvod> findById(Long id){return proizvodRepository.findById(id);}

    //Proizvod findById(long id);

    Proizvod getByNaziv(String naziv){return proizvodRepository.getByNaziv(naziv);}

    public Proizvod findByNaziv(String naziv){return proizvodRepository.findByNaziv(naziv);}

    public Proizvod getById(Long id){return this.proizvodRepository.getById(id);}

    public void delete(Proizvod proizvod){proizvodRepository.delete(proizvod);}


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

    /*public List<Proizvod> pageable (int broj) {
        Pageable p = PageRequest.of(broj-1, 2);
        return (List<Proizvod>) proizvodRepository.findAll(p).getContent();
    }*/

    public Page<Proizvod> pageable(Pageable pageable) {
        return proizvodRepository.findAll(pageable);
    }

    public List<Proizvod> findByKupac(Kupac kupac) {
        return proizvodRepository.findByKupac(kupac);
    }


}
