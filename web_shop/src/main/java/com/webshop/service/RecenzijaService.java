package com.webshop.service;

import com.webshop.model.Korisnik;
import com.webshop.model.Recenzija;
import com.webshop.repository.RecenzijaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class RecenzijaService {

    @Autowired
    private RecenzijaRepository recenzijaRepository;

    public List<Recenzija> getAll() {return recenzijaRepository.findAll();}

    public Recenzija save(Recenzija recenzija)
    {
        return this.recenzijaRepository.save(recenzija);
    }

    public List<Recenzija> findAll(){
        return recenzijaRepository.findAll();
    }
}
