package com.webshop.controller;


import com.webshop.dto.KategorijaDto;
import com.webshop.dto.ProizvodDto;
import com.webshop.model.Kategorija;
import com.webshop.model.Proizvod;
import com.webshop.service.KategorijaService;
import com.webshop.service.ProizvodService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import static com.webshop.model.Proizvod.TipProdaje.AUKCIJA;
import static com.webshop.model.Proizvod.TipProdaje.FIKSNA_CENA;

@RestController
@CrossOrigin
public class ProizvodRestController {

    @Autowired
    private ProizvodService proizvodService;
    @Autowired
    private KategorijaService kategorijaService;

    //1.1 sa paginacijom
    @GetMapping("/api/proizvod/{pagenum}")
    public ResponseEntity<List<Proizvod>> getProizvod(
            @PathVariable(name = "pagenum") int pagenum,
            @RequestParam(name = "pagesize", defaultValue = "10") int pageSize,
            HttpSession session) {
        Pageable pageable = PageRequest.of(pagenum, pageSize);
        Page<Proizvod> page = proizvodService.pageable(pageable);
        List<Proizvod> products = page.getContent();
        return ResponseEntity.ok(products);
    }

    
    /*//1.1 sa paginacijom
    @GetMapping(value = "/api/proizvod/{pagenum}")
    public ResponseEntity<List<Proizvod>> getProizvod(@PathVariable(name = "pagenum") int pagenum, HttpSession session) {
        List<Proizvod> page = proizvodService.pageable(pagenum);
        return ResponseEntity.ok(page);

    }*/

    //vraća sve proizvode
    //radi
    @GetMapping(value= "/api/proizvodi", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<ProizvodDto>> getAllProizvodi() {
        List<Proizvod> proizvodi = proizvodService.findAll();
        List<ProizvodDto> proizvodDtos = proizvodi.stream()
                .map(proizvod -> new ProizvodDto(proizvod.getId(), proizvod.getNaziv(), proizvod.getOpis(),proizvod.getKategorija(),
                        proizvod.getCena(), proizvod.getSlika(),
                         proizvod.getTipProdaje()))
                .collect(Collectors.toList());

        return new ResponseEntity<>(proizvodDtos, HttpStatus.OK);
    }

    @GetMapping(value= "/api/neprodatiProizvodi", produces = MediaType.APPLICATION_JSON_VALUE)

    public ResponseEntity<List<ProizvodDto>> getNeprodatiProizvodi() {
        List<Proizvod> proizvodi = proizvodService.findAll();

        List<ProizvodDto> proizvodDtos = proizvodi.stream()
                .filter(proizvod -> !proizvod.isProdat()) // Ensure only unsold products are processed
                .map(proizvod -> new ProizvodDto(proizvod.getId(), proizvod.getNaziv(), proizvod.getOpis(),
                        proizvod.getKategorija(), proizvod.getCena(), proizvod.getSlika(), proizvod.getTipProdaje()))
                .collect(Collectors.toList());

        return new ResponseEntity<>(proizvodDtos, HttpStatus.OK);
    }



    //1.1
    @GetMapping(value= "/api/proizvodId/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<ProizvodDto> getProizvod(@PathVariable(name = "id") Long id)
    {

        Optional<Proizvod> optProizvod = this.proizvodService.findById(id);
        if (optProizvod.isPresent()) {
            Proizvod proizvod = optProizvod.get();

            ProizvodDto proizvodDto = new ProizvodDto(proizvod.getId(), proizvod.getNaziv(), proizvod.getOpis(), proizvod.getKategorija(), proizvod.getCena(),
                    proizvod.getSlika(), proizvod.getTipProdaje());
            return new ResponseEntity<>(proizvodDto, HttpStatus.OK);
        }
        else  {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
    }

    /*@GetMapping(value = "/proizvodiNO", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodiByNazivAndOpis(
            @RequestParam(name = "naziv") String naziv,
            @RequestParam(name = "opis") String opis) {

        List<Proizvod> proizvodi = proizvodService.findByNazivAndOpis(naziv, opis);
        if(proizvodi.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }*/

    //1.2 - naziv i opis
    @GetMapping(value = "/api/proizvodiNO/{naziv}/{opis}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodi(@PathVariable(name = "naziv") String naziv, @PathVariable(name = "opis") String opis){
        List<Proizvod> proizvodi = proizvodService.findByNazivAndOpis(naziv, opis);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - cena od do
    @GetMapping(value = "/api/proizvodiC1C2/{cena1}/{cena2}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodiC1C2(@PathVariable(name = "cena1") double cena1, @PathVariable(name = "cena2") double cena2){
        List<Proizvod> proizvodi = proizvodService.findByCenaBetween(cena1, cena2);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - po tipu prodaje
    @GetMapping(value = "/api/proizvodiTP/{tipProdaje}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodiTP(@PathVariable(name = "tipProdaje") String tipProdajeStr){

        Proizvod.TipProdaje tipProdaje;
        try {
            tipProdaje = Proizvod.TipProdaje.valueOf(tipProdajeStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            return new ResponseEntity<>(HttpStatus.FORBIDDEN);
        }

        List<Proizvod> proizvodi = proizvodService.findByTipProdaje(tipProdaje);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    //1.2 - po kategoriji
    @GetMapping(value = "/api/proizvodiK/{kategorija}", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<Proizvod>> getProizvodiK(@PathVariable(name = "kategorija") Kategorija kategorija){
        List<Proizvod> proizvodi = proizvodService.findByKategorija(kategorija);
        if(proizvodi.isEmpty())
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        return new ResponseEntity<>(proizvodi, HttpStatus.OK);
    }

    @GetMapping(value= "/api/kategorije", produces = MediaType.APPLICATION_JSON_VALUE)
    public ResponseEntity<List<KategorijaDto>> getAllKategorije() {
        List<Kategorija> kategorije = kategorijaService.findAll();
        List<KategorijaDto> kategorijaDtos = kategorije.stream()
                .map(kategorija -> new KategorijaDto(kategorija.getId(), kategorija.getNaziv()))
                .collect(Collectors.toList());

        return new ResponseEntity<>(kategorijaDtos, HttpStatus.OK);
    }

    //1.3
    @GetMapping(value ="/api/kategorija/{naziv}")
    public ResponseEntity<List<Proizvod>> getProductsByCategory(@PathVariable String naziv) {
        List<Proizvod> products = proizvodService.findByKategorijaNaziv(naziv);
        if (products.isEmpty()) {
            return new ResponseEntity<>(HttpStatus.NOT_FOUND);
        }
        return new ResponseEntity<>(products, HttpStatus.OK);
    }


}
