package br.com.integrador.playgames.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import br.com.integrador.playgames.Model.Empresa;
import br.com.integrador.playgames.Repository.EmpresaRepository;

@Service 
public class EmpresaService {

    private final EmpresaRepository empresaRepository;

    public EmpresaService(EmpresaRepository empresaRepository) {
        this.empresaRepository = empresaRepository;
    }
    
    @Transactional
    public Empresa cadastrar() {

        String cnpj = "Playgames_CNPJ";

        return empresaRepository.findByCnpj(cnpj)
        .orElseGet(() -> {

            Empresa empresa = new Empresa();

            empresa.setNome("PlayGames");
            empresa.setCnpj(cnpj);
            empresa.setEndereco("ENDERECO_DA_PLAYGAMES");

            return empresaRepository.save(empresa);
        });
    } 
}
