package br.com.integrador.playgames.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import jakarta.validation.Valid;

import br.com.integrador.playgames.Model.*;
import br.com.integrador.playgames.Repository.*;
import br.com.integrador.playgames.dto.*;
import br.com.integrador.playgames.service.*;

@Controller
@RequestMapping("/cliente")
public class AtendimentoClienteController {

    private final AparelhoService aparelhoService;
    private final AtendimentoService atendimentoService;
    private final UsuarioRepository usuarioRepository;
    private final AparelhoRepository aparelhoRepository;
    private final FuncionarioRepository funcionarioRepository;

    public AtendimentoClienteController(
            AparelhoService aparelhoService,
            AtendimentoService atendimentoService,
            UsuarioRepository usuarioRepository,
            AparelhoRepository aparelhoRepository,
            FuncionarioRepository funcionarioRepository) {

        this.aparelhoService = aparelhoService;
        this.atendimentoService = atendimentoService;
        this.usuarioRepository = usuarioRepository;
        this.aparelhoRepository = aparelhoRepository;
        this.funcionarioRepository = funcionarioRepository;
    }

    // Página de cadastro de aparelhos
    @GetMapping("/atendimento")
    public String atendimento(Model model) {

        model.addAttribute(
                "tipoOptions",
                TipoAparelho.values());

        return "cliente/AtendimentoCliente";
    }

    // Página de visualização dos atendimentos
    @GetMapping("/meus-atendimentos")
    public String meusAtendimentos(
            Model model,
            Authentication authentication) {

        model.addAttribute(
                "atendimentos",
                atendimentoService.listarPorCliente(
                        authentication.getName()));

        return "cliente/MeusAtendimentos";
    }

    // Cadastrar aparelho e atendimento
    @Transactional
    @PostMapping("/atendimento")
    public String cadastrar(
            @Valid @ModelAttribute SolicitacaoAtendimentoDTO dados,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        Usuario usuario = usuarioRepository
                .findByEmail(authentication.getName())
                .orElseThrow(() ->
                        new RuntimeException("Usuário não encontrado"));

        Empresa empresa = usuario.getEmpresa();

        Funcionario funcionario = funcionarioRepository
                .findAll()
                .stream()
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Funcionário não encontrado"));

        AparelhoRespostaDTO resposta =
                aparelhoService.cadastrar(dados.aparelho());

        Aparelho aparelho = aparelhoRepository
                .findById(resposta.id())
                .orElseThrow(() ->
                        new RuntimeException("Aparelho não encontrado"));

        atendimentoService.cadastrar(
                dados.atendimento(),
                empresa,
                usuario,
                funcionario,
                aparelho);

        redirectAttributes.addFlashAttribute(
                "mensagem",
                "Atendimento cadastrado com sucesso!");

        return "redirect:/cliente/home";
    }
}