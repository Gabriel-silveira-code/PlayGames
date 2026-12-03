package br.com.integrador.playgames.dto;

import java.time.LocalDate;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record AtendimentoCadastroDTO (

    @NotNull  
    LocalDate recebimento,

    @NotBlank 
    String estado,

    @NotBlank
    String servico 

){}
