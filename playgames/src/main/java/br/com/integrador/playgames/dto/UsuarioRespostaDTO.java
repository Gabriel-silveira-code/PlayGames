package br.com.integrador.playgames.dto;

import br.com.integrador.playgames.Model.TipoUsuario;

public record UsuarioRespostaDTO(

    Long id,
    String nome,
    String email,
    String telefone,
    String endereco,
    String cpf,
    String rg,
    TipoUsuario tipo
) {}