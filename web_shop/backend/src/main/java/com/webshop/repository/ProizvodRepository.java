package com.webshop.repository;

import com.webshop.model.Kategorija;
import com.webshop.model.Kupac;
import com.webshop.model.Proizvod;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;

public interface ProizvodRepository  extends JpaRepository<Proizvod, Long> {

    List<Proizvod> findByNazivAndOpis(String naziv, String opis);

    public Optional<Proizvod> findById(Long id);

    List<Proizvod> findByCenaBetween(double cena1, double cena2);

    List<Proizvod> findByTipProdaje(Proizvod.TipProdaje tipProdaje);

    List<Proizvod> findByKategorija(Kategorija kategorija);

    List<Proizvod> findByKategorijaNaziv(String kategorijaNaziv);

    List<Proizvod> findByKupacKorisnickoIme(String korisnickoIme);

    public Proizvod save(Proizvod proizvod);

    List<Proizvod> findAll();
    //Proizvod findById(long id);

    Proizvod getByNaziv(String naziv);
   public  Proizvod findByNaziv(String naziv);
    Proizvod getById(Long id);

    public void delete(Proizvod proizvod);

    List<Proizvod> findByKupac(Kupac kupac);



}
