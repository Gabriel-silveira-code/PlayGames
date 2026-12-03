package br.com.integrador.playgames.service;

import br.com.integrador.playgames.dto.UsuarioCadastroDTO;
import br.com.integrador.playgames.dto.UsuarioRespostaDTO;
import br.com.integrador.playgames.Model.TipoUsuario;
import br.com.integrador.playgames.Model.Usuario;
import br.com.integrador.playgames.Model.Cliente;
import br.com.integrador.playgames.Model.Empresa;
import br.com.integrador.playgames.Repository.UsuarioRepository;


import org.springframework.http.HttpStatus;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service 
public class UsuarioService {

    private final EmpresaService empresaService;
    private final UsuarioRepository usuarioRepository;
    private final ClienteService clienteService;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(
        UsuarioRepository usuarioRepository,
        ClienteService clienteService,
        PasswordEncoder passwordEncoder,
        EmpresaService empresaService){

    this.usuarioRepository = usuarioRepository;
    this.clienteService = clienteService;
    this.passwordEncoder = passwordEncoder;
    this.empresaService = empresaService;

    }

    @Transactional 
    public UsuarioRespostaDTO cadastrar(UsuarioCadastroDTO dados){

        if(usuarioRepository.existsByEmail(dados.email())){
            throw new ResponseStatusException(
                HttpStatus.CONFLICT,
                "Este e-mail já está cadastrado."
            );
        }

    Empresa empresa = empresaService.cadastrar();
    
    Usuario usuario = new Usuario(
        dados.nome(),
        dados.email(),
        passwordEncoder.encode(dados.senha()),
        TipoUsuario.CLIENTE
    );

    usuario.setEmpresa(empresa);

    Usuario salvo = usuarioRepository.save(usuario);

    Cliente cliente = clienteService.cadastrar(
        salvo,
        dados.telefone(),
        dados.endereco(),
        dados.cpf(),
        dados.rg()
    );

    return new UsuarioRespostaDTO(
        salvo.getId(),
        salvo.getNome(),
        salvo.getEmail(),
        cliente.getTelefone(),
        cliente.getEndereco(),
        cliente.getCpf(),
        cliente.getRg(),
        salvo.getTipo()
    );
    }
}