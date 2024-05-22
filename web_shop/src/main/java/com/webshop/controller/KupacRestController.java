package com.webshop.controller;

import com.webshop.dto.KorisnikDto;
import com.webshop.dto.KupacDto;
import com.webshop.dto.LoginDto;
import com.webshop.model.Korisnik;
import com.webshop.model.Kupac;
import com.webshop.service.KorisnikService;
import com.webshop.service.KupacService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping(value = "/api/kupac")
public class KupacRestController {

    @Autowired
    private KupacService kupacService;

    @Autowired
    private KorisnikService korisnikService;




}
