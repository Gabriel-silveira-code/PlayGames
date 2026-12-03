package br.com.integrador.playgames.dto;

import java.time.LocalDate;

import br.com.integrador.playgames.Model.OrdemServico;

public record AtendimentoRespostaDTO(
    
    // Informações do atendimento
    Long id,
    LocalDate recebimento,
    String estado,
    String servico,

    String nomeCliente,

    // Informações do aparelho
    AparelhoRespostaDTO aparelho,

    // Informações da ordem de servico
    OrdemServicoRespostaDTO ordemServico
    
) {}