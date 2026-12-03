package br.com.integrador.playgames.dto;

public record ClienteRespostaDTO (

    Long id,
    Long usuario,
    String telefone,
    String endereco,
    String cpf,
    String rg
) {}