package br.com.integrador.playgames.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.integrador.playgames.Model.Funcionario;

public interface FuncionarioRepository extends JpaRepository<Funcionario, Long>{

    java.util.Optional<Funcionario> findByUsuario_Email(String email);

}
