package br.com.integrador.playgames.dto;

import java.time.LocalDate;
import br.com.integrador.playgames.Model.TipoStatus;

public record OrdemServicoRespostaDTO(

    Long id,
    LocalDate abertura,
    Long atendimentoId,
    TipoStatus status,
    String diagnostico
) {}