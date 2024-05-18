package com.webshop.controller;

import com.webshop.dto.KorisnikDto;
import com.webshop.dto.LoginDto;
import com.webshop.model.Korisnik;
import com.webshop.service.KorisnikService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;


@CrossOrigin            //security feature
@RestController
@RequestMapping(value = "/api/korisnici")
public class KorisnikRestController {

    @Autowired
    private KorisnikService korisnikService;

    @GetMapping("/pocetna-stranica")
    public String welcome(){
        return "Dobrodosli na stranicu!";
    }


    @PostMapping(value = "/registracija",consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)

    public ResponseEntity<KorisnikDto> napraviKorisnika(@RequestBody KorisnikDto korisnikDto, HttpSession session) throws Exception {

        if (korisnikService.findByMail(korisnikDto.getMail()) != null) {
            throw new Exception("Adresa mora biti jedinstvena - korisnik vec postoji!");
        }

        if (korisnikService.findByKorisnickoIme(korisnikDto.getKorisnickoIme()) != null) {
            throw new Exception("Korisnicko ime vec postoji!!!");
        }

        if (!korisnikDto.getLozinka().equals(korisnikDto.getPotvrda_lozinke())) {
            throw new Exception("Neispravna lozinka!!!");
        }

        Korisnik korisnik = new Korisnik (korisnikDto.getIme(), korisnikDto.getPrezime(), korisnikDto.getKorisnickoIme(), korisnikDto.getMail(),
                korisnikDto.getBroj_telefona(), korisnikDto.getLozinka(),
                korisnikDto.getPotvrda_lozinke(), korisnikDto.getUloga());


        Korisnik noviKorisnik= this.korisnikService.save(korisnik);


        //konstruktor bez korisnickog id-a i uloge
        KorisnikDto noviKorisnikDto = new KorisnikDto(noviKorisnik.getIme(), noviKorisnik.getPrezime(),
                noviKorisnik.getKorisnickoIme(), noviKorisnik.getMail(), noviKorisnik.getBroj_telefona(), noviKorisnik.getLozinka(), noviKorisnik.getDatum_rodjenja(),
                noviKorisnik.getProfilna_slika(), noviKorisnik.getOpis(), noviKorisnik.isBlokiran());


        // videti sta da prosledjujemo korisniku !!!

        return new ResponseEntity<>(noviKorisnikDto, HttpStatus.CREATED);

    }

    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto, HttpSession session){
        // proverimo da li su podaci validni
        if(loginDto.getKorisnickoIme().isEmpty() || loginDto.getLozinka().isEmpty())
            return new ResponseEntity("Neispravni podaci za logovanje!", HttpStatus.BAD_REQUEST);

        Korisnik ulogovaniKorisnik = korisnikService.login(loginDto.getKorisnickoIme(), loginDto.getLozinka());
        if (ulogovaniKorisnik == null)
            return new ResponseEntity<>("Korisnik ne postoji!", HttpStatus.NOT_FOUND);


        session.setAttribute("korisnik", ulogovaniKorisnik);

        return ResponseEntity.ok("{}");
    }

        //da li umesto ovoga treba izbor uloge?
        //PostMapping
    @GetMapping("/dobavljanjeUloge")
    public ResponseEntity<String> getUserRole(HttpSession session) {
        Korisnik korisnik = (Korisnik) session.getAttribute("korisnik");
        if (korisnik == null) {
            return new ResponseEntity<>("Korisnik nije ulogovan!", HttpStatus.UNAUTHORIZED);
        }

        // Dobavljanje uloge korisnika
        String userRole = korisnik.getUloga().toString(); // Pretpostavka da uloga korisnika ima toString() metodu

        return ResponseEntity.ok(userRole);
    }

    @PostMapping("/logout")
    public ResponseEntity Logout(HttpSession session){
        Korisnik ulogovaniKorisnik = (Korisnik) session.getAttribute("korisnik");

        if (ulogovaniKorisnik == null)
            return new ResponseEntity("Zabranjeno.", HttpStatus.FORBIDDEN);

        session.invalidate();
        return new ResponseEntity("Uspesno izlogan.", HttpStatus.OK);
    }

    @PostMapping("/potvrda-lozinke")
    public ResponseEntity<String> potvrdiLozinku(@RequestBody LoginDto loginDTO,  HttpSession session) {
        // Provera da li je korisnik prijavljen
        Korisnik prijavljeniKorisnik = (Korisnik) session.getAttribute("korisnik");
        if (prijavljeniKorisnik == null) {
            return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
        }

        // Provera da li je uneta trenutna lozinka ispravna
        String trenutnaLozinka = loginDTO.getLozinka();
        if (!trenutnaLozinka.equals(prijavljeniKorisnik.getLozinka())) {
            return new ResponseEntity<>("Trenutna lozinka nije ispravna!", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>("Ispravna lozinka!", HttpStatus.OK);

    }


    @GetMapping(value= "/prikaz-profila/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<KorisnikDto> getKorisnik(@PathVariable Long id)
    {

        Optional<Korisnik> optKorisnik = this.korisnikService.findById(id);
        Korisnik korisnik = optKorisnik.get();

        //konstruktor sa svim
        KorisnikDto korisnikDto = new KorisnikDto(korisnik.getLozinka(), korisnik.getId(), korisnik.getIme(), korisnik.getPrezime(), korisnik.getKorisnickoIme(),
                korisnik.getMail(), korisnik.getBroj_telefona(), korisnik.getDatum_rodjenja(), korisnik.getProfilna_slika(), korisnik.getOpis(), korisnik.getUloga(),
                korisnik.isBlokiran());

        if(korisnikDto==null)  {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(korisnikDto, HttpStatus.OK);
    }


    //tacke 1.1, 1.2, 1.3
    //Proizvod Dto
    //Kategorija Dto


}
