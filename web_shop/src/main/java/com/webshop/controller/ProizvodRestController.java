package com.webshop.controller;

import com.webshop.dto.ProizvodDto;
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
    @GetMapping(value = "/api/proizvodi", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(){
        List<Proizvod> employeeList = proizvodService.findAll();
        return new ResponseEntity<>(employeeList, HttpStatus.OK);
    }

    @GetMapping(value = "/api/employees/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<Proizvod> getProizvodi(@PathVariable(name = "id") Long id){
        Proizvod proizvod = proizvodService.findOne(id);
        if(proizvod == null)
            return new ResponseEntity<>(proizvod, HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvod, HttpStatus.OK);
    }

    //rest kontroleri sa tacke 1.2


}
