package br.com.integrador.playgames.Repository;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

import br.com.integrador.playgames.Model.Empresa;

public interface EmpresaRepository extends JpaRepository<Empresa, Long> {
 
    Optional<Empresa> findByCnpj(String cnpj);
}