package com.konser.tiket.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "API Tiket Konser berjalan 🚀";
    }

    @GetMapping("/concerts")
    public String concerts() {
        return "List konser";
    }
}
