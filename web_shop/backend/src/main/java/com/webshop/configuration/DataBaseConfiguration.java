/*package com.webshop.configuration;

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

        Korisnik marko = new Korisnik("Marko", "Filipovic", "markili", "markooo@gmail.com", "0621121199",
                "sifra", "sifra", Korisnik.Uloga.KUPAC);

        Korisnik ljiljana = new Korisnik("Ljiljana", "Bravic", "ljilja", "ljiljanaaa@gmail.com", "0627137779",
                "dddd", "dddd", Korisnik.Uloga.PRODAVAC);

        korisnikRepository.save(marko);
        korisnikRepository.save(ljiljana);
        return true;


    }
}*/
