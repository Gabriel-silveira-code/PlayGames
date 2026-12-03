package br.com.integrador.playgames.Repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.integrador.playgames.Model.OrdemServico;

public interface OrdemServicoRepository extends JpaRepository<OrdemServico, Long> {

    Optional<OrdemServico> findByAtendimento_Id(Long atendimentoId);



}
