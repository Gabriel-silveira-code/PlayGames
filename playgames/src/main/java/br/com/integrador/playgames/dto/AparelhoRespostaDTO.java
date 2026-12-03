package br.com.integrador.playgames.dto;

import br.com.integrador.playgames.Model.TipoAparelho;
import java.time.LocalDate;

public record AparelhoRespostaDTO(

    Long id,
    String nome,
    String marca,
    String modelo,
    LocalDate lancamento,
    TipoAparelho tipo
) {}
