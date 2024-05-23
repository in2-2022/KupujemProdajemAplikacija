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

@RestController
//@RequestMapping(value = "/api/prodavci")
public class ProdavacRestController {

    @Autowired
    private ProdavacService prodavacService;

    @Autowired
    private KorisnikService korisnikService;

    @Autowired
    private ProizvodService proizvodService;

    @Autowired
    private RecenzijaService recenzijaService;

    @Autowired
    private KupacService kupacService;

    @Autowired
    private KategorijaService kategorijaService;

    @Autowired
    private PrijavaProfilaService prijavaProfilaService;

    @Autowired
    private PonudaService ponudaService;

    @Autowired
    private EmailService emailService;




    //3.3
    @PostMapping(value = "/api/dodavanje-proizvoda")
    public ResponseEntity<?> dodajProizvod(@RequestBody ProizvodDto proizvodDto, HttpSession httpSession) {

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik!=null && prijavljeniKorisnik.getUloga().equals(Korisnik.Uloga.PRODAVAC)){
            Proizvod proizvod=new Proizvod(proizvodDto.getNaziv(), proizvodDto.getOpis(), proizvodDto.getSlika(), proizvodDto.getCena(),proizvodDto.getTipProdaje(),
                    proizvodDto.getDatum_objavljivanja());

            Kategorija novaKategorija=proizvodDto.getKategorija();
            if(novaKategorija==null){
                 novaKategorija =new Kategorija();
                novaKategorija.setNaziv(proizvod.getKategorija().getNaziv());
                kategorijaService.save(novaKategorija);
            }
            proizvod.setKategorija(novaKategorija);
            proizvod.setProdavac(prijavljeniKorisnik);
            proizvodService.save(proizvod);

            ProizvodDto proizvodDto1=new ProizvodDto(proizvod);

            return new ResponseEntity<>(proizvodDto1,HttpStatus.OK);

        }
        return new ResponseEntity<>(HttpStatus.FORBIDDEN);


    }

    //3.4
    @PostMapping(value = "/api/kraj-aukcije/{proizvodId}")
    public  ResponseEntity<String> krajAukcije(@PathVariable(value = "proizvodId") Long proizvodId, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        Proizvod proizvod=proizvodService.getById(proizvodId);

        if (!prijavljeniKorisnik.getUloga().equals(Korisnik.Uloga.PRODAVAC)) {
            return new ResponseEntity<>("Prijavljeni korisnik nije prodavac",HttpStatus.UNAUTHORIZED);
        }
        if (proizvod == null) {
            return new ResponseEntity<>("Proizvod nije pronadjen",HttpStatus.NOT_FOUND);
        }

        if(proizvod.getTipProdaje()==Proizvod.TipProdaje.AUKCIJA && !proizvod.getPonude().isEmpty()  && !proizvod.isProdat()){
            Ponuda najvecaPonuda=ponudaService.pronadjiNajvecuPonudu();
            proizvod.setKupac(najvecaPonuda.getKupac());
            Prodavac prodavac=proizvod.getProdavac();
            Kupac kupac=proizvod.getKupac();
            prodavac.getProizvodi().remove(proizvod);
            kupac.getProizvodi().add(proizvod);
            proizvod.setProdat(true);
            prodavacService.save(prodavac);
            kupacService.save(kupac);

            Set<Ponuda> ponude_proizvod=proizvod.getPonude();
            for(Ponuda ponuda:ponude_proizvod){
                Kupac kupac1=ponuda.getKupac();
                String kupac1Email=kupac1.getMail();
                emailService.aukcijaJeZavrsenaKupci(kupac1Email, proizvodId, kupac.getId());

            }

            emailService.aukcijaJeZavrsenaProdavac(prodavac.getMail(), proizvodId, kupac.getId());



            return new ResponseEntity<>("Aukcija je zavrsena",HttpStatus.OK);





        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }

    //3.5
    @PutMapping(value = "/api/azuriraj-proizvod/{id}")
    public ResponseEntity<ProizvodDto> azurirajProizvod(@PathVariable Long id, @RequestBody ProizvodDto proizvodDto, HttpSession httpSession) {

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        Proizvod proizvod=proizvodService.getById(id);

        //treba proveriti da li je bas taj proizvod od prodavca?

        if(proizvod==null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        if(proizvod.getTipProdaje()== Proizvod.TipProdaje.AUKCIJA  && proizvod.getPonude().isEmpty()) {
            proizvod.setCena(proizvodDto.getCena());
            proizvod.setOpis(proizvodDto.getOpis());
            proizvod.setSlika(proizvodDto.getSlika());
            proizvod.setNaziv(proizvodDto.getNaziv());
            proizvod.setKategorija(proizvodDto.getKategorija());
            proizvod.setTip_prodaje(proizvodDto.getTipProdaje());
            proizvod.setDatum_objavljivanja(proizvodDto.getDatum_objavljivanja());
            proizvod.setProdat(proizvodDto.isProdat());

            proizvodService.save(proizvod);

            proizvodDto=new ProizvodDto(proizvod);
            return new ResponseEntity<>(proizvodDto, HttpStatus.OK);
           // if(proizvod.getTipProdaje()==Proizvod.TipProdaje.FIKSNA_CENA && proizvod.getPonude().isEmpty())
        }else  if(proizvod.getTipProdaje()==Proizvod.TipProdaje.FIKSNA_CENA){
            proizvod.setCena(proizvodDto.getCena());
            proizvod.setOpis(proizvodDto.getOpis());
            proizvod.setSlika(proizvodDto.getSlika());
            proizvod.setNaziv(proizvodDto.getNaziv());
            proizvod.setKategorija(proizvodDto.getKategorija());
            proizvod.setTip_prodaje(proizvodDto.getTipProdaje());
            proizvod.setDatum_objavljivanja(proizvodDto.getDatum_objavljivanja());
            proizvod.setProdat(proizvodDto.isProdat());

            proizvodService.save(proizvod);

            proizvodDto=new ProizvodDto(proizvod);
            return new ResponseEntity<>(proizvodDto, HttpStatus.OK);

        }
        return new ResponseEntity<>(HttpStatus.BAD_REQUEST);



    }

    //izlazi 404, nije dobar deo sa trazenjem proizvoda
    //3.6
    @PostMapping("/api/dodaj-ocenu/{korisnickoIme}")
    public  ResponseEntity<RecenzijaDto> dodajOcenu(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody RecenzijaDto recenzijaDto, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

      /*  if(prijavljeniKorisnik == null){
            return new ResponseEntity<>("Korisnik nije prijavljen",HttpStatus.UNAUTHORIZED);
        }  */

        Kupac kupac=kupacService.findByKorisnickoIme(korisnickoIme);


        Set<Proizvod> proizvodi_prodavca=new HashSet<>();   //vidi na stackoverflow ono za fetch
         proizvodi_prodavca=prijavljeniKorisnik.getProizvodi();
        for(Proizvod proizvod:proizvodi_prodavca) {
            if(proizvod.getKupac()!=kupac){
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        }

        Recenzija novaRecenzija=new Recenzija();
        novaRecenzija.setOcena(recenzijaDto.getOcena());
        novaRecenzija.setKomentar(recenzijaDto.getKomentar());
        novaRecenzija.setDatum_recenzije(recenzijaDto.getDatum_recenzije());
        recenzijaService.save(novaRecenzija);

        Set<Recenzija> recenzije=new HashSet<>();
        recenzije=kupac.getRecenzije();
        recenzije.add(novaRecenzija);
        kupac.setRecenzije(recenzije);
        kupacService.save(kupac);

        RecenzijaDto recenzijaDto1=new RecenzijaDto(novaRecenzija);
        return new ResponseEntity<>(recenzijaDto1, HttpStatus.OK);


    }




    //3.7
    @GetMapping(value = "/api/prodavac-pregled-mojih-recenzija")
    public ResponseEntity<List<RecenzijaDto>> pregledRecenzija(HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije
        List<RecenzijaDto>recenzijaDtos=new ArrayList<>();

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), prijavljeniKorisnik.getId())){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getDatum_recenzije(), recenzija.getOcena(),recenzija.getKomentar(),
                        recenzija.getKorisnik().getId(), recenzija.getKupac().getId());

                recenzijaDtos.add(recenzijaDto);

            }
        }

        if(recenzijaDtos.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
    }

    @GetMapping(value = "/api/pregled-recenzija-kupca/{id}")
    public ResponseEntity<List<RecenzijaDto>> pregledRecenzijaKupca(@PathVariable("id") Long id, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije

        List<RecenzijaDto>recenzijeProdavca=new ArrayList<>();  //sve recenzije koje je dao prodavac
        List<RecenzijaDto>recenzijeKupca=new ArrayList<>();  //sve recenzije koje je dao kupac

        Kupac kupac=kupacService.getById(id);

        boolean daoMuJeRecenzije=false;

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), prijavljeniKorisnik.getId())){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getDatum_recenzije(), recenzija.getOcena(),recenzija.getKomentar(),
                        recenzija.getKorisnik().getId(), recenzija.getKupac().getId());
                recenzijeProdavca.add(recenzijaDto);
            }
        }

        for(RecenzijaDto r:recenzijeProdavca) {
            if(Objects.equals(r.getKorisnik_kome_je_data_recenzijaId(), kupac.getId())){
                daoMuJeRecenzije=true;
                break;
            }
        }

        if(!daoMuJeRecenzije){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), kupac.getId())){
                RecenzijaDto recenzijaDto1=new RecenzijaDto(recenzija.getDatum_recenzije(), recenzija.getOcena(),recenzija.getKomentar(),
                        recenzija.getKorisnik().getId(), recenzija.getProdavac().getId());
                recenzijeKupca.add(recenzijaDto1);
            }
        }

        if(recenzijeKupca.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(recenzijeKupca, HttpStatus.OK);



    }




    //3.8
    @PostMapping(value = "/api/podnesi-prijavu/kupac/{korisnickoIme}")
    public  ResponseEntity<PrijavaProfilaDto> prijaviKupca(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody PrijavaProfilaDto prijavaProfilaDto, HttpSession httpSession){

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


}
