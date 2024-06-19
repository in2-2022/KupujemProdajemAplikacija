package com.webshop.controller;


import com.webshop.model.Kategorija;
import com.webshop.model.Proizvod;
import com.webshop.service.ProizvodService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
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

    //1.1 sa paginacijom
    @GetMapping("/api/proizvod/{pagenum}")
    public ResponseEntity<List<Proizvod>> getProizvod(
            @PathVariable(name = "pagenum") int pagenum,
            @RequestParam(name = "pagesize", defaultValue = "10") int pageSize,
            HttpSession session) {
        Pageable pageable = PageRequest.of(pagenum, pageSize);
        Page<Proizvod> page = proizvodService.pageable(pageable);
        List<Proizvod> products = page.getContent();
        return ResponseEntity.ok(products);
    }

    
    /*//1.1 sa paginacijom
    @GetMapping(value = "/api/proizvod/{pagenum}")
    public ResponseEntity<List<Proizvod>> getProizvod(@PathVariable(name = "pagenum") int pagenum, HttpSession session) {
        List<Proizvod> page = proizvodService.pageable(pagenum);
        return ResponseEntity.ok(page);

    }*/

    //1.2 - id
    @GetMapping(value = "/api/proizvodId/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Proizvod> getProizvod(@PathVariable Long id){
        Proizvod proizvod = proizvodService.getById(id);
        if(proizvod == null)
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvod, HttpStatus.OK);
    }


    //1.2 - naziv i opis
    @GetMapping(value = "/api/proizvodiNO/{naziv}/{opis}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "naziv") String naziv, @PathVariable(name = "opis") String opis){
        List<Proizvod> proizvodi = proizvodService.findByNazivAndOpis(naziv, opis);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - cena od do
    @GetMapping(value = "/api/proizvodiC1C2/{cena1}/{cena2}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "cena1") double cena1, @PathVariable(name = "cena2") double cena2){
        List<Proizvod> proizvodi = proizvodService.findByCenaBetween(cena1, cena2);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - po tipu prodaje
    @GetMapping(value = "/api/proizvodiTP/{tipProdaje}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "tipProdaje") Proizvod.TipProdaje tipProdaje){
        List<Proizvod> proizvodi = proizvodService.findByTipProdaje(tipProdaje);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - po kategoriji
    @GetMapping(value = "/api/proizvodiK/{kategorija}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "kategorija") Kategorija kategorija){
        List<Proizvod> proizvodi = proizvodService.findByKategorija(kategorija);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.3
    @GetMapping(value ="/api/kategorija/{naziv}")
    public ResponseEntity<List<Proizvod>> getProductsByCategory(@PathVariable String naziv) {
        List<Proizvod> products = proizvodService.findByKategorijaNaziv(naziv);
        if (products.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(products, HttpStatus.OK);
    }


}
