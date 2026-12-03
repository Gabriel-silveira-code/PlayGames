package br.com.integrador.playgames.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record FuncionarioCadastroDTO(

   
    
    @NotBlank
    String telefone,

    @NotBlank
    String endereco,

    @NotBlank
    String cpf,
    
    @NotBlank
    String rg
) {}