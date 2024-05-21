package com.webshop.controller;

import com.webshop.dto.*;
import com.webshop.model.*;
import com.webshop.service.*;
import jakarta.servlet.http.HttpSession;
import org.apache.coyote.BadRequestException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.*;


@CrossOrigin
@RestController
@RequestMapping(value = "/api/korisnici")            //možda izbaciti ovo iz URL-a
public class KorisnikRestController {

    @Autowired
    private KorisnikService korisnikService;

    @Autowired
    private ProdavacService prodavacService;

    @Autowired
    private KupacService kupacService;

    @Autowired
    private RecenzijaService recenzijaService;
    @Autowired
    private ProizvodService proizvodService;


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

        //pravi korisnika koji ima sva polja iz Korisnik klase
        //bez id-a zato što ga automatski generiše
        Korisnik korisnik = new Korisnik (korisnikDto.getIme(), korisnikDto.getPrezime(), korisnikDto.getKorisnickoIme(), korisnikDto.getMail(),
                korisnikDto.getBroj_telefona(), korisnikDto.getLozinka(), korisnikDto.getPotvrda_lozinke(), korisnikDto.getUloga());

        korisnikService.save(korisnik);

        Korisnik noviKorisnik= this.korisnikService.save(korisnik);


        //konstruktor nad Korisnik objektom
        KorisnikDto noviKorisnikDto = new KorisnikDto(noviKorisnik.getIme(), noviKorisnik.getPrezime(),
                noviKorisnik.getKorisnickoIme(), noviKorisnik.getMail(), noviKorisnik.getBroj_telefona(), noviKorisnik.getLozinka(),
                noviKorisnik.getPotvrda_lozinke(), noviKorisnik.getUloga());

        return new ResponseEntity<>(noviKorisnikDto, HttpStatus.CREATED);

    }


    //1.5
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto, HttpSession session){
        // proverimo da li su podaci validni
        if(loginDto.getKorisnickoIme().isEmpty() || loginDto.getLozinka().isEmpty())
            return new ResponseEntity("Neispravni podaci za logovanje!", HttpStatus.BAD_REQUEST);

        Korisnik ulogovaniKorisnik = korisnikService.login(loginDto.getKorisnickoIme(), loginDto.getLozinka());
        if (ulogovaniKorisnik == null)
            return new ResponseEntity<>("Korisnik ne postoji!", HttpStatus.NOT_FOUND);


        session.setAttribute("korisnik", ulogovaniKorisnik);

        return ResponseEntity.ok("Uspesno ste se ulogovali!");
    }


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
            return new ResponseEntity("Zabranjeno. Korisnik nije ulogovan.", HttpStatus.FORBIDDEN);

        session.invalidate();
        return new ResponseEntity("Uspesno izlogovan.", HttpStatus.OK);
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


    //ovo radi kako treba -> ispisuje format KorisnikDto
   /* @GetMapping(value= "/prikaz-profila/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<KorisnikDto> getKorisnik(@PathVariable Long id)
    {

        Optional<Korisnik> optKorisnik = this.korisnikService.findById(id);
        Korisnik korisnik = optKorisnik.get();

        //konstruktor po specifikaciji (KorisnikDto)
        KorisnikDto korisnikDto = new KorisnikDto(korisnik.getIme(), korisnik.getPrezime(), korisnik.getKorisnickoIme(),
                korisnik.getMail(), korisnik.getBroj_telefona(), korisnik.getUloga());

        if(korisnikDto==null)  {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(korisnikDto, HttpStatus.OK);
    }*/

    //tačke 2.2 i 3.2 (identične)
    @GetMapping(value= "/prikaz-profila-prodavca/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProdavacDto> getProdavac(@PathVariable Long id)
    {

        Optional<Prodavac> optProdavac = this.prodavacService.findById(id);
        Prodavac prodavac = optProdavac.get();

        //konstruktor po specifikaciji (ProdavacDto)

        ProdavacDto prodavacDto = new ProdavacDto(prodavac.getId(), prodavac.getIme(), prodavac.getPrezime(), prodavac.getKorisnickoIme(),
                prodavac.getMail(), prodavac.getBroj_telefona(), prodavac.getDatum_rodjenja(), prodavac.getProfilna_slika(),
                prodavac.getOpis(), prodavac.getUloga(), prodavac.isBlokiran(), prodavac.getProsecna_ocena());

        if(prodavacDto==null)  {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(prodavacDto, HttpStatus.OK);
    }

    @GetMapping(value= "/prikaz-profila-kupca/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<KupacDto> getKupac(@PathVariable Long id)
    {

        Optional<Kupac> optKupac = this.kupacService.findById(id);
        Kupac kupac = optKupac.get();

        /* public KupacDto(Long id, String ime, String prezime, String korisnicko_ime, String mail, String broj_telefona, LocalDate datum_rodjenja,
                    String profilna_slika, String opis, Korisnik.Uloga uloga, boolean blokiran, double prosecna_ocena)*/

        //konstruktor po specifikaciji (KorisnikDto)

        KupacDto kupacDto = new KupacDto(kupac.getId(), kupac.getIme(), kupac.getPrezime(), kupac.getKorisnickoIme(),
                kupac.getMail(), kupac.getBroj_telefona(), kupac.getDatum_rodjenja(), kupac.getProfilna_slika(),
                kupac.getOpis(), kupac.getUloga(), kupac.isBlokiran(), kupac.getProsecna_ocena());

        if(kupacDto==null)  {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(kupacDto, HttpStatus.OK);
    }

    @GetMapping(value = "prodavac/{korisnikId}/proizvodi-na-prodaju")
    public ResponseEntity<List<ProizvodDto>> proizvodiNaProdaju(@PathVariable String korisnikId) {

        Optional optionalKorisnik=korisnikService.findById(Long.parseLong(korisnikId));
        if(optionalKorisnik.isPresent()){
            Prodavac prodavac=(Prodavac) optionalKorisnik.get();
            Set<Proizvod> proizvodi_na_prodaju=prodavac.getProizvodi();
            //List<Proizvod> proizvodi=new ArrayList<>();
            List<ProizvodDto> proizvodDtos=new ArrayList<>();

            for(Proizvod proizvod : proizvodi_na_prodaju){

                ProizvodDto proizvodDto = new ProizvodDto(proizvod.getNaziv(), proizvod.getOpis(), proizvod.getKategorija(), proizvod.getCena(), proizvod.getSlika(),
                         proizvod.getTipProdaje());

                proizvodDtos.add(proizvodDto);
            }
            return new ResponseEntity<>(proizvodDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    @GetMapping(value = "kupac/{korisnikId}/kupljeni-proizvodi")
    public ResponseEntity<List<ProizvodDto>> kupljeniProizvodi(@PathVariable String korisnikId) {

        Optional optionalKorisnik=korisnikService.findById(Long.parseLong(korisnikId));

        if(optionalKorisnik.isPresent()){
            Kupac kupac=(Kupac) optionalKorisnik.get();
            Set<Proizvod> kupljeni_proizvodi=kupac.getProizvodi();
            List<ProizvodDto> proizvodDtos=new ArrayList<>();

            for(Proizvod proizvod : kupljeni_proizvodi){
                ProizvodDto proizvodDto = new ProizvodDto(proizvod.getNaziv(), proizvod.getOpis(), proizvod.getKategorija(), proizvod.getCena(), proizvod.getSlika(),
                        proizvod.getTipProdaje());

                proizvodDtos.add(proizvodDto);
            }
            return new ResponseEntity<>(proizvodDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    //FALI DEO ZA PRIKAZ RECENZIJA I ZA KUPCE I ZA PRODAVCE



    //3.6
    @PostMapping("/ocenjivanje-kupca/{korisnickoIme}")

    public  ResponseEntity<RecenzijaDto> dodajOcenuKupcu(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody RecenzijaDto
            recenzijaDto, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        Kupac kupac = kupacService.findByKorisnickoIme(korisnickoIme);

        Set<Proizvod> proizvodi_prodavca = new HashSet<>();
        proizvodi_prodavca = prijavljeniKorisnik.getProizvodi();
        boolean prodatKupcu = false;

        for(Proizvod proizvod : proizvodi_prodavca) {
            if(proizvod.getKupac().getId() == kupac.getId()){
                prodatKupcu = true;
                break;

            }
        }
        if (!prodatKupcu) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Recenzija novaRecenzija = new Recenzija();
        novaRecenzija.setOcena(recenzijaDto.getOcena());
        novaRecenzija.setKomentar(recenzijaDto.getKomentar());
        novaRecenzija.setDatumRecenzije(recenzijaDto.getDatum_recenzije());

        recenzijaService.save(novaRecenzija);

        Set<Recenzija> recenzije = new HashSet<>();
        recenzije = kupac.getRecenzije();
        recenzije.add(novaRecenzija);
        kupac.setRecenzije(recenzije);
        kupacService.save(kupac);

        RecenzijaDto recenzijaDto1 = new RecenzijaDto(novaRecenzija);
        return new ResponseEntity<>(recenzijaDto1, HttpStatus.OK);


    }


    //2.4
    @PostMapping("/ocenjivanje-prodavca/{korisnickoIme}")

    public  ResponseEntity<RecenzijaDto> dodajOcenuProdavcu(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody RecenzijaDto
            recenzijaDto, HttpSession httpSession){

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");

        /*if(prijavljeniKorisnik == null){
            return new ResponseEntity<>("Korisnik nije prijavljen",HttpStatus.UNAUTHORIZED);
        }  */

        Prodavac prodavac = prodavacService.findByKorisnickoIme(korisnickoIme);


        //ideja: id proizvoda od prodavca je isti kao id od kupljenog proizvoda kupca


        //List<Proizvod> products = proizvodService.findByKategorijaNaziv(naziv);

        Set<Proizvod> proizvodi_kupca = new HashSet<>();                             //vidi na stackoverflow ono za fetch
        proizvodi_kupca = prijavljeniKorisnik.getProizvodi();
        boolean kupioProdavac = false;

        for(Proizvod proizvod : proizvodi_kupca) {
            if(proizvod.getProdavac().getId() == prodavac.getId()){
                kupioProdavac = true;
                break;

            }
        }

        if (!kupioProdavac) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }


        Recenzija novaRecenzija = new Recenzija();
        novaRecenzija.setOcena(recenzijaDto.getOcena());
        novaRecenzija.setKomentar(recenzijaDto.getKomentar());
        novaRecenzija.setDatumRecenzije(recenzijaDto.getDatum_recenzije());

        recenzijaService.save(novaRecenzija);

        Set<Recenzija> recenzije = new HashSet<>();
        recenzije = prodavac.getRecenzije();
        recenzije.add(novaRecenzija);
        prodavac.setRecenzije(recenzije);
        prodavacService.save(prodavac);

        RecenzijaDto recenzijaDto1 = new RecenzijaDto(novaRecenzija);
        return new ResponseEntity<>(recenzijaDto1, HttpStatus.OK);


    }











}
