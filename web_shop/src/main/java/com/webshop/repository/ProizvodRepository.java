package com.webshop.repository;


import com.webshop.model.Proizvod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProizvodRepository  extends JpaRepository<Proizvod, Long> {

    public Proizvod save(Proizvod proizvod);

    List<Proizvod> findAll();
    //Proizvod findById(long id);

    Proizvod getByNaziv(String naziv);
   public  Proizvod findByNaziv(String naziv);
    Proizvod getById(Long id);

    public void delete(Proizvod proizvod);





}
