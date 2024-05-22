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

    public List<Recenzija> findAll() {return recenzijaRepository.findAll();}

    public Recenzija save(Recenzija recenzija)
    {
        return this.recenzijaRepository.save(recenzija);
    }

    public Recenzija getById(Long id) { return this.recenzijaRepository.getById(id);}

    public boolean obrisi(Long id){
     Recenzija recenzija = this.recenzijaRepository.getById(id);
        List<Recenzija> sve_recenzije= recenzijaRepository.findAll();

        if(recenzija==null){
            return false;
        }

        Prodavac prodavac=new Prodavac();
        Kupac kupac=new Kupac();
        List<Prodavac> prodavci= prodavacRepository.findAll();
        List<Kupac> kupci= kupacRepository.findAll();

    /*    for(Prodavac p : prodavci){
            if(p.getRecenzije().contains(recenzija)){
                prodavac=p;
                prodavac.getRecenzije().remove(recenzija);
                prodavacRepository.save(prodavac);
            }
        }


        for(Kupac k : kupci){
            if(k.getRecenzije().contains(recenzija)){
                kupac=k;
                kupac.getRecenzije().remove(recenzija);
                kupacRepository.save(kupac);
            }
        }    */


        recenzijaRepository.delete(recenzija);
        return true;




      /*  if(recenzija.getProdavac()==null){
            Kupac kupac=kupacRepository.getById(recenzija.getKupac().getId());
            Set<Recenzija> recenzijeKupac=kupac.getRecenzije();
            recenzijeKupac.remove(recenzija);
            kupacRepository.save(kupac);
        }else if(recenzija.getKupac()==null){
            Prodavac prodavac=prodavacRepository.getById(recenzija.getProdavac().getId());
            Set<Recenzija> recenzijeProdavac=prodavac.getRecenzije();
            recenzijeProdavac.remove(recenzija);
            prodavacRepository.save(prodavac);
        }    */

        //prodavac.SetRecenzije(recenzijeProdavac)

        //sve_recenzije.remove(recenzija);
        //recenzijaRepository.delete(recenzija);
        //sve_recenzije.remove(recenzija);
       // return true;


    }



}
