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


    //3.1
    @PostMapping(value="/api/azuriranje-profila")  //da li post ili put
    public ResponseEntity<String> azuriranjeProfila( @RequestBody ProdavacDto prodavacDto, HttpSession httpSession) {

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

        //ovo treba da ide u korisnikRest
        if(prijavljeniKorisnik.getUloga()==Korisnik.Uloga.PRODAVAC  || prijavljeniKorisnik.getUloga()==Korisnik.Uloga.KUPAC) {
            if (prijavljeniKorisnik== null) {
                return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
            }

            LoginDto loginDto = new LoginDto(prijavljeniKorisnik.getKorisnickoIme(), prijavljeniKorisnik.getLozinka());
            String trenutnaLozinka = loginDto.getLozinka();
            if (!trenutnaLozinka.equals(prijavljeniKorisnik.getLozinka())) {
                return new ResponseEntity<>("Trenutna lozinka nije ispravna!", HttpStatus.BAD_REQUEST);
            }

            prijavljeniKorisnik.setDatum_rodjenja(prodavacDto.getDatum_rodjenja());
            prijavljeniKorisnik.setProfilna_slika(prodavacDto.getProfilna_slika());
            prijavljeniKorisnik.setOpis(prodavacDto.getOpis());
            prijavljeniKorisnik.setUloga(prodavacDto.getUloga());
            prijavljeniKorisnik.setIme(prodavacDto.getIme());
            prijavljeniKorisnik.setPrezime(prodavacDto.getPrezime());
            prijavljeniKorisnik.setBroj_telefona(prodavacDto.getBr_telefona());
            prijavljeniKorisnik.setKorisnickoIme(prodavacDto.getKorisnicko_ime());
            prijavljeniKorisnik.setMail(prodavacDto.getMail());
            prijavljeniKorisnik.setLozinka(prodavacDto.getLozinka());

            // provera da li je uneta nova lozinka i azuriranje lozinke ako je uneta
            String novaLozinka = prodavacDto.getLozinka();
            if (!novaLozinka.isEmpty()) {
                prijavljeniKorisnik.setLozinka(novaLozinka);
            }

            // cuvamo izmenjenog korisnika u bazi podataka
            korisnikService.save(prijavljeniKorisnik);

            return new ResponseEntity<>("Profil uspešno ažuriran!", HttpStatus.OK);

        }
        return new ResponseEntity(HttpStatus.FORBIDDEN);
    }


    //3.2
    //radi
    @GetMapping(value = "/api/pretraga-po-imenu",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<KorisnikDto>> pretragaPoImenu(@RequestParam(value = "ime") String ime, @RequestParam(value = "prezime") String prezime) {

        List<Korisnik> korisnici=new ArrayList<Korisnik>();
        korisnici=korisnikService.findByImeAndPrezime(ime, prezime);

        List<KorisnikDto> korisnikDtos=new ArrayList<KorisnikDto>();


        for (Korisnik korisnik : korisnici) {
            KorisnikDto korisnikDto=new KorisnikDto(korisnik.getId(), korisnik.getIme(), korisnik.getPrezime(),korisnik.getMail(),korisnik.getBroj_telefona(),
                    korisnik.getDatum_rodjenja(), korisnik.getProfilna_slika(),korisnik.getOpis(), korisnik.getUloga(),korisnik.isBlokiran());

            korisnikDtos.add(korisnikDto);
        }

        if(korisnikDtos.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(korisnikDtos, HttpStatus.OK);

        //da li ima smisla praviti poseban endpoint za prosecnu ocenu
        //napraviti dva razlicita endpointa za kupca i za prodavca da bi se videla prosecna ocena?

    }

    //radi
  /* @GetMapping(value = "/api/prikaz-profila/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<KorisnikDto> prikazProfila(@PathVariable Long id) {

        Optional<Korisnik> optionalKorisnik=korisnikService.findById(id);
        Korisnik korisnik=optionalKorisnik.get();

        KorisnikDto korisnikDto=new KorisnikDto(korisnik.getId(), korisnik.getIme(), korisnik.getPrezime(), korisnik.getMail(), korisnik.getBroj_telefona(), korisnik.getDatum_rodjenja(),
                korisnik.getProfilna_slika(), korisnik.getOpis(), korisnik.getUloga(), korisnik.isBlokiran());

       if (korisnikDto == null) {
           return new ResponseEntity<>(HttpStatus.NOT_FOUND);
       }

        return new ResponseEntity<>(korisnikDto, HttpStatus.OK);


   }   */

    @GetMapping(value = "/api/prodavac/{id}/prikaz-profila",  produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProdavacDto> prikazProfilaProdavca(@PathVariable Long id) {

        Optional<Prodavac> optionalKorisnik=prodavacService.findById(id);
        Prodavac prodavac=optionalKorisnik.get();

        ProdavacDto prodavacDto=new ProdavacDto(prodavac.getId(), prodavac.getIme(), prodavac.getPrezime(), prodavac.getKorisnickoIme(),
                prodavac.getMail(), prodavac.getBroj_telefona(), prodavac.getDatum_rodjenja(), prodavac.getProfilna_slika(),
                prodavac.getOpis(), prodavac.getUloga(), prodavac.isBlokiran(), prodavac.getProsecna_ocena());

        if (prodavacDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(prodavacDto, HttpStatus.OK);


    }

    @GetMapping(value = "/api/kupac/{id}/prikaz-profila",  produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<KupacDto> prikazProfilaKupca(@PathVariable Long id) {

        Optional<Kupac> optionalKorisnik=kupacService.findById(id);
        Kupac kupac=optionalKorisnik.get();

        KupacDto kupacDto=new KupacDto(kupac.getId(), kupac.getIme(), kupac.getPrezime(), kupac.getKorisnickoIme(),
                kupac.getMail(), kupac.getBroj_telefona(), kupac.getDatum_rodjenja(), kupac.getProfilna_slika(),
                kupac.getOpis(), kupac.getUloga(), kupac.isBlokiran(), kupac.getProsecna_ocena());

        if (kupacDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(kupacDto, HttpStatus.OK);


    }

//radi
   @GetMapping(value = "/api/prodavac/{korisnikId}/proizvodi-na-prodaju")
   public ResponseEntity<List<ProizvodDto>> proizvodiNaProdaju(@PathVariable String korisnikId) {

        Optional optionalKorisnik=korisnikService.findById(Long.parseLong(korisnikId));

        if(optionalKorisnik.isPresent()){
            Prodavac prodavac=(Prodavac) optionalKorisnik.get();
            Set<Proizvod> proizvodi_na_prodaju=prodavac.getProizvodi();
            //List<Proizvod> proizvodi=new ArrayList<>();
            List<ProizvodDto> proizvodDtos=new ArrayList<>();

            for(Proizvod proizvod : proizvodi_na_prodaju){
                ProizvodDto proizvodDto=new ProizvodDto(proizvod.getNaziv(), proizvod.getOpis(), proizvod.getSlika(), proizvod.getCena(),
                        proizvod.getKategorija(), proizvod.getTipProdaje(), proizvod.getDatum_objavljivanja(), proizvod.isProdat());

                proizvodDtos.add(proizvodDto);
            }
            return new ResponseEntity<>(proizvodDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
   }

   //radi
    @GetMapping(value = "/api/kupac/{korisnikId}/kupljeni-proizvodi")
    public ResponseEntity<List<ProizvodDto>> kupljeniProizvodi(@PathVariable String korisnikId) {

        Optional optionalKorisnik=korisnikService.findById(Long.parseLong(korisnikId));

        if(optionalKorisnik.isPresent()){
            Kupac kupac=(Kupac) optionalKorisnik.get();
            Set<Proizvod> kupljeni_proizvodi=kupac.getProizvodi();
            //List<Proizvod> proizvodi=new ArrayList<>();
            List<ProizvodDto> proizvodDtos=new ArrayList<>();

            for(Proizvod proizvod : kupljeni_proizvodi){
                ProizvodDto proizvodDto=new ProizvodDto(proizvod.getNaziv(), proizvod.getOpis(), proizvod.getSlika(), proizvod.getCena(),
                        proizvod.getKategorija(), proizvod.getTipProdaje(), proizvod.getDatum_objavljivanja(), proizvod.isProdat());

                proizvodDtos.add(proizvodDto);
            }
            return new ResponseEntity<>(proizvodDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
    //ovo nesto kao radi ali mislim da treba json ignore
    @GetMapping(value = "/api/prodavac/{korisnikId}/recenzije-od-korisnika")
    public ResponseEntity<List<RecenzijaDto>> recenzijeProdavac(@PathVariable String korisnikId) {

        Optional optionalKorisnik=korisnikService.findById(Long.parseLong(korisnikId));

        if(optionalKorisnik.isPresent()){
            Prodavac prodavac=(Prodavac) optionalKorisnik.get();
            Set<Recenzija> recenzije=prodavac.getRecenzije();
            List<RecenzijaDto> recenzijaDtos=new ArrayList<>();

            for(Recenzija recenzija : recenzije){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(), recenzija.getKomentar(), recenzija.getDatumRecenzije(),recenzija.getKorisnik());

                recenzijaDtos.add(recenzijaDto);
            }
            return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }
//ovo isto
    @GetMapping(value = "/api/kupac/{korisnikId}/recenzije-od-korisnika")
    public ResponseEntity<List<RecenzijaDto>> recenzijeKupac(@PathVariable String korisnikId) {

        Optional optionalKorisnik=korisnikService.findById(Long.parseLong(korisnikId));

        if(optionalKorisnik.isPresent()){
            Kupac kupac=(Kupac) optionalKorisnik.get();
            Set<Recenzija> recenzije=kupac.getRecenzije();
            List<RecenzijaDto> recenzijaDtos=new ArrayList<>();

            for(Recenzija recenzija : recenzije){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(), recenzija.getKomentar(), recenzija.getDatumRecenzije(),recenzija.getKorisnik());

                recenzijaDtos.add(recenzijaDto);
            }
            return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }  //uradjen je json ignore u recenzija dto za korisnika ali mislim da to nije dobro




 /*   @GetMapping(value = "/api/prikaz-profila/prodavac/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProdavacDto> prikazProdavca(@PathVariable Long id) {

        Optional<Prodavac> optionalKorisnik = prodavacService.findById(id);
        Prodavac prodavac = optionalKorisnik.get();

            ProdavacDto prodavacDto = new ProdavacDto(prodavac.getPrezime(), prodavac.getKorisnickoIme(), prodavac.getIme(), prodavac.getMail(), prodavac.getBroj_telefona(),
                    prodavac.getDatum_rodjenja(), prodavac.getProfilna_slika(), prodavac.getOpis(), prodavac.isBlokiran(), prodavac.getUloga(),
                    prodavac.getProizvodi(), prodavac.getRecenzije(), prodavac.getProsecna_ocena());
            if (prodavacDto == null) {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }
        return new ResponseEntity<>(prodavacDto, HttpStatus.OK);
    }

    @GetMapping(value = "/api/prikaz-profila/kupac/{id}",  produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<KupacDto> prikazKupca(@PathVariable Long id) {

        Optional<Kupac> optionalKorisnik = kupacService.findById(id);
        Kupac kupac = optionalKorisnik.get();

        KupacDto kupacDto = new KupacDto(kupac.getIme(),kupac.getPrezime(), kupac.getKorisnickoIme(),  kupac.getMail(), kupac.getBroj_telefona(),
                kupac.getProfilna_slika(), kupac.getDatum_rodjenja(),  kupac.getOpis(),kupac.getUloga(), kupac.isBlokiran(),
                kupac.getProizvodi(), kupac.getRecenzije(), kupac.getProsecna_ocena());
        if (kupacDto == null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(kupacDto, HttpStatus.OK);
    }    */





    //3.3
    @PostMapping(value = "/api/dodavanje-proizvoda")
    public ResponseEntity<ProizvodDto> dodajProizvod(@RequestBody ProizvodDto proizvodDto, HttpSession httpSession) {

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

       /* Proizvod proizvod=new Proizvod(proizvodDto.getNaziv(), proizvodDto.getOpis(), proizvodDto.getSlika(), proizvodDto.getCena(), proizvodDto.getKategorija(),
                proizvodDto.getTipProdaje());  */

        KategorijaDto kategorijaDto = new KategorijaDto();

        Proizvod proizvod=new Proizvod();
        proizvod.setNaziv(proizvodDto.getNaziv());
        proizvod.setOpis(proizvodDto.getOpis());
        proizvod.setSlika(proizvodDto.getSlika());
        proizvod.setCena(proizvodDto.getCena());
        proizvod.setKategorija(proizvodDto.getKategorija());
        proizvod.setTip_prodaje(proizvodDto.getTipProdaje());   //probati sa zakomentarisanim kategorija delom
     /* if(proizvodDto.getKategorija() == null){
          Kategorija novaKategorija=new Kategorija();
          novaKategorija.setNaziv(kategorijaDto.getNaziv());
          proizvod.setKategorija(novaKategorija);
          KategorijaDto kategorijaDto1=new KategorijaDto(novaKategorija);  //??

            kategorijaService.save(novaKategorija);
        }   */

        proizvodService.save(proizvod);

        Prodavac prodavac=prodavacService.getById(prijavljeniKorisnik.getId());

        Set<Proizvod> proizvodi=new HashSet<>();
        proizvodi=prodavac.getProizvodi();
        proizvodi.add(proizvod);
        prodavac.setProizvodi(proizvodi);
        prodavacService.save(prodavac);

        ProizvodDto proizvodDto1=new ProizvodDto(proizvod);
        return new ResponseEntity<>(proizvodDto1, HttpStatus.OK);

    }

    //3.4
    @PutMapping(value = "/api/kraj-aukcije/{proizvodId}")
    public  ResponseEntity<String> krajAukcije(@PathVariable(value = "proizvodId") String proizvodId, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        Proizvod proizvod=proizvodService.getById(Long.parseLong(proizvodId));

        if(proizvod.getTipProdaje()==Proizvod.TipProdaje.AUKCIJA && !proizvod.getPonude().isEmpty()){
            //kako pronaci najvecu ponudu?
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }




    //izbacuje tip prodaje null, datum null i prodat false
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

        }else {
            proizvod.setCena(proizvodDto.getCena());
            proizvod.setOpis(proizvodDto.getOpis());
            proizvod.setSlika(proizvodDto.getSlika());
            proizvod.setNaziv(proizvodDto.getNaziv());
            proizvod.setKategorija(proizvodDto.getKategorija());
            proizvod.setTip_prodaje(proizvodDto.getTipProdaje());
            proizvod.setDatum_objavljivanja(proizvodDto.getDatum_objavljivanja());
            proizvod.setProdat(proizvodDto.isProdat());

            proizvodService.save(proizvod);

        }
        //proizvodService.save(proizvod);   //ovo mozda unutar if/else?

        Prodavac prodavac = prodavacService.getById(prijavljeniKorisnik.getId());
        Set<Proizvod> proizvodi = new HashSet<>();
        proizvodi = prodavac.getProizvodi();
        proizvodi.add(proizvod);
        prodavac.setProizvodi(proizvodi);
        prodavacService.save(prodavac);

        ProizvodDto proizvodDto1 = new ProizvodDto(proizvod);
        return new ResponseEntity<>(proizvodDto1, HttpStatus.OK);

    }


    //3.6
    @PostMapping("/api/dodaj-ocenu/{korisnickoIme}")
    public  ResponseEntity<RecenzijaDto> dodajOcenu(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody RecenzijaDto recenzijaDto, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

      /*  if(prijavljeniKorisnik == null){
            return new ResponseEntity<>("Korisnik nije prijavljen",HttpStatus.UNAUTHORIZED);
        }  */

        Kupac kupac=kupacService.findByKorisnickoIme(korisnickoIme);

     /*   if(kupac == null){
            return new ResponseEntity<>("Korisnik nije pronadjen",HttpStatus.NOT_FOUND);
        }*/

        //ideja: id proizvoda od prodavca je isti kao id od kupljenog proizvoda kupca
        //...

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
        recenzijaService.save(novaRecenzija);

        Set<Recenzija> recenzije=new HashSet<>();
        recenzije=kupac.getRecenzije();
        recenzije.add(novaRecenzija);
        kupac.setRecenzije(recenzije);
        kupacService.save(kupac);

        RecenzijaDto recenzijaDto1=new RecenzijaDto(novaRecenzija);
        return new ResponseEntity<>(recenzijaDto1, HttpStatus.OK);
        
        //return new ResponseEntity<>("Kupac je ocenjen",HttpStatus.OK);

    }

    //3.8
    @PostMapping(value = "/api/podnesi-prijavu/{korisnickoIme}")
    public  ResponseEntity<PrijavaProfilaDto> prijaviKupca(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody PrijavaProfilaDto prijavaProfilaDto, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

        Kupac kupac=kupacService.findByKorisnickoIme(korisnickoIme);
        PrijavaProfila prijavaProfila=new PrijavaProfila(prijavaProfilaDto.getRazlog_prijave());  //da li treba datum i ostalo
        //mozda samo prijava profila dto(razlog)

        //prijavaProfila.setRazlog_prijave(prijavaProfilaDto.getRazlog_prijave());

        //verovatno treba napraviti neku listu prijava za Administratora

        PrijavaProfilaDto prijavaProfilaDto1=new PrijavaProfilaDto(prijavaProfila);

        return new ResponseEntity<>(prijavaProfilaDto1, HttpStatus.OK);

    }




}
