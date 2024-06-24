package com.webshop.service;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;

import java.util.List;

@Service
public class EmailService {

    @Autowired
    private final JavaMailSender mailSender;

    public EmailService(JavaMailSender mailSender) {
        this.mailSender = mailSender;
    }

    public void sendEmail(String to, String subject, String message) {

        SimpleMailMessage simpleMailMessage = new SimpleMailMessage();
        simpleMailMessage.setFrom("nikolina.brkljac03@gmail.com");
        simpleMailMessage.setTo(to);
        simpleMailMessage.setSubject(subject);
        simpleMailMessage.setText(message);

        this.mailSender.send(simpleMailMessage);

    }


    public void prihvatiPrijavuPrijavljeni(String email){
        String subject = "Prijava naloga";
        String message = "Poštovani, prijava protiv Vas je prihvaćena. Vaš nalog je blokiran i vaši proizvodi na prodaju su izbrisani. " ;
        sendEmail(email, subject, message);
    }

    public void prihvatiPrijavuPodnosilac(String email){
        String subject = "Prijava naloga";
        String message = "Poštovani, prijava koju ste podneli je prihvaćena. Prijavljeni korisnik je blokiran. ";
        sendEmail(email, subject, message);
    }

   /* public void odbijPrijavuPodnosilac(String email){
        String subject = "Prijava naloga";
        String message = "Poštovani, prijava koju ste podneli je odbijena. " ;
       sendEmail(email, subject, message);
    }  */

    public void odbijPrijavuPodnosilac(String email, String razlogOdbijanja) {
        String subject = "Obaveštenje o prijavi";
        String message = "Poštovani, vaša prijava je odbijena. Razlog odbijanja: " + razlogOdbijanja;
        sendEmail(email, subject, message);
    }

    public void aukcijaJeZavrsenaKupci(String email, Long proizvodId, Long KupacId){
        String subject = "Aukcija je završena";
        String message = "Poštovani, aukcija za proizvod sa Id-em:  "+proizvodId+" je završena. Kupac koji je dao najvišu ponudu" +
                " i time kupio proizvod je kupac sa Id-em: " +KupacId ; ;
        sendEmail(email, subject, message);
    }

    public void aukcijaJeZavrsenaProdavac(String email, Long proizvodId, Long KupacId){
        String subject = "Aukcija je završena";
        String message = "Poštovani, aukcija za  Vaš proizvod sa Id-em:  "+proizvodId+" je završena. Kupac koji je dao najvišu ponudu" +
                " i time kupio proizvod je kupac sa Id-em: " +KupacId ; ;
        sendEmail(email, subject, message);
    }

    public void kupljenFiksna(String email, Long proizvodId){
        String subject = "Kupovina proizvoda";
        String message = "Poštovani, uspešno ste kupili proizvod sa Id-em:"+proizvodId ;
        sendEmail(email, subject, message);
    }

    public void prodatFiksna(String email, Long proizvodId, Long KupacId){
        String subject = "Prodaja proizvoda";
        String message = "Poštovani, uspešno ste prodali proizvod sa Id-em:"+proizvodId + ",kupac sa Id-em: "+KupacId ;
        sendEmail(email, subject, message);
    }

    public void prodavacNovaCena(String email,Long proizvodId, double cena){
        String subject = "Prodaja proizvoda";
        String message = "Poštovani, nova ponuda za Vaš proizvod sa Id-em:"+proizvodId+" je "+cena ;
        sendEmail(email, subject, message);
    }
}
