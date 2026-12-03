package br.com.integrador.playgames.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.integrador.playgames.Model.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Long>{

    boolean existsByCpf(String cpf);

    boolean existsByRg(String rg);
}