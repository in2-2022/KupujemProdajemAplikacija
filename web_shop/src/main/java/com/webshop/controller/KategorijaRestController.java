package com.webshop.controller;

import com.webshop.model.Kategorija;
import com.webshop.model.Proizvod;
import com.webshop.service.KategorijaService;
import com.webshop.service.ProizvodService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@CrossOrigin
public class KategorijaRestController {

    @Autowired
    private KategorijaService kategorijaService;

   /* @GetMapping(value = "/api/kategorija/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "id") Long id){
        List<Proizvod> proizvodi = kategorijaService.findById(id);
        if(proizvodi == null)
            return new ResponseEntity<>(proizvodi, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    @GetMapping(value = "/api/kategorija/{naziv}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "naziv") String naziv){
        List<Proizvod> proizvodi = kategorijaService.findByNaziv(naziv);
        if(proizvodi == null)
            return new ResponseEntity<>(proizvodi, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }
*/


}
