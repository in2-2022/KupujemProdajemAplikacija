package com.webshop.controller;


import com.webshop.dto.*;
import com.webshop.model.*;
import com.webshop.service.KorisnikService;
import com.webshop.service.ProdavacService;
import com.webshop.service.ProizvodService;
import com.webshop.service.RecenzijaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping(value = "/api/prodavci")
public class ProdavacRestController {

    @Autowired
    private ProdavacService prodavacService;

    @Autowired
    private KorisnikService korisnikService;

    @Autowired
    private ProizvodService proizvodService;

    @Autowired
    private RecenzijaService recenzijaService;


    //3.1
    @PutMapping(value="/azuriranje-profila")
    public ResponseEntity<String> azuriranjeProfila( @RequestBody ProdavacDto prodavacDto, HttpSession httpSession) {

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik.getUloga()==Korisnik.Uloga.PRODAVAC) {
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
    @GetMapping(value = "/pretraga-po-imenu")
    public ResponseEntity<List<KorisnikDto>> pretragaPoImenu(@RequestParam(value = "ime") String ime, @RequestParam(value = "prezime") String prezime) {

        List<Korisnik> korisnici=new ArrayList<Korisnik>();
        korisnici=korisnikService.findByImeAndPrezime(ime, prezime);

        List<KorisnikDto> korisnikDtos=new ArrayList<KorisnikDto>();

        //ovo kad nina uradi korisnikdto
      /*  for (Korisnik korisnik : korisnici) {
            KorisnikDto korisnikDto=new KorisnikDto(korisnik.getId(), korisnik.getIme(), korisnik.getPrezime(), korisnik.getKorisnickoIme(), korisnik.getMail(),
                    korisnik.getLozinka(), korisnik.getDatum_rodjenja(), korisnik.getProfilna_slika(), korisnik.getOpis(), korisnik.getUloga());

            korisnikDtos.add(korisnikDto);
        }   */

        if(korisnikDtos.isEmpty()){
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(korisnikDtos, HttpStatus.OK);

    }

    @GetMapping(value = "/prikaz-profila/{id}")
    public ResponseEntity<KorisnikDto> prikazProfila(@PathVariable Long id) {

        Optional<Korisnik> optionalKorisnik=korisnikService.findById(id);
        Korisnik korisnik=optionalKorisnik.get();

        if(korisnik.getUloga()==Korisnik.Uloga.PRODAVAC) {
            Prodavac prodavac=(Prodavac) korisnik;
            ProdavacDto prodavacDto=new ProdavacDto(prodavac.getPrezime(), prodavac.getKorisnickoIme(), prodavac.getIme(), prodavac.getMail(), prodavac.getBroj_telefona(),
                    prodavac.getDatum_rodjenja(), prodavac.getProfilna_slika(), prodavac.getOpis(), prodavac.isBlokiran(), prodavac.getUloga(),
                    prodavac.getProizvodi(), prodavac.getRecenzije(), prodavac.getProsecna_ocena());
            if(prodavacDto==null)  {
                return new ResponseEntity<>(HttpStatus.NOT_FOUND);
            }

          // return new ResponseEntity<>(prodavacDto, HttpStatus.OK);
        } else if (korisnik.getUloga()==Korisnik.Uloga.KUPAC) {
            /* treba za kupca uraditi isto valjda
            ProdavacDto prodavacDto=new ProdavacDto(prodavac.getPrezime(), prodavac.getKorisnickoIme(), prodavac.getIme(), prodavac.getMail(), prodavac.getBroj_telefona(),
                    prodavac.getDatum_rodjenja(), prodavac.getProfilna_slika(), prodavac.getOpis(), prodavac.isBlokiran(), prodavac.getUloga(),
                    prodavac.getProizvodi(), prodavac.getRecenzije(), prodavac.getProsecna_ocena());   */
        }


    }

  /*  @GetMapping(value = "/vrati-proizvode/{korisnikId}")
    public  ResponseEntity<List<>> vratiProizvode()    ne znam*/


    //3.3
    @PostMapping(value = "/dodavanje-proizvoda")
    public ResponseEntity<ProizvodDto> dodajProizvod(@RequestBody ProizvodDto proizvodDto, HttpSession httpSession) {

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

        Proizvod proizvod=new Proizvod(proizvodDto.getNaziv(), proizvodDto.getOpis(), proizvodDto.getSlika(), proizvodDto.getCena(), proizvodDto.getKategorija(),
                proizvodDto.getTipProdaje());

        proizvodService.save(proizvod);

        Prodavac prodavac=prodavacService.getById(prijavljeniKorisnik.getId());

        Set<Proizvod> proizvodi=new HashSet<>();
        proizvodi=prodavac.getProizvodi();
        proizvodi.add(proizvod);
        prodavac.setProizvodi(proizvodi);
        prodavacService.save(prodavac);

        ProizvodDto proizvodDto1=new ProizvodDto(proizvod);
        return new ResponseEntity<>(proizvodDto1, HttpStatus.OK);

        //kako dodati kategoriju koja ne postoji?
    }

    //3.5
    @PutMapping(value = "/azuriraj-proizvod/{id}")
    public ResponseEntity<ProizvodDto> azurirajProizvod(@PathVariable Long id, @RequestBody ProizvodDto proizvodDto, HttpSession httpSession) {

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");
        Proizvod proizvod=proizvodService.getById(id);

     /*   if(proizvod==null) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }   */

        if(proizvod.getTipProdaje()!= Proizvod.TipProdaje.AUKCIJA) {
            proizvod.setCena(proizvodDto.getCena());
            proizvod.setOpis(proizvodDto.getOpis());
            proizvod.setSlika(proizvodDto.getSlika());
            proizvod.setNaziv(proizvodDto.getNaziv());
            proizvod.setKategorija(proizvodDto.getKategorija());
            proizvod.setTip_prodaje(proizvodDto.getTipProdaje());
            proizvod.setDatum_objavljivanja(proizvodDto.getDatum_objavljivanja());
            proizvod.setProdat(proizvodDto.isProdat());

            proizvodService.save(proizvod);

            Prodavac prodavac = prodavacService.getById(prijavljeniKorisnik.getId());
            Set<Proizvod> proizvodi = new HashSet<>();
            proizvodi = prodavac.getProizvodi();
            proizvodi.add(proizvod);
            prodavac.setProizvodi(proizvodi);
            prodavacService.save(prodavac);

            ProizvodDto proizvodDto1 = new ProizvodDto(proizvod);
            return new ResponseEntity<>(proizvodDto1, HttpStatus.OK);
        }else if(proizvod.getPonude().isEmpty()){
            proizvod.setCena(proizvodDto.getCena());
            proizvod.setOpis(proizvodDto.getOpis());
            proizvod.setSlika(proizvodDto.getSlika());
            proizvod.setNaziv(proizvodDto.getNaziv());
            proizvod.setKategorija(proizvodDto.getKategorija());
            proizvod.setTip_prodaje(proizvodDto.getTipProdaje());
            proizvod.setDatum_objavljivanja(proizvodDto.getDatum_objavljivanja());
            proizvod.setProdat(proizvodDto.isProdat());

            proizvodService.save(proizvod);

            Prodavac prodavac = prodavacService.getById(prijavljeniKorisnik.getId());
            Set<Proizvod> proizvodi = new HashSet<>();
            proizvodi = prodavac.getProizvodi();
            proizvodi.add(proizvod);
            prodavac.setProizvodi(proizvodi);
            prodavacService.save(prodavac);

            ProizvodDto proizvodDto1 = new ProizvodDto(proizvod);
            return new ResponseEntity<>(proizvodDto1, HttpStatus.OK);
        } else{
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }

    }


    //3.6
    @PostMapping("/dodaj-ocenu/{korisnickoIme}")
    public  ResponseEntity<String> dodajOcenu(@PathVariable(value = "korisnickoIme") String korisnickoIme, @RequestBody RecenzijaDto recenzijaDto, HttpSession httpSession){

        Prodavac prijavljeniKorisnik = (Prodavac) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik == null){
            return new ResponseEntity<>("Korisnik nije prijavljen",HttpStatus.UNAUTHORIZED);
        }

       // Kupac kupac=kupacService.getByKorisnickoIme(korisnickoIme);
        Korisnik korisnik=korisnikService.findByKorisnickoIme(korisnickoIme);

        if(korisnik == null){
            return new ResponseEntity<>("Korisnik nije pronadjen",HttpStatus.NOT_FOUND);
        }

        //ideja: id proizvoda od prodavca je isti kao id od kupljenog proizvoda kupca
        //...

        Recenzija novaRecenzija=new Recenzija();
        novaRecenzija.setOcena(recenzijaDto.getOcena());
        novaRecenzija.setKomentar(recenzijaDto.getKomentar());
        recenzijaService.save(novaRecenzija);

       // kupac.setRecenzije(novaRecenzija);
        
        return new ResponseEntity<>("Kupac je ocenjen",HttpStatus.OK);

    }




}
