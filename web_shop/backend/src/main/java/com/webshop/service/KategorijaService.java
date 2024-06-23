package com.webshop.service;

import com.webshop.dto.KategorijaDto;
import com.webshop.dto.ProizvodDto;
import com.webshop.model.Kategorija;
import com.webshop.model.Korisnik;
import com.webshop.repository.KategorijaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class KategorijaService {

    @Autowired
    private KategorijaRepository kategorijaRepository;

    public List<Kategorija> findAll(){
        return kategorijaRepository.findAll();
    }
    public Kategorija save(Kategorija kategorija){
        return kategorijaRepository.save(kategorija);
    }

    public Kategorija findByNaziv(String naziv)
    {
        return this.kategorijaRepository.findByNaziv(naziv);
    }


}
