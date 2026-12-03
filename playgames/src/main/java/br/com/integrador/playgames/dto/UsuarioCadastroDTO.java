package br.com.integrador.playgames.dto;

import br.com.integrador.playgames.Model.TipoUsuario;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record UsuarioCadastroDTO(    
    
    @NotBlank 
    String nome,

    @NotBlank
    @Email 
    String email,

    @NotBlank
    @Size(min = 8)
    String senha,

    @NotBlank 
    String telefone,

    @NotBlank 
    String endereco,

    @NotBlank 
    String cpf,

    @NotBlank
    String rg

    ) {}
