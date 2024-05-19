package com.webshop.repository;

import com.webshop.model.Kategorija;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface KategorijaRepository extends JpaRepository<Kategorija, Long> {

    public List<Kategorija> findAll();
    public Kategorija save(Kategorija kategorija);

}
