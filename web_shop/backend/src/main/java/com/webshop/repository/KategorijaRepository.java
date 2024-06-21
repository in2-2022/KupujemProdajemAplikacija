package com.webshop.repository;

import com.webshop.model.Kategorija;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;



@Repository
public interface KategorijaRepository extends JpaRepository<Kategorija, Long> {

    public List<Kategorija> findAll();
    public Kategorija save(Kategorija kategorija);
    public Kategorija findByNaziv(String naziv);

}
