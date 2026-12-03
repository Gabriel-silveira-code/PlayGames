package br.com.integrador.playgames.controller;

import br.com.integrador.playgames.dto.ClienteCadastroDTO;
import br.com.integrador.playgames.dto.ClienteRespostaDTO;
import br.com.integrador.playgames.service.ClienteService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@Controller 
@RequestMapping("/cliente")  
public class ClientesController {

    @GetMapping("/home")
    public String home() {
        return "cliente/ClienteHome";
    }
    
}