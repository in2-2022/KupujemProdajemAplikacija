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

    @Autowired
    private ProizvodService proizvodService;


    //2.4
    @PostMapping("/api/proizvod/{proizvodId}/oceni-prodavca")

    public  ResponseEntity<?> dodajOcenuProdavcu(@PathVariable(value = "proizvodId") Long proizvodId, @RequestBody RecenzijaDto
            recenzijaDto, HttpSession httpSession){

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");
        Proizvod proizvod=proizvodService.getById(proizvodId);
        Prodavac prodavac = proizvod.getProdavac();

        if(prijavljeniKorisnik==null || prijavljeniKorisnik.getUloga()!=Korisnik.Uloga.KUPAC){
            return new ResponseEntity<>("Niste prijavljeni",HttpStatus.BAD_REQUEST);
        }

        boolean kupljen_od_prodavca = false;

        if(proizvod.getKupac()==null){
            return new ResponseEntity<>("Proizvod nije kupljen",HttpStatus.BAD_REQUEST);
        }

        if(proizvod.getKupac().getId()==prijavljeniKorisnik.getId()  && proizvod.isProdat()){
            kupljen_od_prodavca=true;
        }

        if (!kupljen_od_prodavca) {
            return new ResponseEntity<>("Niste kupili ovaj proizvod od ovog prodavca",HttpStatus.NOT_FOUND);
        }

        Recenzija novaRecenzija = new Recenzija();

        if(recenzijaDto.getOcena()<1 || recenzijaDto.getOcena()>5){
            return  new ResponseEntity<>("Ocena mora biti od 1 do 5!",HttpStatus.BAD_REQUEST);
        }
        novaRecenzija.setOcena(recenzijaDto.getOcena());
        novaRecenzija.setKomentar(recenzijaDto.getKomentar());
        novaRecenzija.setDatumRecenzije(recenzijaDto.getDatum_recenzije());
        proizvod.setRecenzija_kupac(true);

        //novaRecenzija.setProdavac(prijavljeniKorisnik);
        novaRecenzija.setKorisnik(prijavljeniKorisnik);
        novaRecenzija.setProdavac(prodavac);
        proizvod.setRecenzija_kupac(true);
        recenzijaService.save(novaRecenzija);
        proizvodService.save(proizvod);

        Set<Recenzija> recenzije = new HashSet<>();
        recenzije = prodavac.getRecenzije();
        recenzije.add(novaRecenzija);
        prodavac.setRecenzije(recenzije);
        prodavacService.save(prodavac);

        RecenzijaDto recenzijaDto1= new RecenzijaDto(novaRecenzija.getOcena(), novaRecenzija.getKomentar(),novaRecenzija.getDatumRecenzije(), novaRecenzija.getKorisnik().getId(),
                novaRecenzija.getProdavac().getId());
        return new ResponseEntity<>(recenzijaDto1, HttpStatus.OK);


    }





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



    @GetMapping(value = "/api/proizvod/{proizvodId}/pregled-recenzije-prodavca/{prodavacId}")
    public ResponseEntity<?> pregledRecenzijaProdavca(@PathVariable("proizvodId") Long proizvodId,
                                                   @PathVariable("prodavacId") Long prodavacId, HttpSession httpSession){

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije

       // List<RecenzijaDto>recenzijeProdavca=new ArrayList<>();  //sve recenzije koje je dao prodavac
        Set<Recenzija> recenzije_kupca=prijavljeniKorisnik.getRecenzije() ; //sve recenzije koje je  kupac dobio

        Prodavac prodavac=prodavacService.getById(prodavacId);
        Proizvod proizvod=proizvodService.getById(proizvodId);

        boolean kupljenOdProdavca = false;

        if(proizvod.getKupac().getId()!=prijavljeniKorisnik.getId()  || !proizvod.isProdat()){
            return new ResponseEntity<>("Niste kupili ovaj proizvod",HttpStatus.NOT_FOUND);
        }

        if(proizvod.getProdavac().getId() == prodavac.getId()){
            kupljenOdProdavca = true;
        }

        if (!kupljenOdProdavca) {
            return new ResponseEntity<>("Niste kupili ovaj proizvod od ovog prodavca",HttpStatus.NOT_FOUND);
        }

        if(!proizvod.isRecenzija_kupac()){
            return new ResponseEntity<>("Morate prvo oceniti prodavca da bi videli njegovu recenziju",HttpStatus.FORBIDDEN);
        }

        if(!proizvod.isRecenzija_prodavac()){
            return new ResponseEntity<>("Prodavac nije dao recenziju",HttpStatus.NOT_FOUND);
        }


        RecenzijaDto recenzija_od_prodavca=new RecenzijaDto();
        List<Recenzija> recenzije_koje_je_prodavac_dao_kupcu=new ArrayList<>();
        for(Recenzija r:recenzije_kupca){
            if(Objects.equals(r.getKorisnik().getId(), prodavac.getId())){
                recenzije_koje_je_prodavac_dao_kupcu.add(r);
            }
        }

        for(Recenzija r:recenzije_koje_je_prodavac_dao_kupcu){
            if(kupljenOdProdavca){
                recenzija_od_prodavca.setDatum_recenzije(r.getDatumRecenzije());
                recenzija_od_prodavca.setOcena(r.getOcena());
                recenzija_od_prodavca.setKomentar(r.getKomentar());
                recenzija_od_prodavca.setKorisnik_koji_je_dao_recenzijuId(r.getKorisnik().getId());
                recenzija_od_prodavca.setKorisnik_kome_je_data_recenzijaId(r.getKupac().getId());
            }
        }

        return new ResponseEntity<>(recenzija_od_prodavca,HttpStatus.OK);



    }



 /*   @GetMapping(value = "/api/pregled-recenzija-prodavca/{id}")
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



    }     */



    //2.6
    @PostMapping(value = "/api/podnesi-prijavu-prodavac/{korisnickoIme}")
    public  ResponseEntity<PrijavaProfilaDto> prijaviProdavca(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody PrijavaProfilaDto prijavaProfilaDto, HttpSession httpSession){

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
