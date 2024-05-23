package com.webshop.service;

import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.model.Recenzija;
import com.webshop.repository.KupacRepository;
import com.webshop.repository.ProdavacRepository;
import com.webshop.repository.RecenzijaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.Set;

@Service
public class RecenzijaService {

    @Autowired
    private RecenzijaRepository recenzijaRepository;
    @Autowired
    private ProdavacRepository prodavacRepository;
    @Autowired
    private KupacRepository kupacRepository;

    public List<Recenzija> getAll() {return recenzijaRepository.findAll();}
    public List<Recenzija> findAll() {return recenzijaRepository.findAll();}

    public Recenzija save(Recenzija recenzija)
    {
        return this.recenzijaRepository.save(recenzija);
    }

    public Recenzija getById(Long id) { return this.recenzijaRepository.getById(id);}

    public Recenzija findById(long id){
        return this.recenzijaRepository.findById(id);
    }

   public List<Recenzija> saveAll(List<Recenzija> recenzijaList){
        return this.recenzijaRepository.saveAll(recenzijaList);
    }

 /*   public void deleteRecenzijaById(Long id) {
        recenzijaRepository.deleteById(id);
    }   */

    public void deleteById(Long id) {
        this.recenzijaRepository.deleteById(id);
    }

}
