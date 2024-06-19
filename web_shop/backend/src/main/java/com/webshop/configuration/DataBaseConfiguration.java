package com.webshop.configuration;

import com.webshop.model.Korisnik;
import com.webshop.repository.KorisnikRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataBaseConfiguration {

    @Autowired
    private KorisnikRepository korisnikRepository;

    @Bean
    public boolean instantiate(){

        Korisnik dragica = new Korisnik("Milica", "Dragic", "dragica", "milicamj@gmail.com", "0637621199",
                "milicasamja", "milicasamja", Korisnik.Uloga.PRODAVAC);

        Korisnik lukisa = new Korisnik("Luka", "Rakic", "lukisa", "lukaa@gmail.com", "0627131899",
                "boban12", "boban12", Korisnik.Uloga.PRODAVAC);

        korisnikRepository.save(dragica);
        korisnikRepository.save(lukisa);
        return true;


    }
}
