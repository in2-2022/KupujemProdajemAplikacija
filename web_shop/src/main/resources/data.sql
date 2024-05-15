INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Dragan', 'Mirkovic', 'miki', 'dragan@gmail.com', '0678955432', 'miki4ever', '1965-04-12', ' ', 'elektricar', 'KUPAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Marjan', 'Lazic', 'markan', 'marjan@gmail.com', '0628799455', 'dete123', '2005-03-09', ' ', 'trazim povoljne knjige', 'KUPAC', 1);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Milica', 'Dragic', 'dragica', 'milica@gmail.com', '0637621199', 'milicasamja', '2000-02-05', ' ', 'prodajem stari namestaj', 'PRODAVAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Luka', 'Rakic', 'lukisa', 'lukaa@gmail.com', '0627131899', 'boban12', '1995-01-05', ' ', 'kul stvari prodajem', 'PRODAVAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Gordana', 'Zaric', 'goca', 'gordana@gmail.com', '0607624409', 'valjevo234', '1967-05-08', ' ', 'majka dvoje dece', 'KUPAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Petra', 'Matic', 'peki', 'petra@gmail.com', '0627821199', 'lozinka456', '2002-06-09', ' ', 'student', 'PRODAVAC', 0);


INSERT INTO prodavac(prosecna_ocena,id) VALUES (2.4,3);
INSERT INTO prodavac(prosecna_ocena,id) VALUES (5,4);
INSERT INTO prodavac(prosecna_ocena,id) VALUES (3.9, 6);

INSERT INTO kupac(prosecna_ocena,id) VALUES (3.5, 1);
INSERT INTO kupac(prosecna_ocena, id) VALUES (5, 2);
INSERT INTO kupac(prosecna_ocena, id) VALUES (4.3,5);

INSERT INTO kategorija(naziv) VALUES('namestaj');
INSERT INTO kategorija(naziv) VALUES('uredjaji');
INSERT INTO kategorija(naziv) VALUES('muzika');

INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(1, 'lose', '2023-02-12', 1, 3, 1);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(5, 'odlicno!', '2024-02-2', 1, 3, 1);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(3, 'okej je', '2024-07-3', 5, 6, 5);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(4, 'super', '2021-07-3', 3, 4, 2);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(3, 'okej', '2022-08-3', 4, 6, 2);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(2, 'ne svidja mi se', '2023-07-3', 3, 3, 2);

INSERT INTO proizvod (id, naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat, kupac_id) VALUES (1, 'sto', 'drveni', '',1, '10000', 'FIKSNA_CENA', '2023-01-11', 3, 1, 0, 1, 1);
INSERT INTO proizvod (id, naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat, kupac_id) VALUES (2, 'muzicka ploca', 'fleetwood mac', '', 3, '3000', 'FIKSNA_CENA', '2024-2-3', 4, 0,0,0, 1);
INSERT INTO proizvod (id, naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat, kupac_id) VALUES (3, 'stolica', 'kozna', '', 1, '17000', 'AUKCIJA', '2022-10-5', 3, 1,0,1, 5);
INSERT INTO proizvod (id, naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat, kupac_id) VALUES (4, 'mikser', 'beli', '', 2, '1900', 'FIKSNA_CENA', '2023-10-5', 4, 1,0,1, 5);

INSERT INTO ponuda(cena,kupac_id, proizvod_id) VALUES ('9000',1, 3);
INSERT INTO ponuda(cena,kupac_id, proizvod_id) VALUES ('2500',2, 4);
INSERT INTO ponuda(cena,kupac_id, proizvod_id) VALUES ('16000',5, 4);
/*
INSERT INTO proizvod_ponude(proizvod_id,ponude_id) VALUES (1,1);
INSERT INTO proizvod_ponude(proizvod_id,ponude_id) VALUES (2,2);
INSERT INTO proizvod_ponude(proizvod_id,ponude_id) VALUES (3,3);
*/
/*
INSERT INTO ponuda_kupci(ponuda_id, kupci_id) VALUES (1,1);
INSERT INTO ponuda_kupci(ponuda_id, kupci_id) VALUES (2,2);
INSERT INTO ponuda_kupci(ponuda_id, kupci_id) VALUES (3,5);*/
/*
INSERT INTO prodavac_proizvodi_na_prodaju(prodavac_id, proizvodi_na_prodaju_id) VALUES (3,1);
INSERT INTO prodavac_proizvodi_na_prodaju(prodavac_id, proizvodi_na_prodaju_id) VALUES (4,2);
INSERT INTO prodavac_proizvodi_na_prodaju(prodavac_id, proizvodi_na_prodaju_id) VALUES (4,4);
INSERT INTO prodavac_proizvodi_na_prodaju(prodavac_id, proizvodi_na_prodaju_id) VALUES (3,3);*/
/*
INSERT INTO prodavac_recenzije(prodavac_id, recenzije_id) VALUES(3,1);
INSERT INTO prodavac_recenzije(prodavac_id, recenzije_id) VALUES(4,2);
INSERT INTO prodavac_recenzije(prodavac_id, recenzije_id) VALUES(3,3);*/
/*
INSERT INTO kupac_kupljeni_proizvodi(kupac_id, kupljeni_proizvodi_id) VALUES (1,1);
INSERT INTO kupac_kupljeni_proizvodi(kupac_id, kupljeni_proizvodi_id) VALUES (1,3);
INSERT INTO kupac_kupljeni_proizvodi(kupac_id, kupljeni_proizvodi_id) VALUES (2,4);

INSERT INTO kupac_recenzije(kupac_id, recenzije_id) VALUES(1,1);
INSERT INTO kupac_recenzije(kupac_id, recenzije_id) VALUES(1,2);
INSERT INTO kupac_recenzije(kupac_id, recenzije_id) VALUES(2,3);
*/
INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, novi_korisnik_id,korisnik_id, status) VALUES ('prodaja', '2024-03-05', 6, 6, 'PODNETA');
INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, novi_korisnik_id,korisnik_id, status) VALUES ('kupovina', '2020-03-08', 5, 5, 'PRIHVACENA');
INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, novi_korisnik_id,korisnik_id, status) VALUES ('kupovina', '2020-02-09', 2,2, 'PRIHVACENA');





