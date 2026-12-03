package br.com.integrador.playgames.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import br.com.integrador.playgames.Model.Cliente;
import br.com.integrador.playgames.Model.Usuario;
import br.com.integrador.playgames.Repository.ClienteRepository;

@Service 
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository){
        this.clienteRepository = clienteRepository;
    }
    
    @Transactional 
    public Cliente cadastrar(
            Usuario usuario,
            String telefone,
            String endereco,
            String cpf,
            String rg){
        
        if (clienteRepository.existsByCpf(cpf)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "CPF já cadastrado"
            );
        }
        if (clienteRepository.existsByRg(rg)) {
            throw new ResponseStatusException(
                HttpStatus.CONFLICT, "RG já cadastrado"
            );
        }

        Cliente cliente = new Cliente(
            usuario,
            telefone,
            endereco,
            cpf,
            rg
        );

        return clienteRepository.save(cliente);
    }
}