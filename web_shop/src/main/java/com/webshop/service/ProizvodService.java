package com.webshop.service;

import com.webshop.model.Proizvod;
import com.webshop.repository.ProizvodRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Service
public class ProizvodService {


    @Autowired
    private ProizvodRepository proizvodRepository;

    @Transactional
    public Proizvod save(Proizvod proizvod){return this.proizvodRepository.save(proizvod);}

    List<Proizvod> findAll(){return proizvodRepository.findAll();}

    //Proizvod findById(long id);

    Proizvod getByNaziv(String naziv){return proizvodRepository.getByNaziv(naziv);}

    public Proizvod findByNaziv(String naziv){return proizvodRepository.findByNaziv(naziv);}

    public Proizvod getById(Long id){return this.proizvodRepository.getById(id);}

    public void delete(Proizvod proizvod){proizvodRepository.delete(proizvod);}
}
