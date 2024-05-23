package com.webshop.controller;

import com.webshop.dto.*;
import com.webshop.model.*;
import com.webshop.repository.PonudaRepository;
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

    @Autowired
    private PrijavaProfilaService prijavaProfilaService;

    @Autowired
    private PonudaService ponudaService;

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

        if (korisnik.getUloga() == Korisnik.Uloga.ADMINISTRATOR) {
            return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
        }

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

                ProizvodDto proizvodDto=new ProizvodDto(proizvod.getNaziv(), proizvod.getOpis(),proizvod.getKategorija(), proizvod.getCena(), proizvod.getSlika(),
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
                ProizvodDto proizvodDto=new ProizvodDto(proizvod.getNaziv(), proizvod.getOpis(),proizvod.getKategorija(), proizvod.getCena(), proizvod.getSlika(),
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
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(), recenzija.getKomentar(), recenzija.getDatumRecenzije(),recenzija.getKorisnik().getId());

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
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(), recenzija.getKomentar(), recenzija.getDatumRecenzije(),recenzija.getKorisnik().getId());

                recenzijaDtos.add(recenzijaDto);
            }
            return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }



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

        //if provere da li je ocena od 1 do 5
        novaRecenzija.setOcena(recenzijaDto.getOcena());
        novaRecenzija.setKomentar(recenzijaDto.getKomentar());
        novaRecenzija.setDatumRecenzije(recenzijaDto.getDatum_recenzije());

        novaRecenzija.setProdavac(prijavljeniKorisnik);
        novaRecenzija.setKupac(kupac);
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

        novaRecenzija.setKupac(prijavljeniKorisnik);
        novaRecenzija.setProdavac(prodavac);
        recenzijaService.save(novaRecenzija);

        Set<Recenzija> recenzije = new HashSet<>();
        recenzije = prodavac.getRecenzije();
        recenzije.add(novaRecenzija);
        prodavac.setRecenzije(recenzije);
        prodavacService.save(prodavac);

        RecenzijaDto recenzijaDto1 = new RecenzijaDto(novaRecenzija);
        return new ResponseEntity<>(recenzijaDto1, HttpStatus.OK);


    }


    //3.8
    @PostMapping(value = "/podnesi-prijavu-kupac/{korisnickoIme}")
    public  ResponseEntity<PrijavaProfilaDto> prijaviProdavca(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody PrijavaProfilaDto prijavaProfilaDto, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        Kupac kupac=kupacService.findByKorisnickoIme(korisnickoIme);

        //treba proveriti da li mu je prodao proizvod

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

        PrijavaProfila prijavaProfila=new PrijavaProfila(prijavaProfilaDto.getRazlog_prijave(), prijavaProfilaDto.getDatum_podnosenja_prijave(),
                (Korisnik) prijavljeniKorisnik,  (Korisnik) kupac, PrijavaProfila.Status.PODNETA);

        PrijavaProfilaDto prijavaProfilaDto1=new PrijavaProfilaDto(prijavaProfila);
        prijavaProfilaService.save(prijavaProfila);


        List<PrijavaProfila> sve_prijave=prijavaProfilaService.findAll();
        sve_prijave.add(prijavaProfila);


        return new ResponseEntity<>(prijavaProfilaDto1, HttpStatus.OK);

    }

    //2.6
    @PostMapping(value = "/podnesi-prijavu-prodavac/{korisnickoIme}")
    public  ResponseEntity<PrijavaProfilaDto> prijaviKupca(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody PrijavaProfilaDto prijavaProfilaDto, HttpSession httpSession){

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

            return new ResponseEntity<>("Uspesno ste kupili proizvod",HttpStatus.OK);


        }

        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    @PostMapping(value = "/kupovina-proizvoda-aukcija/{proizvodId}/{ponuda}")
    public  ResponseEntity<String> kupovinaProizvodaAukcija(@PathVariable(value = "proizvodId") Long proizvodId, @PathVariable(value = "ponuda") Long ponuda,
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

                return new ResponseEntity<>("Uspesno ste dali ponudu.", HttpStatus.OK);

            }

            return new ResponseEntity<>("Morate ponuditi vecu cenu od najvece na aukciji.", HttpStatus.BAD_REQUEST);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }

    //3.7
    @GetMapping(value = "/prodavac-pregled-mojih-recenzija")
    public ResponseEntity<List<RecenzijaDto>> pregledRecenzijaProdavca(HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije
        List<RecenzijaDto>recenzijaDtos=new ArrayList<>();

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), prijavljeniKorisnik.getId())){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getDatumRecenzije(), recenzija.getOcena(),recenzija.getKomentar(),
                        recenzija.getKorisnik().getId(), recenzija.getKupac().getId());

                recenzijaDtos.add(recenzijaDto);

            }
        }

        if(recenzijaDtos.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
    }

    //2.5
    @GetMapping(value = "/kupac-pregled-mojih-recenzija")
    public ResponseEntity<List<RecenzijaDto>> pregledRecenzijaKupca(HttpSession httpSession){

        Kupac prijavljeniKorisnik = (Kupac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije
        List<RecenzijaDto>recenzijaDtos=new ArrayList<>();

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), prijavljeniKorisnik.getId())){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getDatumRecenzije(), recenzija.getOcena(),recenzija.getKomentar(),
                        recenzija.getKorisnik().getId(), recenzija.getProdavac().getId());

                recenzijaDtos.add(recenzijaDto);

            }
        }

        if(recenzijaDtos.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
    }






}
