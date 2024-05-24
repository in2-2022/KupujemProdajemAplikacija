package com.webshop.controller;

import com.webshop.dto.PrijavaProfilaDto;
import com.webshop.dto.RecenzijaDto;
import com.webshop.model.*;
import com.webshop.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
public class KupacRestController {

    @Autowired
    private KupacService kupacService;

    @Autowired
    private KorisnikService korisnikService;

    @Autowired
    private RecenzijaService recenzijaService;

    @Autowired
    private PrijavaProfilaService prijavaProfilaService;

    @Autowired
    private ProdavacService prodavacService;

    //2.5
    @GetMapping(value = "/api/kupac-pregled-mojih-recenzija")
    public ResponseEntity<List<RecenzijaDto>> pregledRecenzijaKupca(HttpSession httpSession){

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije
        List<RecenzijaDto>recenzijaDtos=new ArrayList<>();

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), prijavljeniKorisnik.getId())){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(),recenzija.getKomentar(),recenzija.getDatumRecenzije(),
                        recenzija.getKorisnik().getId(), recenzija.getProdavac().getId());

                recenzijaDtos.add(recenzijaDto);

            }
        }

        if(recenzijaDtos.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
    }



    @GetMapping(value = "/api/pregled-recenzija-prodavca/{id}")
    public ResponseEntity<List<RecenzijaDto>> pregledRecenzijaProdavca(@PathVariable("id") Long id, HttpSession httpSession){

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije

        List<RecenzijaDto>recenzijeKupca=new ArrayList<>();  //sve recenzije koje je dao kupac
        List<RecenzijaDto>recenzijeProdavca=new ArrayList<>();  //sve recenzije koje je dao prodavac

        Prodavac prodavac=prodavacService.getById(id);

        boolean daoMuJeRecenzije=false;

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), prijavljeniKorisnik.getId())){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(),recenzija.getKomentar(),recenzija.getDatumRecenzije(),
                        recenzija.getKorisnik().getId(), recenzija.getProdavac().getId());
                recenzijeKupca.add(recenzijaDto);
            }
        }

        for(RecenzijaDto r:recenzijeKupca) {
            if(Objects.equals(r.getKorisnik_kome_je_data_recenzijaId(), prodavac.getId())){
                daoMuJeRecenzije=true;
                break;
            }
        }

        if(!daoMuJeRecenzije){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), prodavac.getId())){
                RecenzijaDto recenzijaDto1=new RecenzijaDto(recenzija.getOcena(),recenzija.getKomentar(),recenzija.getDatumRecenzije(),
                        recenzija.getKorisnik().getId(), recenzija.getKupac().getId());
                recenzijeProdavca.add(recenzijaDto1);
            }
        }

        if(recenzijeProdavca.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(recenzijeProdavca, HttpStatus.OK);



    }



    //2.6
    @PostMapping(value = "/api/podnesi-prijavu-prodavac/{korisnickoIme}")
    public  ResponseEntity<PrijavaProfilaDto> prijaviKupca(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody PrijavaProfilaDto prijavaProfilaDto, HttpSession httpSession){

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");
        Prodavac prodavac=prodavacService.findByKorisnickoIme(korisnickoIme);

        //treba proveriti da li mu je prodao proizvod

        Set<Proizvod> kupljeni_proizvodi = new HashSet<>();
        kupljeni_proizvodi = prijavljeniKorisnik.getProizvodi();
        boolean kupljenOdProdavca = false;

        for(Proizvod proizvod : kupljeni_proizvodi) {
            if(proizvod.getProdavac().getId() == prodavac.getId()){
                kupljenOdProdavca = true;
                break;

            }
        }

        if (!kupljenOdProdavca) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        PrijavaProfila prijavaProfila=new PrijavaProfila(prijavaProfilaDto.getRazlog_prijave(), prijavaProfilaDto.getDatum_podnosenja_prijave(),
                (Korisnik) prijavljeniKorisnik,  (Korisnik) prodavac, PrijavaProfila.Status.PODNETA);

        PrijavaProfilaDto prijavaProfilaDto1=new PrijavaProfilaDto(prijavaProfila);
        prijavaProfilaService.save(prijavaProfila);


        List<PrijavaProfila> sve_prijave=prijavaProfilaService.findAll();
        sve_prijave.add(prijavaProfila);


        return new ResponseEntity<>(prijavaProfilaDto1, HttpStatus.OK);

    }




}
