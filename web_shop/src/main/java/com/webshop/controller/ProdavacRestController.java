package com.webshop.controller;


import com.webshop.dto.*;
import com.webshop.model.*;
import com.webshop.service.*;
import jakarta.servlet.http.HttpSession;
import jakarta.transaction.Transactional;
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
    //ovo valjda ne treba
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

    }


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
                if(!proizvod.isProdat()) {
                    proizvodDtos.add(proizvodDto);
                }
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
    //radi
    @GetMapping(value = "/api/prodavac/{korisnikId}/recenzije-od-korisnika")
    public ResponseEntity<List<RecenzijaDto>> recenzijeProdavac(@PathVariable String korisnikId) {

        Optional optionalKorisnik=korisnikService.findById(Long.parseLong(korisnikId));

        if(optionalKorisnik.isPresent()){
            Prodavac prodavac=(Prodavac) optionalKorisnik.get();
            Set<Recenzija> recenzije=prodavac.getRecenzije();
            List<RecenzijaDto> recenzijaDtos=new ArrayList<>();

            for(Recenzija recenzija : recenzije){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(), recenzija.getKomentar(), recenzija.getDatum_recenzije(),recenzija.getKorisnik().getId());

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
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(), recenzija.getKomentar(), recenzija.getDatum_recenzije(),recenzija.getKorisnik().getId());

                recenzijaDtos.add(recenzijaDto);
            }
            return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);

    }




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
