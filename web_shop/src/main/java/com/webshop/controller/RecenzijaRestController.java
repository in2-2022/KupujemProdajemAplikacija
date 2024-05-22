package com.webshop.controller;

import com.webshop.dto.RecenzijaDto;
import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.model.Prodavac;
import com.webshop.model.Recenzija;
import com.webshop.service.KorisnikService;
import com.webshop.service.RecenzijaService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/api/recenzije")
public class RecenzijaRestController {

    @Autowired
    private RecenzijaService recenzijaService;
    @Autowired
    private KorisnikService korisnikService;

    @GetMapping(value = "/sve-recenzije",produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<RecenzijaDto>> getPrijavaProfila(HttpSession httpSession){
        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik.getUloga()==Korisnik.Uloga.ADMINISTRATOR){
            List<Recenzija> recenzije=new ArrayList<>();
            recenzije=recenzijaService.findAll();
            List<RecenzijaDto> recenzijaDtos=new ArrayList<>();

            for(Recenzija recenzija:recenzije){
               /* PrijavaProfilaDto prijavaProfilaDto=new PrijavaProfilaDto(prijavaProfila.getRazlog_prijave(), prijavaProfila.getDatum_podnosenja_prijave(),
                        prijavaProfila.getKorisnik_koji_podnosi_prijavu().getId(), prijavaProfila.getPrijavljeni_korisnik().getId(), prijavaProfila.getStatus()); */

                if(recenzija.getKorisnik().getUloga()==Korisnik.Uloga.PRODAVAC){
                    RecenzijaDto recenzijaDto=new RecenzijaDto(recenzija.getDatum_recenzije(), recenzija.getOcena(),recenzija.getKomentar(),
                            recenzija.getKorisnik().getId(), recenzija.getKupac().getId());
                    recenzijaDtos.add(recenzijaDto);
                }else {

                    RecenzijaDto recenzijaDto = new RecenzijaDto(recenzija.getDatum_recenzije(), recenzija.getOcena(),recenzija.getKomentar(),
                            recenzija.getKorisnik().getId(), recenzija.getProdavac().getId());
                    recenzijaDtos.add(recenzijaDto);

                }

            }

            return new ResponseEntity<>(recenzijaDtos, HttpStatus.OK);

        }
        return new ResponseEntity<>(HttpStatus.UNAUTHORIZED);
    }

    @PutMapping(value = "/azuriraj-recenziju/{id}")
    public ResponseEntity<String> azurirajRecenziju(@PathVariable Long id, @RequestBody RecenzijaDto recenzijaDto, HttpSession httpSession){
        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        if(prijavljeniKorisnik!=null && prijavljeniKorisnik.getUloga()==Korisnik.Uloga.ADMINISTRATOR){
            Recenzija recenzija=recenzijaService.getById(id);
            recenzija.setOcena(recenzijaDto.getOcena());
            recenzija.setKomentar(recenzijaDto.getKomentar());
            recenzija.setDatum_recenzije(recenzijaDto.getDatum_recenzije());
            Korisnik dao_recenziju=korisnikService.getById(recenzijaDto.getKorisnik_koji_je_dao_recenzijuId());
            recenzija.setKorisnik(dao_recenziju);
            Korisnik prima_recenziju=korisnikService.getById(recenzijaDto.getKorisnik_kome_je_data_recenzijaId());
            if(dao_recenziju.getUloga().equals(Korisnik.Uloga.PRODAVAC)){
                Kupac prima=(Kupac) prima_recenziju;
                recenzija.setKupac(prima);
            } else{
                Prodavac prima=(Prodavac) prima_recenziju;
                recenzija.setProdavac(prima);
            }

            recenzijaService.save(recenzija);
           // return new ResponseEntity<>(recenzijaDto1, HttpStatus.OK);
            return new ResponseEntity<>("Recenzija je uspesno azurirana!",HttpStatus.OK);
        }
        return new ResponseEntity<>("Prijavljeni korisnik nije admin",HttpStatus.UNAUTHORIZED);

    }

    @DeleteMapping(value="/obrisi-recenziju/{id}")
    public ResponseEntity<String> obrisiRecenziju(@PathVariable Long id, HttpSession httpSession){

        Korisnik prijavljeniKorisnik = (Korisnik) httpSession.getAttribute("korisnik");

        if (prijavljeniKorisnik != null && prijavljeniKorisnik.getUloga().equals(Korisnik.Uloga.ADMINISTRATOR)){
            boolean obrisana=recenzijaService.obrisi(id);
            if(obrisana){
                return new ResponseEntity<>("Recenzija je uspesno obrisana",HttpStatus.OK);
            }
            return new ResponseEntity<>("Recenzija nije obrisana",HttpStatus.NOT_MODIFIED);
        }
        return new ResponseEntity<>("Prijavljeni korisnik nije administrator",HttpStatus.UNAUTHORIZED);
    }


     /*   if (prijavljeniKorisnik != null && prijavljeniKorisnik.getUloga().equals(Korisnik.Uloga.ADMINISTRATOR)) {
            boolean obrisana = knjigaService.obrisiKnjigu(id);
            if (obrisana) {
                return ResponseEntity.ok("Uspesno obrisana knjiga!");
            }
            return ResponseEntity.ok("Knjiga nije obrisana!");
        }
        return ResponseEntity.ok("Prijavljeni korisnik nije administrator!");
    }   */



}
