INSERT INTO proizvod (naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat) VALUES ('sto', 'drveni', 'abc',2, '10000', 'FIKSNA_CENA', '2023-01-11', 3, '1', '0', '1');
INSERT INTO proizvod (naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat) VALUES ('muzicka ploca', 'fleetwood mac', 'def', 3, '3000', 'FIKSNA_CENA', '2024-2-3', 5, '0','0','0');
INSERT INTO proizvod (naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat) VALUES ('stolica', 'kozna', 'ghi', 1, '17000', 'AUKCIJA', '2022-10-5', 3, '1','1','1');

INSERT INTO proizvod_ponude(proizvod_id,ponude_id) VALUES (1,1);
INSERT INTO proizvod_ponude(proizvod_id,ponude_id) VALUES (2,2);
INSERT INTO proizvod_ponude(proizvod_id,ponude_id) VALUES (3,3);

INSERT INTO ponuda(cena) VALUES ('13.500');
INSERT INTO ponuda(cena) VALUES ('2.430');
INSERT INTO ponuda(cena) VALUES ('1.300');

INSERT INTO ponuda_kupci(ponuda_id, kupci_id) VALUES (1,1);
INSERT INTO ponuda_kupci(ponuda_id, kupci_id) VALUES (2,2);
INSERT INTO ponuda_kupci(ponuda_id, kupci_id) VALUES (3,3);

INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnikId) VALUES(1, 'los kvalitet', '2023-02-12', 1);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnikId) VALUES(5, 'odlicno!', '2024-02-2', 1);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnikId) VALUES(3, 'okej je', '2022-07-3', 2);

INSERT INTO kategorija(naziv) VALUES('namestaj');
INSERT INTO kategorija(naziv) VALUES('uredjaji');
INSERT INTO kategorija(naziv) VALUES('muzika');



INSERT INTO korisnik(ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ('Dragan', 'Mirkovic', 'miki', 'dragan@gmail.com', '0678955432', 'miki4ever', '1965-04-12', '', 'samo jako', 'KUPAC', 0);
INSERT INTO korisnik(ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ('Marjan', 'Lazic', 'markan', 'marjan@gmail.com', '0628799455', 'dete123', '2005-03-09', '', 'necu', 'KUPAC', 1);
INSERT INTO korisnik(ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ('Milica', 'Dragic', 'dragica', 'milica@gmail.com', '0637621199', 'milicasamja', '2000-02-05', '', 'uzivanje', 'PRODAVAC', 0);

INSERT INTO prodavac(prosecna_ocena) VALUES (2.4);
INSERT INTO prodavac(prosecna_ocena) VALUES (5);
INSERT INTO prodavac(prosecna_ocena) VALUES (3.9);

INSERT INTO prodavac_proizvodi_na_prodaju(prodavac_id, proizvodi_na_prodaju_id) VALUES (1,1);
INSERT INTO prodavac_proizvodi_na_prodaju(prodavac_id, proizvodi_na_prodaju_id) VALUES (1,2);
INSERT INTO prodavac_proizvodi_na_prodaju(prodavac_id, proizvodi_na_prodaju_id) VALUES (2,4);

INSERT INTO prodavac_recenzije(prodavac_id, recenzije_id) VALUES(1,1);
INSERT INTO prodavac_recenzije(prodavac_id, recenzije_id) VALUES(2,6);
INSERT INTO prodavac_recenzije(prodavac_id, recenzije_id) VALUES(3,5);

INSERT INTO kupac(prosecna_ocena) VALUES (3.5);
INSERT INTO kupac(prosecna_ocena) VALUES (5);
INSERT INTO kupac(prosecna_ocena) VALUES (4.3);

INSERT INTO kupac_kupljeni_proizvodi(kupac_id, kupljeni_proizvodi_id) VALUES (1,2);
INSERT INTO kupac_kupljeni_proizvodi(kupac_id, kupljeni_proizvodi_id) VALUES (1,3);
INSERT INTO kupac_kupljeni_proizvodi(kupac_id, kupljeni_proizvodi_id) VALUES (2,4);

INSERT INTO kupac_recenzije(kupac_id, recenzije_id) VALUES(1,2);
INSERT INTO kupac_recenzije(kupac_id, recenzije_id) VALUES(2,3);
INSERT INTO kupac_recenzije(kupac_id, recenzije_id) VALUES(3,4);

INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, novi_korisnik_id,korisnik_id, status) VALUES ('prodaja', '2024-03-05', 1, 1, 'PODNETA');
INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, novi_korisnik_id,korisnik_id, status) VALUES ('kupovina', '2024-03-08', 2, 2, 'ODBIJENA');
INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, novi_korisnik_id,korisnik_id, status) VALUES ('kupovina', '2024-02-09', 3,3, 'PRIHVACENA');





