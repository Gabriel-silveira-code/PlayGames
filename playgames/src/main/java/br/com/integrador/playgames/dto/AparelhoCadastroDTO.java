package br.com.integrador.playgames.dto;

import br.com.integrador.playgames.Model.TipoAparelho;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;

public record AparelhoCadastroDTO(

    @NotBlank
    String nome,
    
    @NotBlank
    String marca,
    
    @NotBlank
    String modelo,
    
    @NotNull
    LocalDate lancamento,

    @NotNull
    TipoAparelho tipoAparelho 

) {}
