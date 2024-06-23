package com.webshop.controller;

import com.webshop.dto.*;
import com.webshop.model.*;
import com.webshop.service.*;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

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

    @Autowired
    private PrijavaProfilaService prijavaProfilaService;

    @Autowired
    private PonudaService ponudaService;

    @Autowired
    private EmailService emailService;

    @GetMapping
    public ResponseEntity<List<KorisnikDto>> getKorisnici(HttpSession session){
        List<Korisnik> korisnikList = korisnikService.findAll();

        Korisnik prijavljeniKorisnik = (Korisnik) session.getAttribute("korisnik");
        if(prijavljeniKorisnik == null) {
            System.out.println("Nema sesije");
        } else {
            System.out.println(prijavljeniKorisnik);
        }

        List<KorisnikDto> dtos = new ArrayList<>();
        for(Korisnik korisnik : korisnikList){
            KorisnikDto dto = new KorisnikDto(korisnik);
            dtos.add(dto);
        }
        return ResponseEntity.ok(dtos);
    }

    @GetMapping("/pocetna-stranica")
    public String welcome(){
        return "Dobrodosli na stranicu!";
    }


    @PostMapping(value = "/registracija",consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)

    public ResponseEntity<KorisnikDto> napraviKorisnika(@RequestBody KorisnikRegistracijaDto korisnikRegistracijaDto, HttpSession session)
            throws Exception {

        if (korisnikService.findByMail(korisnikRegistracijaDto.getMail()) != null) {
            throw new Exception("Adresa mora biti jedinstvena - korisnik vec postoji!");
        }

        if (korisnikService.findByKorisnickoIme(korisnikRegistracijaDto.getKorisnickoIme()) != null) {
            throw new Exception("Korisnicko ime vec postoji!!!");
        }

        if (!korisnikRegistracijaDto.getLozinka().equals(korisnikRegistracijaDto.getPotvrda_lozinke())) {
            throw new Exception("Neispravna lozinka!!!");
        }

        Korisnik korisnik;

        if (korisnikRegistracijaDto.getUloga() == Korisnik.Uloga.KUPAC) {
            korisnik = new Kupac(
                    korisnikRegistracijaDto.getIme(),
                    korisnikRegistracijaDto.getPrezime(),
                    korisnikRegistracijaDto.getKorisnickoIme(),
                    korisnikRegistracijaDto.getMail(),
                    korisnikRegistracijaDto.getBroj_telefona(),
                    korisnikRegistracijaDto.getLozinka(),
                    korisnikRegistracijaDto.getPotvrda_lozinke(),
                    korisnikRegistracijaDto.getUloga()
            );
        } else if (korisnikRegistracijaDto.getUloga() == Korisnik.Uloga.PRODAVAC) {
            korisnik = new Prodavac(
                    korisnikRegistracijaDto.getIme(),
                    korisnikRegistracijaDto.getPrezime(),
                    korisnikRegistracijaDto.getKorisnickoIme(),
                    korisnikRegistracijaDto.getMail(),
                    korisnikRegistracijaDto.getBroj_telefona(),
                    korisnikRegistracijaDto.getLozinka(),
                    korisnikRegistracijaDto.getPotvrda_lozinke(),
                    korisnikRegistracijaDto.getUloga()
            );
        } else if (korisnikRegistracijaDto.getUloga() == Korisnik.Uloga.ADMINISTRATOR) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        } else {
            throw new Exception("Invalid user role!");
        }

        Korisnik noviKorisnik = korisnikService.save(korisnik);

        KorisnikDto noviKorisnikDto = new KorisnikDto(
                noviKorisnik.getId(),
                noviKorisnik.getIme(),
                noviKorisnik.getPrezime(),
                noviKorisnik.getKorisnickoIme(),
                noviKorisnik.getMail(),
                noviKorisnik.getBroj_telefona(),
                noviKorisnik.getLozinka(),
                noviKorisnik.getPotvrda_lozinke(),
                noviKorisnik.getUloga()
        );

        return new ResponseEntity<>(noviKorisnikDto, HttpStatus.CREATED);

    }


    //1.5
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestBody LoginDto loginDto, HttpSession session){

        // proverimo da li je korisnik već ulogovan

        Korisnik currentUser = (Korisnik) session.getAttribute("korisnik");
        if (currentUser != null && currentUser.getKorisnickoIme().equals(loginDto.getKorisnickoIme()) &&
                currentUser.getLozinka().equals(loginDto.getLozinka()) ) {
            return new ResponseEntity<>("Vec ste ulogovani!", HttpStatus.FORBIDDEN);
        }

        // proverimo da li su podaci validni
        if(loginDto.getKorisnickoIme() == null || loginDto.getLozinka() == null)
            return new ResponseEntity("Neispravni podaci za logovanje!", HttpStatus.BAD_REQUEST);

        Korisnik ulogovaniKorisnik = korisnikService.login(loginDto.getKorisnickoIme(), loginDto.getLozinka());
        if (ulogovaniKorisnik == null)
            return new ResponseEntity<>("Korisnik ne postoji!", HttpStatus.NOT_FOUND);

        if (ulogovaniKorisnik.isBlokiran() == true) {
            return new ResponseEntity<>("Korisnik je blokiran!", HttpStatus.NOT_FOUND);
        }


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

    @PutMapping(value = "/azuriranje-profila")
    public ResponseEntity<String> azuriranjeProfila(@RequestBody KorisnikAzuriranjeDto korisnikAzuriranjeDto, HttpSession httpSession) {

        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        if (prijavljeniKorisnik.getUloga() == Korisnik.Uloga.PRODAVAC || prijavljeniKorisnik.getUloga() == Korisnik.Uloga.KUPAC) {
            if (prijavljeniKorisnik == null) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            prijavljeniKorisnik.setDatum_rodjenja(korisnikAzuriranjeDto.getDatum_rodjenja());
            prijavljeniKorisnik.setProfilna_slika(korisnikAzuriranjeDto.getProfilna_slika());
            prijavljeniKorisnik.setOpis(korisnikAzuriranjeDto.getOpis());
            prijavljeniKorisnik.setUloga(korisnikAzuriranjeDto.getUloga());
            prijavljeniKorisnik.setIme(korisnikAzuriranjeDto.getIme());
            prijavljeniKorisnik.setPrezime(korisnikAzuriranjeDto.getPrezime());
            prijavljeniKorisnik.setBroj_telefona(korisnikAzuriranjeDto.getBroj_telefona());
            prijavljeniKorisnik.setKorisnickoIme(korisnikAzuriranjeDto.getKorisnickoIme());
            prijavljeniKorisnik.setMail(korisnikAzuriranjeDto.getMail());
            prijavljeniKorisnik.setLozinka(korisnikAzuriranjeDto.getLozinka());

            // cuvamo izmenjenog korisnika u bazi podataka
            korisnikService.save(prijavljeniKorisnik);
            return new ResponseEntity<>("Profil uspešno ažuriran!", HttpStatus.OK);
        }
        return new ResponseEntity(HttpStatus.FORBIDDEN);

    }

    @GetMapping(value= "/prijavljeni-korisnik", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<KorisnikAzuriranjeDto> prijavljeniKorisnik(HttpSession httpSession)
    {

        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        KorisnikAzuriranjeDto korisnikDto= new KorisnikAzuriranjeDto(prijavljeniKorisnik.getIme(), prijavljeniKorisnik.getPrezime(), prijavljeniKorisnik.getKorisnickoIme(),
                prijavljeniKorisnik.getMail(), prijavljeniKorisnik.getBroj_telefona(), prijavljeniKorisnik.getLozinka(), prijavljeniKorisnik.getPotvrda_lozinke(),
                prijavljeniKorisnik.getDatum_rodjenja(), prijavljeniKorisnik.getProfilna_slika(), prijavljeniKorisnik.getOpis(), prijavljeniKorisnik.getUloga());


        if(korisnikDto==null)  {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(korisnikDto, HttpStatus.OK);
    }


    //tačke 2.2 i 3.2 (identične)
    @GetMapping(value= "/prikaz-profila-prodavca/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProdavacDto> getProdavac(@PathVariable Long id)
    {

        Optional<Prodavac> optProdavac = this.prodavacService.findById(id);

        if (optProdavac.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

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

        Optional<Kupac> optKupac = kupacService.findById(id);

        if (optKupac.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        Kupac kupac = optKupac.get();

        //konstruktor po specifikaciji (KorisnikDto)

        KupacDto kupacDto = new KupacDto(kupac.getId(), kupac.getIme(), kupac.getPrezime(), kupac.getKorisnickoIme(),
                kupac.getMail(), kupac.getBroj_telefona(), kupac.getDatum_rodjenja(), kupac.getProfilna_slika(),
                kupac.getOpis(), kupac.getUloga(), kupac.isBlokiran(), kupac.getProsecna_ocena());

        if(kupacDto==null)  {
            return new ResponseEntity<>(HttpStatus.NOT_ACCEPTABLE);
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

                ProizvodDto proizvodDto=new ProizvodDto(proizvod.getNaziv(), proizvod.getOpis(), proizvod.getSlika(),  proizvod.getCena(), proizvod.getKategorija(),
                         proizvod.getTipProdaje(), proizvod.getDatum_objavljivanja(), proizvod.isProdat());

                if (!proizvod.isProdat()) {
                    proizvodDtos.add(proizvodDto);}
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
                ProizvodDto proizvodDto=new ProizvodDto(proizvod.getNaziv(), proizvod.getOpis(), proizvod.getSlika(), proizvod.getCena(), proizvod.getKategorija(),
                        proizvod.getTipProdaje(), proizvod.getDatum_objavljivanja(), proizvod.isProdat());



                proizvodDtos.add(proizvodDto);
            }
            return new ResponseEntity<>(proizvodDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }


    @GetMapping(value = "/prodavac-recenzije-od-korisnika/{korisnikId}")
    public ResponseEntity<List<RecenzijaDto>> recenzijeProdavac(@PathVariable String korisnikId) {

        Optional optionalKorisnik = korisnikService.findById(Long.parseLong(korisnikId));

        if(optionalKorisnik.isPresent()){
            Prodavac prodavac=(Prodavac) optionalKorisnik.get();
            Set<Recenzija> recenzije=prodavac.getRecenzije();
            List<RecenzijaDto> recenzijaDtos=new ArrayList<>();

            for(Recenzija recenzija : recenzije){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(), recenzija.getKomentar(), recenzija.getDatumRecenzije(),recenzija.getKorisnik().getId(),
                        prodavac.getId());

                recenzijaDtos.add(recenzijaDto);
            }
            return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @GetMapping(value = "/kupac-recenzije-od-korisnika/{korisnikId}")
    public ResponseEntity<List<RecenzijaDto>> recenzijeKupac(@PathVariable String korisnikId) {

        Optional optionalKorisnik=korisnikService.findById(Long.parseLong(korisnikId));

        if(optionalKorisnik.isPresent()){
            Kupac kupac=(Kupac) optionalKorisnik.get();
            Set<Recenzija> recenzije=kupac.getRecenzije();
            List<RecenzijaDto> recenzijaDtos=new ArrayList<>();

            for(Recenzija recenzija : recenzije){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(), recenzija.getKomentar(), recenzija.getDatumRecenzije(),recenzija.getKorisnik().getId(),
                        kupac.getId());

                recenzijaDtos.add(recenzijaDto);
            }
            return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }




    //2.3
    @PostMapping(value = "/kupovina-proizvoda-fiksna/{proizvodId}")
    public  ResponseEntity<String> kupovinaProizvodaFiksna(@PathVariable(value = "proizvodId") Long proizvodId, HttpSession httpSession){

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");
        Proizvod proizvod = proizvodService.getById(proizvodId);

        if (!prijavljeniKorisnik.getUloga().equals(Korisnik.Uloga.KUPAC)) {
            return new ResponseEntity<>("Prijavljeni korisnik nije kupac",HttpStatus.UNAUTHORIZED);
        }

        if (proizvod == null) {
            return new ResponseEntity<>("Proizvod nije pronadjen",HttpStatus.NOT_FOUND);
        }

        if(proizvod.getTipProdaje()==Proizvod.TipProdaje.FIKSNA_CENA){

            Prodavac prodavac = proizvod.getProdavac();
            prodavac.getProizvodi().remove(proizvod);

            Kupac kupac = kupacService.findByKorisnickoIme(prijavljeniKorisnik.getKorisnickoIme());
            proizvod.setKupac(kupac);
            kupac.getProizvodi().add(proizvod);

            proizvod.setProdat(true);
            prodavacService.save(prodavac);
            kupacService.save(kupac);

            String emailKupac=kupac.getMail();
            String emailProdavac=prodavac.getMail();

            emailService.kupljenFiksna(emailKupac,proizvodId);
            emailService.prodatFiksna(emailProdavac, proizvodId, kupac.getId());

            return new ResponseEntity<>("Uspesno ste kupili proizvod",HttpStatus.OK);


        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping(value = "/kupovina-proizvoda-aukcija/{proizvodId}/{ponuda}")
    public  ResponseEntity<String> kupovinaProizvodaAukcija(@PathVariable(value = "proizvodId") Long proizvodId, @PathVariable(value = "ponuda") double ponuda,
                                                            HttpSession httpSession){
        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");
        Proizvod proizvod = proizvodService.getById(proizvodId);

        if (!prijavljeniKorisnik.getUloga().equals(Korisnik.Uloga.KUPAC)) {
            return new ResponseEntity<>("Prijavljeni korisnik nije kupac",HttpStatus.UNAUTHORIZED);
        }

        if (proizvod == null) {
            return new ResponseEntity<>("Proizvod nije pronadjen",HttpStatus.NOT_FOUND);
        }

        if(proizvod.getTipProdaje()==Proizvod.TipProdaje.AUKCIJA && !proizvod.isProdat() && !proizvod.getPonude().isEmpty()) {

            Ponuda najvecaPonuda = ponudaService.pronadjiNajvecuPonudu();

            if (ponuda > najvecaPonuda.getCena()) {

                String emailProdavac=proizvod.getProdavac().getMail();
                emailService.prodavacNovaCena(emailProdavac, proizvodId, ponuda);

                return new ResponseEntity<>("Uspesno ste dali ponudu.", HttpStatus.OK);

            }

            return new ResponseEntity<>("Morate ponuditi vecu cenu od najvece na aukciji.", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }




}
