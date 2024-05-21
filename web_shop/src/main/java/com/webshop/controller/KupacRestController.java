package com.webshop.controller;

import com.webshop.dto.KorisnikDto;
import com.webshop.dto.KupacDto;
import com.webshop.dto.LoginDto;
import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.service.KorisnikService;
import com.webshop.service.KupacService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/api/kupac")
public class KupacRestController {

    @Autowired
    private KupacService kupacService;

    @Autowired
    private KorisnikService korisnikService;

    //2.1

    @PutMapping(value = "/azuriranje-profila")  //da li post ili put
    public ResponseEntity<String> azuriranjeProfila(@RequestBody KupacDto kupacDto, HttpSession httpSession) {

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");

        //ovo treba da ide u korisnikRest zajedno sa izmenama prodavca
        if (prijavljeniKorisnik.getUloga() == Korisnik.Uloga.PRODAVAC || prijavljeniKorisnik.getUloga() == Korisnik.Uloga.KUPAC) {
            if (prijavljeniKorisnik == null) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            prijavljeniKorisnik.setDatum_rodjenja(kupacDto.getDatum_rodjenja());
            prijavljeniKorisnik.setProfilna_slika(kupacDto.getProfilna_slika());
            prijavljeniKorisnik.setOpis(kupacDto.getOpis());
            prijavljeniKorisnik.setUloga(kupacDto.getUloga());
            prijavljeniKorisnik.setIme(kupacDto.getIme());
            prijavljeniKorisnik.setPrezime(kupacDto.getPrezime());
            prijavljeniKorisnik.setBroj_telefona(kupacDto.getBroj_telefona());
            prijavljeniKorisnik.setKorisnickoIme(kupacDto.getKorisnicko_ime());
            prijavljeniKorisnik.setMail(kupacDto.getMail());
            prijavljeniKorisnik.setLozinka(kupacDto.getLozinka());


            //deo za ponovno unošenje trenutne lozinke pre promene

            LoginDto loginDto = new LoginDto(prijavljeniKorisnik.getKorisnickoIme(), prijavljeniKorisnik.getLozinka());

            //potvrdiLozinku(loginDto, session);


            String trenutnaLozinka = loginDto.getLozinka();
            //String trenutnoKorisnickoIme = loginDto.getKorisnickoIme();
            if (!trenutnaLozinka.equals(prijavljeniKorisnik.getLozinka())) { // && !trenutnoKorisnickoIme.equals(prijavljeniKorisnik.getKorisnickoIme())) {
                return new ResponseEntity<>("Trenutna lozinka nije ispravna!", HttpStatus.BAD_REQUEST);
            }

            // provera da li je uneta nova lozinka i azuriranje lozinke ako je uneta
            String novaLozinka = kupacDto.getLozinka();
            if (novaLozinka != null) {
                prijavljeniKorisnik.setLozinka(novaLozinka);
            }

            // cuvamo izmenjenog korisnika u bazi podataka
            korisnikService.save(prijavljeniKorisnik);
            return new ResponseEntity<>("Profil uspešno ažuriran!", HttpStatus.OK);
        }
        return new ResponseEntity(HttpStatus.FORBIDDEN);

    }

    //možda radi sa post mapping potvrdi lozinku?
    //FALI DEO SA PONOVNIM UNOSOM LOZINKE




}
