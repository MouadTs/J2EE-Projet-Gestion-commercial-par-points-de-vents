package com.mouad.Gcomm.Controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller // Notez @Controller et PAS @RestController
@RequestMapping("/view")
public class ViewController {

    @GetMapping("/login")
    public String loginPage() {
        return "login"; // Cherche login.html dans resources/templates
    }

    @GetMapping("/produits")
    public String produitsPage() {
        return "produits"; // Cherche produits.html dans resources/templates
    }
}