package br.com.integrador.playgames.service;

import org.springframework.stereotype.Service;

import br.com.integrador.playgames.dto.AparelhoCadastroDTO;
import br.com.integrador.playgames.dto.AparelhoRespostaDTO;
import br.com.integrador.playgames.Model.TipoAparelho;
import br.com.integrador.playgames.Model.Aparelho;
import br.com.integrador.playgames.Repository.AparelhoRepository;

import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class AparelhoService {

    private final AparelhoRepository aparelhoRepository;

    public AparelhoService(AparelhoRepository aparelhoRepository) {
        this.aparelhoRepository = aparelhoRepository;
    }

    // Transformar para DTO
    public AparelhoRespostaDTO converter(Aparelho aparelho) {
        return new AparelhoRespostaDTO(
            aparelho.getId(),
            aparelho.getNome(),
            aparelho.getMarca(),
            aparelho.getModelo(),
            aparelho.getLancamento(),
            aparelho.getTipo());
    }

    // Cadastrar aparelho
    public AparelhoRespostaDTO cadastrar(AparelhoCadastroDTO dados) {

        Aparelho aparelho = new Aparelho(
            dados.nome(),
            dados.marca(),
            dados.modelo(),
            dados.lancamento(),
            dados.tipoAparelho());

        Aparelho aparelhoSalvo = aparelhoRepository.save(aparelho);
        return converter(aparelhoSalvo);
    }

    // Listar Aparelho
    public List<AparelhoRespostaDTO> listarAparelhos() {
        return aparelhoRepository.findAll()
            .stream()
            .map(this::converter)
            .toList();
    }

    // Buscar por ID
    public AparelhoRespostaDTO buscarPorId(Long id) {
        Aparelho aparelho = encontrarAparelho(id);
        return converter(aparelho);
    }

    // Atualizar aparelho
    public AparelhoRespostaDTO atualizar(Long id, AparelhoCadastroDTO dados) {

        Aparelho aparelho = encontrarAparelho(id);

        aparelho.setNome(dados.nome());
        aparelho.setMarca(dados.marca());
        aparelho.setModelo(dados.modelo());
        aparelho.setLancamento(dados.lancamento());
        aparelho.setTipo(dados.tipoAparelho());

        Aparelho salvo = aparelhoRepository.save(aparelho);

        return converter(salvo);
    }

    // Excluir aparelho
    public void excluir(Long id) {
        Aparelho aparelho = encontrarAparelho(id);
        aparelhoRepository.delete(aparelho);
    }

    // Busca interna para reutilizar no Service
    private Aparelho encontrarAparelho(Long id) {
        return aparelhoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Aparelho não encontrado"));
    }
}
