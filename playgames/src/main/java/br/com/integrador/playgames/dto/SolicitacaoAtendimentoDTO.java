package br.com.integrador.playgames.dto;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotNull;

public record SolicitacaoAtendimentoDTO(

    @Valid
    @NotNull
    AparelhoCadastroDTO aparelho,

    @Valid
    @NotNull
    AtendimentoCadastroDTO atendimento

) {}