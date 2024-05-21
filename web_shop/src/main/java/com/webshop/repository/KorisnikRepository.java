package com.webshop.repository;

import com.webshop.model.Korisnik;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface KorisnikRepository extends JpaRepository<Korisnik, Long> {

    //ove metode mozda nisu sve koje su potrebne ili ih ima viska
    //ovde su da bi bile ispravljene greske u drugim klasama

    public Korisnik findByKorisnickoIme(String korisnickoIme);

    public Optional<Korisnik> findById(Long id);

    public Korisnik save(Korisnik korisnik);
    public Korisnik getById(Long id);
    public Korisnik findByMail(String mail);

    List<Korisnik> findByImeAndPrezime(String ime, String prezime);


}
