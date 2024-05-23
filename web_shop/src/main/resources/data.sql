INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Dragan', 'Mirkovic', 'miki', 'draganpo@gmail.com', '0678955432', 'miki4ever', '1965-04-12', ' ', 'elektricar', 'KUPAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Marjan', 'Lazic', 'markan', 'marjankl@gmail.com', '0628799455', 'dete123', '2005-03-09', ' ', 'trazim povoljne knjige', 'KUPAC', 1);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Milica', 'Dragic', 'dragica', 'milicamj@gmail.com', '0637621199', 'milicasamja', '2000-02-05', ' ', 'prodajem stari namestaj', 'PRODAVAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Luka', 'Rakic', 'lukisa', 'lukaa@gmail.com', '0627131899', 'boban12', '1995-01-05', ' ', 'kul stvari prodajem', 'PRODAVAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Gordana', 'Zaric', 'goca', 'gordanamm@gmail.com', '0607624409', 'valjevo234', '1967-05-08', ' ', 'majka dvoje dece', 'KUPAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Petra', 'Matic', 'peki', 'petraxz@gmail.com', '0627821199', 'lozinka456', '2002-06-09', ' ', 'student', 'PRODAVAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Milos', 'Mikic', 'mile88', 'milosqw@gmail.com', '0645672199', 'bg234', '1988-01-01', ' ', 'beograd', 'ADMINISTRATOR', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, potvrda_lozinke, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Dragan', 'Mirkovic', 'miki', 'dragan@gmail.com', '0678955432', 'miki4ever', 'miki4ever', '1965-04-12', ' ', 'elektricar', 'KUPAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, potvrda_lozinke, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Marjan', 'Lazic', 'markan', 'marjan@gmail.com', '0628799455', 'dete123', 'dete123', '2005-03-09', ' ', 'trazim povoljne knjige', 'KUPAC', 1);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, potvrda_lozinke, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Milica', 'Dragic', 'dragica', 'milica@gmail.com', '0637621199', 'milicasamja', 'milicasamja', '2000-02-05', ' ', 'prodajem stari namestaj', 'PRODAVAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, potvrda_lozinke, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Luka', 'Rakic', 'lukisa', 'lukaa@gmail.com', '0627131899', 'boban12', 'boban12','1995-01-05', ' ', 'kul stvari prodajem', 'PRODAVAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, potvrda_lozinke, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Gordana', 'Zaric', 'goca', 'gordana@gmail.com', '0607624409', 'valjevo234', 'valjevo234', '1967-05-08', ' ', 'majka dvoje dece', 'KUPAC', 0);
INSERT INTO korisnik( ime, prezime, korisnicko_ime, mail, broj_telefona, lozinka, potvrda_lozinke, datum_rodjenja, profilna_slika, opis, uloga, blokiran) VALUES ( 'Petra', 'Matic', 'peki', 'petra@gmail.com', '0627821199', 'lozinka456', 'lozinka456', '2002-06-09', ' ', 'student', 'PRODAVAC', 0);

INSERT INTO prodavac(prosecna_ocena,id) VALUES (2.4,3);
INSERT INTO prodavac(prosecna_ocena,id) VALUES (5,4);
INSERT INTO prodavac(prosecna_ocena,id) VALUES (3.9, 6);

INSERT INTO kupac(prosecna_ocena,id) VALUES (3.5, 1);
INSERT INTO kupac(prosecna_ocena, id) VALUES (5, 2);
INSERT INTO kupac(prosecna_ocena, id) VALUES (4.3,5);

INSERT INTO kategorija(naziv) VALUES('namestaj');
INSERT INTO kategorija(naziv) VALUES('uredjaji');
INSERT INTO kategorija(naziv) VALUES('muzika');

INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(1, 'lose', '2023-02-12', 1, 3, null);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(5, 'odlicno!', '2024-02-2', 1, 4, null);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(3, 'okej je', '2024-07-3', 2, 3, null);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(4, 'super', '2021-07-3', 3, null, 1);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(3, 'okej', '2022-08-3', 3, null, 5);
INSERT INTO recenzija(ocena, komentar, datum_recenzije, korisnik_id, prodavac_id, kupac_id) VALUES(2, 'ne svidja mi se', '2023-07-3', 4, null, 2);

INSERT INTO proizvod (naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat, kupac_id) VALUES ('sto', 'drveni', '',1, '10000', 'FIKSNA_CENA', '2023-01-11', 3, 1, 0, 1, 1);
INSERT INTO proizvod (naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat, kupac_id) VALUES ('muzicka ploca', 'fleetwood mac', '', 3, '3000', 'FIKSNA_CENA', '2024-2-3', 4, 0,0,0, null);
INSERT INTO proizvod (naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat, kupac_id) VALUES ('stolica', 'kozna', '', 1, '17000', 'AUKCIJA', '2022-10-5', 3, 1,0,0, null);
INSERT INTO proizvod (naziv, opis,slika,kategorija_id, cena, tip_prodaje, datum_objavljivanja,prodavac_id,recenzija_kupac, recenzija_prodavac, prodat, kupac_id) VALUES ('mikser', 'beli', '', 2, '1900', 'FIKSNA_CENA', '2023-10-5', 4, 1,0,1, 2);

INSERT INTO ponuda(cena,kupac_id, proizvod_id) VALUES ('19500',5, 3);
INSERT INTO ponuda(cena,kupac_id, proizvod_id) VALUES ('1800',2, 3);
INSERT INTO ponuda(cena,kupac_id, proizvod_id) VALUES ('17500',1, 3);

INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, podnosi_id,prijavljeni_id, status) VALUES ('nije preuzeo proizvod na vreme', '2024-03-05', 3, 1, 'PODNETA');
INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, podnosi_id,prijavljeni_id, status) VALUES ('platio je manje nego obecano', '2024-03-08', 4, 2, 'PRIHVACENA');
INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, podnosi_id,prijavljeni_id, status) VALUES ('nepristojan je', '2023-02-09', 2,4, 'ODBIJENA');
INSERT INTO prijava_profila(razlog_prijave, datum_podnosenja_prijave, podnosi_id,prijavljeni_id, status) VALUES ('predugo cekam paket', '2023-03-09', 2,4, 'PODNETA');





