package com.webshop.controller;


import com.webshop.model.Kategorija;
import com.webshop.model.Proizvod;
import com.webshop.service.ProizvodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin
public class ProizvodRestController {

    @Autowired
    private ProizvodService proizvodService;

    //za prikaz svih proizvoda neprijavljenom korisniku
    //1.1
    //radi
    @GetMapping(value = "/api/proizvodi", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(){
        List<Proizvod> proizvodi = proizvodService.findAll();
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.1 - detaljan prikaz odabranog proizvoda
    //radi
    @GetMapping(value = "/api/proizvodiId/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Proizvod> getProizvodi(@PathVariable(name = "id") Long id){
        Proizvod proizvod = proizvodService.findOne(id);
        if(proizvod == null)
            return new ResponseEntity<>(proizvod, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvod, HttpStatus.OK);
    }

    //1.2 - naziv i opis
    //vraca listu proizvoda sa odredjenim nazivom i opisom
    //radi
    @GetMapping(value = "/api/proizvodiNO/{naziv}/{opis}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "naziv") String naziv, @PathVariable(name = "opis") String opis){
        List<Proizvod> proizvodi = proizvodService.findByNazivAndOpis(naziv, opis);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - cena od do
    //radi
    @GetMapping(value = "/api/proizvodiC1C2/{cena1}/{cena2}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "cena1") double cena1, @PathVariable(name = "cena2") double cena2){
        List<Proizvod> proizvodi = proizvodService.findByCenaBetween(cena1, cena2);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - po tipu prodaje
    //radi
    @GetMapping(value = "/api/proizvodiTP/{tipProdaje}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "tipProdaje") Proizvod.TipProdaje tipProdaje){
        List<Proizvod> proizvodi = proizvodService.findByTipProdaje(tipProdaje);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - po kategoriji
    //radi
    @GetMapping(value = "/api/proizvodiK/{kategorija}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "kategorija") Kategorija kategorija){
        List<Proizvod> proizvodi = proizvodService.findByKategorija(kategorija);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //radi
    @GetMapping(value ="/api/kategorija/{naziv}")
    public ResponseEntity<List<Proizvod>> getProductsByCategory(@PathVariable String naziv) {
        List<Proizvod> products = proizvodService.findByKategorijaNaziv(naziv);
        if (products.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(products, HttpStatus.OK);
    }





}
