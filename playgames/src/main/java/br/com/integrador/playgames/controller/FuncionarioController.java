package br.com.integrador.playgames.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import br.com.integrador.playgames.service.AtendimentoService;
import br.com.integrador.playgames.Model.TipoStatus;

@Controller
@RequestMapping("/funcionario")
public class FuncionarioController {

    private final AtendimentoService atendimentoService;

    public FuncionarioController(
            AtendimentoService atendimentoService) {

        this.atendimentoService = atendimentoService;
    }

    // Página inicial
    @GetMapping("/home")
    public String home() {
        return "funcionario/FuncionarioHome";
    }

    // Página de atendimentos
    @GetMapping("/atendimento")
    public String atendimento(
            Authentication authentication,
            Model model) {

        model.addAttribute("atendimentos",
                atendimentoService.listarAtendimentos(
                        authentication.getName()));

        model.addAttribute("statusOptions", TipoStatus.values());

        return "funcionario/AtendimentoFuncionario";
    }

    // Atualizar status da manutenção
    @PostMapping("/atendimentos/{id}/status")
    public String atualizarStatus(
            @PathVariable Long id,
            @RequestParam TipoStatus status,
            Authentication authentication,
            RedirectAttributes redirectAttributes) {

        atendimentoService.atualizarStatus(
                authentication.getName(),
                id,
                status);

        redirectAttributes.addFlashAttribute(
                "mensagem", "Status atualizado com sucesso!");

        return "redirect:/funcionario/atendimento";
    }
}