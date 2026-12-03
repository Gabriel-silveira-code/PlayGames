package br.com.integrador.playgames.service;

import java.time.LocalDate;
import java.util.List;

import br.com.integrador.playgames.Model.OrdemServico;
import br.com.integrador.playgames.Model.TipoStatus;
import br.com.integrador.playgames.Repository.OrdemServicoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import org.springframework.transaction.annotation.Transactional;

import br.com.integrador.playgames.dto.AparelhoCadastroDTO;
import br.com.integrador.playgames.dto.AparelhoRespostaDTO;
import br.com.integrador.playgames.dto.AtendimentoCadastroDTO;
import br.com.integrador.playgames.dto.AtendimentoRespostaDTO;
import br.com.integrador.playgames.dto.OrdemServicoRespostaDTO;
import br.com.integrador.playgames.Model.Aparelho;
import br.com.integrador.playgames.Model.Atendimento;
import br.com.integrador.playgames.Model.Usuario;
import br.com.integrador.playgames.Model.Empresa;
import br.com.integrador.playgames.Model.Funcionario;

import br.com.integrador.playgames.Repository.AparelhoRepository;
import br.com.integrador.playgames.Repository.AtendimentoRepository;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AtendimentoService {

    private final OrdemServicoRepository ordemServicoRepository;
    private final AparelhoRepository aparelhoRepository;
    private final AtendimentoRepository atendimentoRepository;
    private final AparelhoService aparelhoService;

    public AtendimentoService(AparelhoRepository aparelhoRepository, AtendimentoRepository atendimentoRepository,
            OrdemServicoRepository ordemServicoRepository, AparelhoService aparelhoService) {
        this.aparelhoRepository = aparelhoRepository;
        this.atendimentoRepository = atendimentoRepository;
        this.ordemServicoRepository = ordemServicoRepository;
        this.aparelhoService = aparelhoService;
    }

    // Transformar ordem em DTO
    public OrdemServicoRespostaDTO converterOrdem(OrdemServico ordem) {

        if (ordem == null) {
            return null;
        }

        return new OrdemServicoRespostaDTO(
                ordem.getId(),
                ordem.getAbertura(),
                ordem.getAtendimento().getId(),
                ordem.getStatus(),
                ordem.getDiagnostico());
    }

    // Tranformar atendimento para DTO
    public AtendimentoRespostaDTO converter(Atendimento atendimento) {

        return new AtendimentoRespostaDTO(
                atendimento.getId(),
                atendimento.getRecebimento(),
                atendimento.getEstado(),
                atendimento.getServico(),
                atendimento.getUsuario().getNome(),
                aparelhoService.converter(atendimento.getAparelho()),
                converterOrdem(atendimento.getOrdemServico()));
    }

    // Cadastrar atendimento
    @Transactional
    public AtendimentoRespostaDTO cadastrar(
            AtendimentoCadastroDTO dados,
            Empresa empresa,
            Usuario usuario,
            Funcionario funcionario,
            Aparelho aparelho) {

        Atendimento atendimento = new Atendimento();

        atendimento.setRecebimento(dados.recebimento());
        atendimento.setEstado(dados.estado());
        atendimento.setServico(dados.servico());

        atendimento.setEmpresa(empresa);
        atendimento.setUsuario(usuario);
        atendimento.setFuncionario(funcionario);
        atendimento.setAparelho(aparelho);

        Atendimento atendimentoSalvo = atendimentoRepository.save(atendimento);

        // Criar ordem de serviço
        OrdemServico ordem = new OrdemServico();

        ordem.setAtendimento(atendimentoSalvo);
        ordem.setAbertura(LocalDate.now());
        ordem.setStatus(TipoStatus.PENDENTE);

        OrdemServico ordemSalva = ordemServicoRepository.save(ordem);

        atendimentoSalvo.setOrdemServico(ordemSalva);

        return converter(atendimentoSalvo);
    }

    // Listar atendimentos do funcionário
    @Transactional(readOnly = true)
    public List<AtendimentoRespostaDTO> listarAtendimentos(String email) {

        return atendimentoRepository
            .findAllByFuncionario_Usuario_EmailOrderByRecebimentoDesc(email)
            .stream()
            .map(this::converter)
            .toList();
    }

    // Listar atendimentos do cliente
    @Transactional (readOnly = true)
    public List<AtendimentoRespostaDTO> listarPorCliente(String email){

        return atendimentoRepository
            .findAllByUsuario_EmailOrderByRecebimentoDesc(email)
            .stream()
            .map(this::converter)
            .toList();
    }

    // Atualizar status da manutenção
    @Transactional
    public void atualizarStatus(String email, Long atendimentoId, TipoStatus status) {

        Atendimento atendimento = atendimentoRepository.findByIdAndFuncionario_Usuario_Email(atendimentoId, email)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Atendimento não encontrado"));

        OrdemServico ordemServico = ordemServicoRepository.findByAtendimento_Id(atendimento.getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Ordem de serviço não encontrada"));

        ordemServico.setStatus(status);
        ordemServicoRepository.save(ordemServico);
    }
}
