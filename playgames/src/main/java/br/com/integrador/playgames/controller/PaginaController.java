package br.com.integrador.playgames.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller
public class PaginaController {

    // cadastro
    @GetMapping("/cadastrar")
    public String index() {
        return "index";
    }

    //login
    @GetMapping("/login")
    public String login() {
        return "login";
    }

    //HUD cliente
    @GetMapping("/home")
    public String home() {
        return "cliente/Clientehome";
    }

}