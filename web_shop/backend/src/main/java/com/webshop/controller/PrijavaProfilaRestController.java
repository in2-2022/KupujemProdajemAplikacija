package com.webshop.controller;


import com.webshop.dto.PrijavaProfilaDto;
import com.webshop.model.Korisnik;
import com.webshop.model.PrijavaProfila;
import com.webshop.service.PrijavaProfilaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping(value = "/api/prijave")
public class PrijavaProfilaRestController {

    @Autowired
    private PrijavaProfilaService prijavaProfilaService;

    @GetMapping(value = "/sve-prijave",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<PrijavaProfilaDto>> getPrijavaProfila(HttpSession httpSession) {

        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik.getUloga()==Korisnik.Uloga.ADMINISTRATOR){
            List<PrijavaProfila> prijave=new ArrayList<>();
            prijave=prijavaProfilaService.findAll();
            List<PrijavaProfilaDto> prijavaProfilaDtos=new ArrayList<>();

            for(PrijavaProfila prijavaProfila:prijave){
                    PrijavaProfilaDto prijavaProfilaDto=new PrijavaProfilaDto(prijavaProfila.getId(), prijavaProfila.getRazlog_prijave(), prijavaProfila.getDatum_podnosenja_prijave(),
                            prijavaProfila.getKorisnik_koji_podnosi_prijavu().getId(), prijavaProfila.getPrijavljeni_korisnik().getId(), prijavaProfila.getStatus());


                    prijavaProfilaDtos.add(prijavaProfilaDto);
            }

            return new ResponseEntity<>(prijavaProfilaDtos, HttpStatus.OK);

        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }


    //id je id prijave
    @PutMapping("/prihvati-prijavu/{id}")
    public  ResponseEntity<?> prihvatiPrijavu(@PathVariable("id") Long id, HttpSession httpSession) {

        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik!=null && prijavljeniKorisnik.getUloga()==Korisnik.Uloga.ADMINISTRATOR){
            try {
                prijavaProfilaService.prihvatiPrijavu(id, prijavljeniKorisnik);
                return ResponseEntity.ok().body("Prijava prihvacena");
            } catch (Exception e) {
                return new ResponseEntity<>("Prijava nije prihvacena", HttpStatus.BAD_REQUEST);
            }

        }
        return new ResponseEntity<>("Prijavljeni korisnik nije admin", HttpStatus.UNAUTHORIZED);
    }

   /* @PutMapping("/odbij-prijavu/{id}")
    public  ResponseEntity<?> odbijPrijavu(@PathVariable("id") Long id, HttpSession httpSession) {

        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik!=null && prijavljeniKorisnik.getUloga()==Korisnik.Uloga.ADMINISTRATOR){
            try {
                prijavaProfilaService.odbijPrijavu(id, prijavljeniKorisnik);
                return ResponseEntity.ok().body("Prijava odbijena");
            } catch (Exception e) {
                return new ResponseEntity<>("Prijava nije odbijena", HttpStatus.BAD_REQUEST);
            }
        }
        return new ResponseEntity<>("Prijavljeni korisnik nije admin", HttpStatus.UNAUTHORIZED);
    }  */

    @PutMapping("/odbij-prijavu/{id}")
    public ResponseEntity<?> odbijPrijavu(@PathVariable("id") Long id, @RequestBody Map<String, String> requestBody, HttpSession httpSession) {
        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        if (prijavljeniKorisnik != null && prijavljeniKorisnik.getUloga() == Korisnik.Uloga.ADMINISTRATOR) {
            try {
                String razlogOdbijanja = requestBody.get("razlog");
                prijavaProfilaService.odbijPrijavu(id, razlogOdbijanja, prijavljeniKorisnik);
                return ResponseEntity.ok().body("Prijava odbijena");
            } catch (Exception e) {
                return new ResponseEntity<>("Prijava nije odbijena", HttpStatus.BAD_REQUEST);
            }
        }
        return new ResponseEntity<>("Prijavljeni korisnik nije admin", HttpStatus.UNAUTHORIZED);
    }






}
