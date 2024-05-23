package com.webshop.service;

import com.webshop.model.Ponuda;
import com.webshop.repository.PonudaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class PonudaService {

    @Autowired
    private PonudaRepository ponudaRepository;


    public Ponuda pronadjiNajvecuPonudu(){
        Optional<Ponuda> ponuda = ponudaRepository.findTopByOrderByCenaDesc();
        return ponuda.get();
    }

    public List<Ponuda> findAll(){
        return ponudaRepository.findAll();
    }

    public Optional<Ponuda> findById(Long id){
        return ponudaRepository.findById(id);
    }

}
