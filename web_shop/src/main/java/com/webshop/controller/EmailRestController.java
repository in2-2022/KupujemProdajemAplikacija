package com.webshop.controller;

import com.webshop.service.EmailService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EmailRestController {

    @Autowired
    private EmailService emailSenderService;


    @GetMapping("/api/prihvacena-prijva/mejl-prijavljen-korisnik")
    public ResponseEntity mejlPrijavljenKorisnik(@RequestParam("email") String emailMessage) {
        String subject = "Prijava naloga";
        String message = "Poštovani, prijava protiv Vas je prihvaćena. Vaš nalog je blokiran i vaši proiyvodi na prodaju su iybrisani. " ;
        this.emailSenderService.sendEmail(emailMessage, subject, message);
        return ResponseEntity.ok("Success");

    }

    @GetMapping("/api/prihvacena-prijava/mejl-podnosilac-prijave")
    public ResponseEntity prihvacenaPodnosilacPrijave(@RequestParam("email") String emailMessage) {
        String subject = "Prijava naloga";
        String message = "Poštovani, prijava koju ste podneli je prihvaćena. ";
        this.emailSenderService.sendEmail(emailMessage, subject, message);
        return ResponseEntity.ok("Success");
    }

    @GetMapping("/api/odbijena-prijava/mejl-podnosilac-prijave")
    public ResponseEntity odbijenalPodnosilacPrijave(@RequestParam("email") String emailMessage) {
        String subject = "Prijava naloga";
        String message = "Poštovani, prijava koju ste podneli je odbijena. ";
        this.emailSenderService.sendEmail(emailMessage, subject, message);
        return ResponseEntity.ok("Success");
    }
}
