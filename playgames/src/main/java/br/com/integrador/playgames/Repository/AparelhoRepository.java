package br.com.integrador.playgames.Repository;

import org.springframework.data.jpa.repository.JpaRepository;
import br.com.integrador.playgames.Model.Aparelho;

public interface AparelhoRepository extends JpaRepository<Aparelho, Long> {
    
}
