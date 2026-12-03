package br.com.integrador.playgames.controller;

import br.com.integrador.playgames.dto.UsuarioCadastroDTO;
import br.com.integrador.playgames.dto.UsuarioRespostaDTO;
import br.com.integrador.playgames.service.UsuarioService;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;

@RestController 
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService usuarioService;
    
    public UsuarioController(UsuarioService usuarioService){
        this.usuarioService = usuarioService;
    }

    @PostMapping 
    public ResponseEntity<UsuarioRespostaDTO> cadastrar(@Valid @RequestBody UsuarioCadastroDTO dados){

        UsuarioRespostaDTO usuario = usuarioService.cadastrar(dados);

        return ResponseEntity.status(HttpStatus.CREATED).body(usuario);
    }
}