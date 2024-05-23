package com.webshop.controller;

import com.webshop.service.KorisnikService;
import com.webshop.service.KupacService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(value = "/api/kupac")
public class KupacRestController {

    @Autowired
    private KupacService kupacService;

    @Autowired
    private KorisnikService korisnikService;




}
