package com.webshop.service;

import com.webshop.controller.EmailRestController;
import com.webshop.controller.PrijavaProfilaRestController;
import com.webshop.model.Korisnik;
import com.webshop.model.PrijavaProfila;
import com.webshop.model.Prodavac;
import com.webshop.model.Proizvod;
import com.webshop.repository.KorisnikRepository;
import com.webshop.repository.PrijavaProfilaRepository;
import com.webshop.repository.ProdavacRepository;
import com.webshop.repository.ProizvodRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class PrijavaProfilaService {

    @Autowired
    private PrijavaProfilaRepository prijavaProfilaRepository;

    @Autowired
    private KorisnikService korisnikService;


    @Autowired
    private KorisnikRepository korisnikRepository;

    @Autowired
    private EmailRestController emailRestController;

    @Autowired
    private ProizvodRepository proizvodRepository;

    @Autowired
    private ProizvodService proizvodService;

    @Autowired
    private ProdavacRepository prodavacRepository;

    @Autowired
    private EmailService emailService;

    public List<PrijavaProfila> findAll(){
        return prijavaProfilaRepository.findAll();
    }

    public PrijavaProfila save(PrijavaProfila prijavaProfila){
        return prijavaProfilaRepository.save(prijavaProfila);
    }

    public PrijavaProfila getById(Long id){
        return prijavaProfilaRepository.findById(id).get();
    }

    public Optional<PrijavaProfila> findById(Long id){
        return prijavaProfilaRepository.findById(id);
    }

  /*  public PrijavaProfila findByPrijavljeniKorisnik(Korisnik korisnik)
    { return this.prijavaProfilaRepository.findByPrijavljeniKorisnik(korisnik); }

    public PrijavaProfila findByKorisnik(Korisnik korisnik)
    { return this.prijavaProfilaRepository.findByKorisnik(korisnik); }   */


    public void prihvatiPrijavu(Long id, Korisnik prijavljeniKorisnik) {
        PrijavaProfila prijavaProfila=prijavaProfilaRepository.findById(id).get();

        Korisnik prijavljeni_korisnik=prijavaProfila.getPrijavljeni_korisnik();
        Korisnik korisnik_koji_je_podneo=prijavaProfila.getKorisnik_koji_podnosi_prijavu();

        if(prijavljeni_korisnik.getUloga()==Korisnik.Uloga.PRODAVAC){

            Prodavac prijavljeni=(Prodavac) prijavljeni_korisnik;

            prijavaProfila.setStatus(PrijavaProfila.Status.PRIHVACENA);
            prijavljeni.setBlokiran(true);

            Set<Proizvod> proizvodi_za_brisanje=prijavljeni.getProizvodi();
            List<Proizvod> svi_proizvodi=proizvodRepository.findAll();

            svi_proizvodi.removeAll(proizvodi_za_brisanje);
            proizvodRepository.deleteAll(proizvodi_za_brisanje);
            proizvodRepository.saveAll(svi_proizvodi);

            prodavacRepository.save(prijavljeni);
        }
        prijavaProfila.setStatus(PrijavaProfila.Status.PRIHVACENA);
        prijavljeni_korisnik.setBlokiran(true);


        korisnikRepository.save(prijavljeni_korisnik);

        String email1=prijavljeni_korisnik.getMail();
        String email2=korisnik_koji_je_podneo.getMail();

        prijavaProfilaRepository.save(prijavaProfila);

        emailService.prihvatiPrijavuPodnosilac(email2);
        emailService.prihvatiPrijavuPrijavljeni(email1);

        //emailRestController.prihvacenaPodnosilacPrijave(email2);
       // emailRestController.mejlPrijavljenKorisnik(email1);

    }

  /*  public void odbijPrijavu(Long id, Korisnik prijavljeniKorisnik){

        PrijavaProfila prijavaProfila=prijavaProfilaRepository.findById(id).get();
        Korisnik prijavljeni_korisnik=prijavaProfila.getPrijavljeni_korisnik();
        Korisnik korisnik_koji_je_podneo=prijavaProfila.getKorisnik_koji_podnosi_prijavu();

        prijavaProfila.setStatus(PrijavaProfila.Status.ODBIJENA);

        String email=korisnik_koji_je_podneo.getMail();

        prijavaProfilaRepository.save(prijavaProfila);
        String razlog="";

       // emailRestController.odbijenaPodnosilacPrijave(email, razlog);
        emailService.odbijPrijavuPodnosilac(email);


    }  */

    public void odbijPrijavu(Long id, String razlogOdbijanja, Korisnik prijavljeniKorisnik) {
        PrijavaProfila prijavaProfila=prijavaProfilaRepository.findById(id).get();
        Korisnik prijavljeni_korisnik=prijavaProfila.getPrijavljeni_korisnik();
        Korisnik korisnik_koji_je_podneo=prijavaProfila.getKorisnik_koji_podnosi_prijavu();

        prijavaProfila.setStatus(PrijavaProfila.Status.ODBIJENA);
        String email=korisnik_koji_je_podneo.getMail();
        prijavaProfilaRepository.save(prijavaProfila);

        String subject = "Obaveštenje o prijavi";
        String message = "Poštovani, vaša prijava je odbijena. Razlog odbijanja: " + razlogOdbijanja;
        emailService.sendEmail(email, subject, message);

    }

}