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

    @GetMapping(value = "/api/moji-proizvodi-na-prodaju")
    public ResponseEntity<List<ProizvodDto>> mojiProizvodiNaProdaju(HttpSession session){

        Korisnik prijavljeni = (Korisnik) session.getAttribute("korisnik");

        if(prijavljeni == null || prijavljeni.getUloga()== Korisnik.Uloga.KUPAC  || prijavljeni.getUloga()== Korisnik.Uloga.ADMINISTRATOR){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }
        Prodavac prijavljeniKorisnik=(Prodavac) prijavljeni;

        List<Proizvod> proizvodi=proizvodService.findAll();  //svi proizvodi
        List<ProizvodDto>proizvodDtos=new ArrayList<>();

        if(prijavljeniKorisnik == null || prijavljeniKorisnik.getUloga()== Korisnik.Uloga.KUPAC  || prijavljeniKorisnik.getUloga()== Korisnik.Uloga.ADMINISTRATOR){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        for(Proizvod proizvod:proizvodi) {
            if(Objects.equals(proizvod.getProdavac().getId(), prijavljeniKorisnik.getId())){
                /*ProizvodDto proizvodDto=new ProizvodDto(proizvod.getNaziv(),proizvod.getOpis(), proizvod.getSlika(), proizvod.getCena(),
                        proizvod.getKategorija().getNaziv(), proizvod.getTipProdaje(), proizvod.getDatum_objavljivanja(), proizvod.isProdat(),proizvod.getKupac().getKorisnickoIme()); */
                ProizvodDto proizvodDto=new ProizvodDto();
                proizvodDto.setId(proizvod.getId());
                proizvodDto.setNaziv(proizvod.getNaziv());
                proizvodDto.setOpis(proizvod.getOpis());
                proizvodDto.setSlika(proizvod.getSlika());
                proizvodDto.setCena(proizvod.getCena());
                proizvodDto.setKategorija(proizvod.getKategorija());
                //proizvodDto.setKategorijaNaziv(proizvod.getKategorija().getNaziv());
                proizvodDto.setTipProdaje(proizvod.getTipProdaje());
                proizvodDto.setDatum_objavljivanja(proizvod.getDatum_objavljivanja());
                proizvodDto.setProdat(proizvod.isProdat());

                if(proizvod.getKupac()!=null) {
                    proizvodDto.setKupac(proizvod.getKupac());
                }
                /*if(proizvod.getKupac() != null) {
                    proizvodDto.setKupacKorisnickoIme(proizvod.getKupac().getKorisnickoIme());
                }else{
                    proizvodDto.setKupacKorisnickoIme("");
                }   */
               /* if(proizvod.getKupac()!=null){
                    proizvodDto.setKupacId(proizvod.getKupac().getId());
                }else{
                    proizvodDto.setKupacId(null);
                }*/


                proizvodDtos.add(proizvodDto);

            }
        }

        if(proizvodDtos.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(proizvodDtos, HttpStatus.OK);
    }


    //3.3
    @PostMapping(value = "/api/dodavanje-proizvoda")
    public ResponseEntity<?> dodajProizvod(@RequestBody ProizvodDto proizvodDto, HttpSession httpSession) {

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik.getUloga()==Korisnik.Uloga.KUPAC  || prijavljeniKorisnik.getUloga()==Korisnik.Uloga.ADMINISTRATOR){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        if(prijavljeniKorisnik!=null && prijavljeniKorisnik.getUloga().equals(Korisnik.Uloga.PRODAVAC)){
            Proizvod proizvod=new Proizvod(proizvodDto.getNaziv(), proizvodDto.getOpis(), proizvodDto.getSlika(), proizvodDto.getCena(),proizvodDto.getTipProdaje(),
                    proizvodDto.getDatum_objavljivanja());

            Kategorija kategorija = proizvodDto.getKategorija();
            Kategorija existingKategorija = kategorijaService.findByNaziv(kategorija.getNaziv());

            if (existingKategorija != null) {
                proizvod.setKategorija(existingKategorija);
            } else {
                kategorijaService.save(kategorija);
                proizvod.setKategorija(kategorija);
            }

            proizvod.setProdavac(prijavljeniKorisnik);
            proizvodService.save(proizvod);

            if(proizvodDto.getTipProdaje()==null ){  //|| proizvodDto.getTipProdaje().equals("")
                return new ResponseEntity<>(HttpStatus.BAD_REQUEST);
            }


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

        if(prijavljeniKorisnik==null){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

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
        return new ResponseEntity<>(HttpStatus.NOT_ACCEPTABLE);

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

        if(proizvod.getTipProdaje()== Proizvod.TipProdaje.AUKCIJA  ) {  //&& proizvod.getPonude().isEmpty()
            if(proizvod.getPonude().isEmpty()) {
                proizvod.setNaziv(proizvodDto.getNaziv());
                proizvod.setOpis(proizvodDto.getOpis());
                proizvod.setSlika(proizvodDto.getSlika());
                proizvod.setCena(proizvodDto.getCena());
                proizvod.setKategorija(proizvodDto.getKategorija());
                proizvod.setTip_prodaje(proizvodDto.getTipProdaje());
                proizvod.setDatum_objavljivanja(proizvodDto.getDatum_objavljivanja());
                proizvod.setProdat(proizvodDto.isProdat());

                proizvodService.save(proizvod);

                proizvodDto = new ProizvodDto(proizvod);
                return new ResponseEntity<>(proizvodDto, HttpStatus.OK);
            }else if(!proizvod.getPonude().isEmpty()){
                return new ResponseEntity<>(proizvodDto, HttpStatus.NOT_ACCEPTABLE);
            }
           // if(proizvod.getTipProdaje()==Proizvod.TipProdaje.FIKSNA_CENA && proizvod.getPonude().isEmpty())
        }else  if(proizvod.getTipProdaje()==Proizvod.TipProdaje.FIKSNA_CENA){
            proizvod.setNaziv(proizvodDto.getNaziv());
            proizvod.setOpis(proizvodDto.getOpis());
            proizvod.setSlika(proizvodDto.getSlika());
            proizvod.setCena(proizvodDto.getCena());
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

    //3.6
    @PostMapping("/api/proizvod/{proizvodId}/oceni-kupca")

    public  ResponseEntity<?> dodajOcenuKupcu(@PathVariable(value = "proizvodId") Long proizvodId, @RequestBody RecenzijaDto
            recenzijaDto, HttpSession httpSession){

        //Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        //Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        System.out.println("Prijavljeni: " + prijavljeniKorisnik);

       /* if(prijavljeniKorisnik==null || prijavljeniKorisnik.getUloga()!=Korisnik.Uloga.PRODAVAC){
            return new ResponseEntity<>("Niste prijavljeni",HttpStatus.BAD_REQUEST);
        }   */

        if(prijavljeniKorisnik==null){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        if (!prijavljeniKorisnik.getUloga().equals(Korisnik.Uloga.PRODAVAC)) {
            return new ResponseEntity<>("Prijavljeni korisnik nije prodavac",HttpStatus.UNAUTHORIZED);
        }

        Proizvod proizvod=proizvodService.getById(proizvodId);
        Kupac kupac = proizvod.getKupac();



        Set<Proizvod> proizvodi_prodavca = new HashSet<>();
        proizvodi_prodavca = prijavljeniKorisnik.getProizvodi();
        boolean prodatKupcu = false;

            if(proizvod.getProdavac().getId()==prijavljeniKorisnik.getId()  && proizvod.isProdat()){
                prodatKupcu=true;
            }

        if (!prodatKupcu) {
            return new ResponseEntity<>("Niste prodali ovaj proizvod ovom kupcu",HttpStatus.NOT_FOUND);
        }

        Recenzija novaRecenzija = new Recenzija();

        if(recenzijaDto.getOcena()<1 || recenzijaDto.getOcena()>5){
            return  new ResponseEntity<>("Ocena mora biti od 1 do 5!",HttpStatus.BAD_REQUEST);
        }
        novaRecenzija.setOcena(recenzijaDto.getOcena());
        novaRecenzija.setKomentar(recenzijaDto.getKomentar());
        novaRecenzija.setDatumRecenzije(recenzijaDto.getDatum_recenzije());


        //novaRecenzija.setProdavac(prijavljeniKorisnik);
        novaRecenzija.setKorisnik(prijavljeniKorisnik);
        novaRecenzija.setKupac(kupac);
        proizvod.setRecenzija_prodavac(true);
        recenzijaService.save(novaRecenzija);
        proizvodService.save(proizvod);

        Set<Recenzija> recenzije = new HashSet<>();
        recenzije = kupac.getRecenzije();
        recenzije.add(novaRecenzija);
        kupac.setRecenzije(recenzije);
        kupacService.save(kupac);

       // RecenzijaDto recenzijaDto1 = new RecenzijaDto(novaRecenzija);
        RecenzijaDto recenzijaDto1= new RecenzijaDto(novaRecenzija.getOcena(), novaRecenzija.getKomentar(),novaRecenzija.getDatumRecenzije(), novaRecenzija.getKorisnik().getId(),
                novaRecenzija.getKupac().getId());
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
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(),recenzija.getKomentar(),recenzija.getDatumRecenzije(),
                        recenzija.getKorisnik().getId(), recenzija.getKupac().getId());

                recenzijaDtos.add(recenzijaDto);

            }
        }

        if(recenzijaDtos.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);
    }


    @GetMapping(value = "/api/proizvod/{proizvodId}/pregled-recenzije-kupca/{kupacId}")
    public ResponseEntity<?> pregledRecenzijaKupca(@PathVariable("proizvodId") Long proizvodId,
                                                                    @PathVariable("kupacId") Long kupacId, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije

        Set<Recenzija> recenzije_prodavca=prijavljeniKorisnik.getRecenzije() ; //sve recenzije koje je  prodavac dobio
        //List<RecenzijaDto>recenzijeKupca=new ArrayList<>();  //sve recenzije koje je dao kupac

        Kupac kupac=kupacService.getById(kupacId);
        Proizvod proizvod=proizvodService.getById(proizvodId);

        boolean prodatKupcu = false;

        if(proizvod.getKupac()==null){
            return new ResponseEntity<>("Proizvod nije kupljen",HttpStatus.BAD_REQUEST);
        }

        if(proizvod.getProdavac().getId()!=prijavljeniKorisnik.getId()  || !proizvod.isProdat()){
            return new ResponseEntity<>("Niste prodali ovaj proizvod",HttpStatus.CONFLICT);
        }

        if(proizvod.getKupac().getId() == kupac.getId()){
                prodatKupcu = true;
        }

        if (!prodatKupcu) {
            return new ResponseEntity<>("Niste prodali ovaj proizvod ovom kupcu",HttpStatus.NOT_FOUND);
        }

        boolean daoJeRecenziju=false;


/*
        if(!proizvod.isRecenzija_prodavac()){
            return new ResponseEntity<>("Morate prvo oceniti kupca da bi videli njegovu recenziju",HttpStatus.FORBIDDEN);
        }

        if(!proizvod.isRecenzija_kupac()){
            return new ResponseEntity<>("Kupac nije dao recenziju",HttpStatus.EXPECTATION_FAILED);
        }   */

        for(Recenzija recenzija:recenzije){
            if(Objects.equals(recenzija.getKorisnik().getId(), prijavljeniKorisnik.getId())  && recenzija.getKupac().getId()==kupac.getId()) {
                daoJeRecenziju = true;
                break;
            }
        }

        if(!daoJeRecenziju){
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

       // RecenzijaDto recenzija_od_kupca=new RecenzijaDto();
        List<Recenzija> recenzije_koje_je_kupac_dao_prodavcu=new ArrayList<>();

        if(daoJeRecenziju) {
            for (Recenzija r : recenzije_prodavca) {
                if (Objects.equals(r.getKorisnik().getId(), kupac.getId())) {
                    recenzije_koje_je_kupac_dao_prodavcu.add(r);
                }
            }
        }

        if(recenzije_koje_je_kupac_dao_prodavcu.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        List<RecenzijaDto> recenzijeDto = new ArrayList<>();

        for(Recenzija r:recenzije_koje_je_kupac_dao_prodavcu){
            RecenzijaDto recenzijaDto=new RecenzijaDto(r.getId(),r.getOcena(), r.getKomentar(), r.getDatumRecenzije(), r.getKorisnik().getId(),
                    r.getProdavac().getId());

            recenzijeDto.add(recenzijaDto);

        }

       /* for(Recenzija r:recenzije_koje_je_kupac_dao_prodavcu){
            if(prodatKupcu){
                recenzija_od_kupca.setDatum_recenzije(r.getDatumRecenzije());
                recenzija_od_kupca.setOcena(r.getOcena());
                recenzija_od_kupca.setKomentar(r.getKomentar());
                recenzija_od_kupca.setKorisnik_koji_je_dao_recenzijuId(r.getKorisnik().getId());
                recenzija_od_kupca.setKorisnik_kome_je_data_recenzijaId(r.getProdavac().getId());
            }
        }   */




      /*  RecenzijaDto recenzija_od_kupca=new RecenzijaDto();
        for(Recenzija recenzija:recenzije){
            if(Objects.equals(recenzija.getKorisnik().getId(), kupac.getId())){
                if(recenzija.getProdavac().getId()==prijavljeniKorisnik.getId()  && proizvod.getProdavac().getId()==prijavljeniKorisnik.getId() && proizvod.getKupac().getId()==kupac.getId()){
                    recenzija_od_kupca.setDatum_recenzije(recenzija.getDatumRecenzije());
                    recenzija_od_kupca.setOcena(recenzija.getOcena());
                    recenzija_od_kupca.setKomentar(recenzija.getKomentar());
                    recenzija_od_kupca.setKorisnik_koji_je_dao_recenzijuId(recenzija.getKorisnik().getId());
                    recenzija_od_kupca.setKorisnik_kome_je_data_recenzijaId(recenzija.getProdavac().getId());
                }
            }
        }   */

        return new ResponseEntity<>(recenzijeDto,HttpStatus.OK);



    }
  /*  @GetMapping(value = "/api/pregled-recenzija-kupca/{id}")
    public ResponseEntity<List<RecenzijaDto>> pregledRecenzijaKupca(@PathVariable("id") Long id, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        List<Recenzija> recenzije=recenzijaService.findAll();  //sve recenzije

        List<RecenzijaDto>recenzijeProdavca=new ArrayList<>();  //sve recenzije koje je dao prodavac
        List<RecenzijaDto>recenzijeKupca=new ArrayList<>();  //sve recenzije koje je dao kupac

        Kupac kupac=kupacService.getById(id);

        boolean daoMuJeRecenzije=false;

        for(Recenzija recenzija:recenzije) {
            if(Objects.equals(recenzija.getKorisnik().getId(), prijavljeniKorisnik.getId())){
                RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getOcena(),recenzija.getKomentar(),recenzija.getDatumRecenzije(),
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
                RecenzijaDto recenzijaDto1=new RecenzijaDto(recenzija.getOcena(),recenzija.getKomentar(),recenzija.getDatumRecenzije(),
                        recenzija.getKorisnik().getId(), recenzija.getProdavac().getId());
                recenzijeKupca.add(recenzijaDto1);
            }
        }

        if(recenzijeKupca.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

        return new ResponseEntity<>(recenzijeKupca, HttpStatus.OK);



    }    */




    //3.8
    @PostMapping(value = "/api/podnesi-prijavu/kupac/{korisnickoIme}")
    public  ResponseEntity<PrijavaProfilaDto> prijaviKupca(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody PrijavaProfilaDto prijavaProfilaDto, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        Kupac kupac=kupacService.findByKorisnickoIme(korisnickoIme);


        Set<Proizvod> proizvodi_prodavca = new HashSet<>();
        proizvodi_prodavca = prijavljeniKorisnik.getProizvodi();
        boolean prodatKupcu = false;

       /* for(Proizvod proizvod : proizvodi_prodavca) {
            if(proizvod.getKupac().getId() == kupac.getId()){
                prodatKupcu = true;
                break;

            }
        }  */

        for (Proizvod proizvod : proizvodi_prodavca) {
            if (proizvod.getKupac() != null && proizvod.getKupac().getId() == kupac.getId()) {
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
